package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.addToCart.AddToCart_Input_Pojo;
import com.omrbranch.pojo.addToCart.AddToCart_Output_Pojo;
import com.omrbranch.pojo.clearCart.ClearCart_Output_Pojo;
import com.omrbranch.pojo.createOrder.CreateOrder_Input_Pojo;
import com.omrbranch.pojo.createOrder.CreateOrder_Output_Pojo;
import com.omrbranch.pojo.getCartItem.Datum_GetCartItem;
import com.omrbranch.pojo.getCartItem.GetCartItems_Output_Pojo;
import com.omrbranch.pojo.getSearchResult.Datum_getSearchResult;
import com.omrbranch.pojo.getSearchResult.GetSearchResult_Input_Pojo;
import com.omrbranch.pojo.getSearchResult.GetSearchResult_Output_Pojo;
import com.omrbranch.pojo.getSearchResult.Option_getSearchResult;
import com.omrbranch.pojo.getSearchResult.Variation_getSearchResult;
import com.omrbranch.pojo.searchProduct.Datum_SearchProduct;
import com.omrbranch.pojo.searchProduct.SearchProduct_Input_Pojo;
import com.omrbranch.pojo.searchProduct.SearchProduct_Output_Pojo;
import com.omrbranch.pojo.setAddress.SetAddress_Input_Pojo;
import com.omrbranch.pojo.setAddress.SetAddress_Output_Pojo;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import junit.framework.Assert;

public class TC006_CreateOrderBySearch extends BaseClass {

	@Given("User sets bearer authorization for ClearCart endpoint")
	public void user_sets_bearer_authorization_for_clear_cart_endpoint() {
		initRequest();
		List<Header> lstHeader = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers allHeaders = new Headers(lstHeader);
		addHeaders(allHeaders);
	}

	@When("User sends {string} request to the ClearCart endpoint")
	public void user_sends_request_to_the_clear_cart_endpoint(String request) {
		response = sendRequest(request, Endpoints.ClearCart);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
		
	}

	@Then("Verify the ClearCart response message is {string}")
	public void verify_the_clear_cart_response_message_is(String expMessage) {
		ClearCart_Output_Pojo clearCart_Output_Pojo = response.as(ClearCart_Output_Pojo.class);
		String actMessage = clearCart_Output_Pojo.getMessage();
		Assert.assertEquals("Verify message after removed the product from Favourite List", expMessage,actMessage);

	}

	@Given("User sets headers for SearchProduct")
	public void user_sets_headers_for_search_product() {
		initRequest();
		List<Header> lstHeader = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers allHeaders = new Headers(lstHeader);
		addHeaders(allHeaders);
		
	}
	

	@When("User sets request body to search for product {string}")
	public void user_sets_request_body_to_search_for_product(String productName) {
		SearchProduct_Input_Pojo searchProduct_Input_Pojo=new SearchProduct_Input_Pojo(productName);
		addPayload(searchProduct_Input_Pojo);

	}

	@When("User sends {string} request to the SearchProduct endpoint")
	public void user_sends_request_to_the_search_product_endpoint(String request) {
		response = sendRequest(request, Endpoints.SearchProduct);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	//	String asPrettyString = response.asPrettyString();
		//System.out.println(asPrettyString);
		
	}

	@Then("Verify the search result includes product name {string} and Save the category ID and product ID from response")
	public void verify_the_search_result_includes_product_name_and_save_the_category_id_and_product_id_from_response(String productName) {
		SearchProduct_Output_Pojo searchProduct_Output_Pojo = response.as(SearchProduct_Output_Pojo.class);
		ArrayList<Datum_SearchProduct> data = searchProduct_Output_Pojo.getData();
		boolean checkSearchItem = true;
		for (Datum_SearchProduct data1:data) {
			if (data1.getText().equals(productName)) {
				checkSearchItem=true;
				int productId = data1.getId();
				int category_id = data1.getCategory_id();
				GlobalData.getGlobalDataInstance().setProductIdd(productId);
				GlobalData.getGlobalDataInstance().setCategoryId(category_id);
				System.out.println(productId + "----"+category_id);
				break;
			}
			else {
				
				checkSearchItem=false;
			}
			
		}
		
		Assert.assertTrue(checkSearchItem);
	}

	@Given("User sets bearer authorization for GetSearchProductList endpoint")
	public void user_sets_bearer_authorization_for_get_search_product_list_endpoint() {
		initRequest();

		List<Header> lstHeader = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogtoken());
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers allHeaders = new Headers(lstHeader);
		addHeaders(allHeaders);
	}

	@When("User sets request body with saved product ID")
	public void user_sets_request_body_with_saved_product_id() {
		GetSearchResult_Input_Pojo getSearchResult_Input_Pojo = new GetSearchResult_Input_Pojo(GlobalData.getGlobalDataInstance().getCategoryId(),GlobalData.getGlobalDataInstance().getProductIdd(),"category");
		addPayload(getSearchResult_Input_Pojo);
	}

	@When("User sends {string} request to the GetSearchProductList endpoint")
	public void user_sends_request_to_the_get_search_product_list_endpoint(String req) {
		response = sendRequest(req, Endpoints.GetSearchResult);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
		//System.out.println(response.asPrettyString());
	}

	@Then("Verify the response includes product with specification {string} and save the variant ID")
	public void verify_the_response_includes_product_with_specification_and_save_the_variant_id(String expSpecificationRange) {
		boolean boolSpecificationRange = false;
		int variation_id=0;
		GetSearchResult_Output_Pojo getSearchResult_Output_Pojo = response.as(GetSearchResult_Output_Pojo.class);
		ArrayList<Datum_getSearchResult> data = getSearchResult_Output_Pojo.getData();
		for (Datum_getSearchResult data2:data) {
			ArrayList<Variation_getSearchResult> variations = data2.getVariations();
		
			for (Variation_getSearchResult variations2:variations) {
				ArrayList<Option_getSearchResult> options = variations2.getOptions();
				
				for (Option_getSearchResult options2:options) {
					variation_id = options2.getVariation_id();
					String actSpecificationRange = options2.getAttribute_option().getValue();
					if (actSpecificationRange.equals(expSpecificationRange)) {
						boolSpecificationRange=true;
						break;
					}
					
				}
			}
		}
		//System.out.println("variation_id"+variation_id);
		GlobalData.getGlobalDataInstance().setVariationId(variation_id);
		Assert.assertTrue(boolSpecificationRange);
		
	}

	@Given("User sets bearer authorization for AddToCart endpoint")
	public void user_sets_bearer_authorization_for_add_to_cart_endpoint() {
		initRequest();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");

		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogtoken());
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User sets request body using saved variant ID")
	public void user_sets_request_body_using_saved_variant_id() {
		AddToCart_Input_Pojo addToCart_Input_Pojo = new AddToCart_Input_Pojo(GlobalData.getGlobalDataInstance().getProductIdd(), GlobalData.getGlobalDataInstance().getVariationId(),"plus");
		addPayload(addToCart_Input_Pojo);
	}

	@When("User sends {string} request to the AddToCart endpoint")
	public void user_sends_request_to_the_add_to_cart_endpoint(String request) {
		 response = sendRequest(request, Endpoints.AddToCart);
		 int statusCode = getStatusCode(response);
		 GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the AddToCart response message is {string}")
	public void verify_the_add_to_cart_response_message_is(String expMessage) {
		AddToCart_Output_Pojo addToCart_Output_Pojo = response.as(AddToCart_Output_Pojo.class);
		String actMessage = addToCart_Output_Pojo.getMessage();
		Assert.assertEquals("Verify message after added the product in cart", expMessage,actMessage);

	}

	@Given("User sets bearer authorization for GetCart endpoint")
	public void user_sets_bearer_authorization_for_get_cart_endpoint() {
		initRequest();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + 	GlobalData.getGlobalDataInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User sends {string} request to the GetCart endpoint")
	public void user_sends_request_to_the_get_cart_endpoint(String req) {
		response = sendRequest(req, Endpoints.GetCartItems);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the GetCart response message is {string} Save the cart ID")
	public void verify_the_get_cart_response_message_is_save_the_cart_id(String expMessage) {
		GetCartItems_Output_Pojo getCartItems_Output_Pojo = response.as(GetCartItems_Output_Pojo.class);
		String actMessage = getCartItems_Output_Pojo.getMessage();
		
		ArrayList<Datum_GetCartItem> data = getCartItems_Output_Pojo.getData();
		for (Datum_GetCartItem createorderDatum : data) {
			int cart_id = createorderDatum.getCart_id();
			GlobalData.getGlobalDataInstance().setCartId(cart_id);
			break;
		}
		Assert.assertEquals("Verify after getting products from cart", expMessage,actMessage);
	}



	@Given("User sets bearer authorization for SetAddress endpoint")
	public void user_sets_bearer_authorization_for_set_address_endpoint() {
		initRequest();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");

		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogtoken());
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User sets request body with saved address ID and cart ID")
	public void user_sets_request_body_with_saved_address_id_and_cart_id() {
		SetAddress_Input_Pojo setAddress_Input_Pojo = new SetAddress_Input_Pojo(GlobalData.getGlobalDataInstance().getAddressId(),GlobalData.getGlobalDataInstance().getCartId());
		addPayload(setAddress_Input_Pojo);
	}

	@When("User sends {string} request to the SetAddress endpoint")
	public void user_sends_request_to_the_set_address_endpoint(String req) {
		 response = sendRequest(req, Endpoints.SetAddress);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("Verify the SetAddress response message is {string}")
	public void verify_the_set_address_response_message_is(String expMessage) {
		SetAddress_Output_Pojo setAddress_Output_Pojo = response.as(SetAddress_Output_Pojo.class);
		String actMessage = setAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verify after getting products from cart", expMessage,actMessage);

	}

	@Given("User sets bearer authorization for CreateOrder endpoint")
	public void user_sets_bearer_authorization_for_create_order_endpoint() {
		initRequest();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");

		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogtoken());
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User sets request body to create order with payment details")
	public void user_sets_request_body_to_create_order_with_payment_details( DataTable dataTable) {
		List<Map<String, String>> cardDatas = dataTable.asMaps(String.class,String.class);
		Map<String, String> cardMap = cardDatas.get(0);
		String selectcard = cardMap.get("Select card");
		String cardNo = cardMap.get("CardNo");
		String cardName = cardMap.get("CardName");
		String month = cardMap.get("Month");
		String cVV = cardMap.get("CVV");
		String year = cardMap.get("Year");
		//System.out.println(selectcard+" "+cardNo+" "+cardName+" "+month+" "+cVV+" "+year);
		CreateOrder_Input_Pojo createOrder2_Input_Pojo = new CreateOrder_Input_Pojo("debit_card",cardNo,selectcard,year,month,cVV);
		addPayload(createOrder2_Input_Pojo);
	} 																																			

	@When("User sends {string} request to the CreateOrder endpoint")
	public void user_sends_request_to_the_create_order_endpoint(String req) {
		 response = sendRequest(req, Endpoints.CreateOrder);
			int statusCode = getStatusCode(response);
			GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the CreateOrder response message is {string}")
	public void verify_the_create_order_response_message_is(String expMessage) {
		CreateOrder_Output_Pojo createOrder2_Output_Pojo = response.as(CreateOrder_Output_Pojo.class);
		String actMessage = createOrder2_Output_Pojo.getMessage();
		Assert.assertEquals("Verify after Creating order", expMessage,actMessage);

	}
}

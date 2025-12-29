package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.categoryList.CategoryList_Output_Pojo;
import com.omrbranch.pojo.categoryList.ChildCatList;
import com.omrbranch.pojo.categoryList.Datum_CategoryList;
import com.omrbranch.pojo.getUserFavourite.GetUserFavourite_Output_Pojo;
import com.omrbranch.pojo.manageUserFavourite.ManageUserFavourite_Input_Pojo;
import com.omrbranch.pojo.manageUserFavourite.ManageUserFavourite_Output_Pojo;
import com.omrbranch.pojo.productList.Datum_ProductList;
import com.omrbranch.pojo.productList.ProductList_Input_Pojo;
import com.omrbranch.pojo.productList.ProductList_Output_Pojo;
import com.omrbranch.pojo.productList.Variation;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import junit.framework.Assert;

public class TC004_AddFavouritesStep extends BaseClass {


	@Given("User sets headers for category list")
	public void userSetsHeadersForCategoryList() {
		initRequest();
		addHeader("accept", "application/json");
	}
	@When("User sends {string} request to the CategoryList endpoint")
	public void userSendsRequestToTheCategoryListEndpoint(String request) {
		response = sendRequest(request, Endpoints.categoryList);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
		
	}
	@Then("User should verify the category response message is {string}")
	public void userShouldVerifyTheCategoryResponseMessageIs(String expMessage) {
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		String actMessage = categoryList_Output_Pojo.getMessage();
		Assert.assertEquals("Verify message after getting categories", expMessage,actMessage);

	}
	@Then("User saves the category ID for main category {string} and subcategory {string}")
	public void userSavesTheCategoryIDForMainCategoryAndSubcategory(String category, String subCategory) {
CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		
		ArrayList<Datum_CategoryList> data = categoryList_Output_Pojo.getData();
		
//		 Datum_CategoryList datum_CategoryList = data.get(1);
//		 String itemName = datum_CategoryList.getName();
//		 System.out.println(itemName);
		 
		 for (Datum_CategoryList datum_CategoryList2 : data) {
			if (datum_CategoryList2.getName().equals(category)) {
				
				ArrayList<ChildCatList> child_cat_list = datum_CategoryList2.getChild_cat_list();
				for (ChildCatList cat_list : child_cat_list) {
					
					if (cat_list.getName().equals(subCategory)) {
						 int idFruitNut = cat_list.getId();
						 System.out.println("Id For Fruit and Nuts: "+ idFruitNut);
						 GlobalData.getGlobalDataInstance().setIdFruitNut(idFruitNut);
						 break;
					}
					
				}}}
				
			
	}



	@Given("User sets headers for product list")
	public void userSetsHeadersForProductList() {
		
		initRequest();

		List<Header> lstHeader = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers allHeaders = new Headers(lstHeader);
		addHeaders(allHeaders);
	}
	@Given("User sets request body with saved category ID and page number {string}")
	public void userSetsRequestBodyWithSavedCategoryIDAndPageNumber(String pageNumber) {
		ProductList_Input_Pojo categoryId = new ProductList_Input_Pojo(GlobalData.getGlobalDataInstance().getIdFruitNut(),pageNumber);
		addPayload(categoryId);
	}
	@When("User sends {string} request to the ProductList endpoint")
	public void userSendsRequestToTheProductListEndpoint(String request) {
		response = sendRequest(request, Endpoints.ProductList);
	}
	@Then("User should verify the product response message is {string}")
	public void userShouldVerifyTheProductResponseMessageIs(String expMessage) {
		ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
		String actMessage = productList_Output_Pojo.getMessage();
		Assert.assertEquals("Verify message after getting products", expMessage,actMessage);
	}
	
	@Then("User saves the variant ID of product {string}")
	public void userSavesTheVariantIDOfProduct(String productNameExp) {
	ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
		
	
	//System.out.println(response.asPrettyString());
		
		ArrayList<Datum_ProductList> data = productList_Output_Pojo.getData();
		
		
		
		for (Datum_ProductList datum_ProductList : data) {
			
			String productName = datum_ProductList.getName();
			
			if (productName.equals(productNameExp)) {
				
				ArrayList<Variation> variations = datum_ProductList.getVariations();
				
				for (Variation variation : variations) {
					
					String specifications = variation.getSpecifications();
					
					if (specifications.equals("500 g")) {
						int product_id_Nut= variation.getProduct_id();
						GlobalData.getGlobalDataInstance().setProductIdd(product_id_Nut);
						String specificationId = variation.getSpecifications();
						int variation_id = variation.getId();
						System.out.println("Variation Id: "+variation_id);
						//System.out.println("Nut's Product Id: "+product_id_Nut);
						GlobalData.getGlobalDataInstance().setVariationId(variation_id);
						GlobalData.getGlobalDataInstance().setSpecificationId(specificationId);
					}
					
				}
				
			}
			
		}
	}
	@Then("User should verify the specification is {string}")
	public void userShouldVerifyTheSpecificationIs(String expSpecification) {
		String actSpecificationId = GlobalData.getGlobalDataInstance().getSpecificationId();
		Assert.assertEquals("Verify specification Matches", expSpecification,actSpecificationId);

	}


	@Given("User sets bearer authorization using the saved logtoken for favourites")
	public void userSetsBearerAuthorizationUsingTheSavedLogtokenForFavourites() {
		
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
	@Given("User sets request body with saved variant ID to add to favourites")
	public void userSetsRequestBodyWithSavedVariantIDToAddToFavourites() {
//		int productId = GlobalData.getGlobalDataInstance().getProductIdd();
//		System.out.println("vvvvvvvvvv----"+productId+" p v "+GlobalData.getGlobalDataInstance().getVariationId());
		ManageUserFavourite_Input_Pojo  manageUserFavourite_Input_Pojo= new ManageUserFavourite_Input_Pojo(GlobalData.getGlobalDataInstance().getProductIdd(),GlobalData.getGlobalDataInstance().getVariationId() );
		addPayload(manageUserFavourite_Input_Pojo);
	}
	
	@When("User sends {string} request to the ManageFavourites endpoint")
	public void userSendsRequestToTheManageFavouritesEndpoint(String request) {
		response = sendRequest(request, Endpoints.ManageUserFavourite);
		//System.out.println(response.asPrettyString());
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}
	@Then("User should verify the favourites response message is  {string}")
	public void userShouldVerifyTheFavouritesResponseMessageIs(String expMessage) {
		ManageUserFavourite_Output_Pojo manageUserFavourite_Output_Pojo = response.as(ManageUserFavourite_Output_Pojo.class);
		String actMessage = manageUserFavourite_Output_Pojo.getMessage();
		//System.out.println("============="+actMessage);
		Assert.assertEquals("Verify message after add a favourite", expMessage,actMessage);

	}



	@When("User sends {string} request to the GetFavourites endpoint")
	public void userSendsRequestToTheGetFavouritesEndpoint(String request) {
		response = sendRequest(request, Endpoints.GetUserFavourites);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
		//System.out.println(response.asPrettyString());
	}
	@Then("User should verify the favourites list response message is {string}")
	public void userShouldVerifyTheFavouritesListResponseMessageIs(String expMessage) {
	    GetUserFavourite_Output_Pojo pojo = response.as(GetUserFavourite_Output_Pojo.class);
	    String actMessage = pojo.getMessage();
	    System.out.println(actMessage);
	    Assert.assertEquals(
	        "Verify message after get all favourites",
	        expMessage,
	        actMessage
	    );
	}






}

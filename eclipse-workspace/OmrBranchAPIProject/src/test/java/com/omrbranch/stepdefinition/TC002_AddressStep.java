package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pageObjectManager.PayloadObjectManager;
import com.omrbranch.pojo.addUserAddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.addUserAddress.addUserAddress_Output_Pojo;
import com.omrbranch.pojo.addUserAddress.addUserAddress_Update_Input_Pojo;
import com.omrbranch.pojo.deleteAddress.DeleteAddress_Output_Pojo;
import com.omrbranch.pojo.deleteAddress.DeleteUserAddress_Input_Pojo;
import com.omrbranch.pojo.getUserAddress.GetUserAddress_Output_Pojo;
import com.omrbranch.pojo.stateList.CityList_Input_Pojo;
import com.omrbranch.pojo.stateList.CityList_Output_Pojo;
import com.omrbranch.pojo.stateList.Datum;
import com.omrbranch.pojo.stateList.Datum_City;
import com.omrbranch.pojo.stateList.StateList_Output_Pojo;
import com.omrbranch.pojo.updateUserAddress.UpdateUserAddress_Output_pojo;

import io.cucumber.java.en.*;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import junit.framework.Assert;

public class TC002_AddressStep extends BaseClass {

	Response response;
	PayloadObjectManager pom;
	@Given("User adds headers for StateList")
	public void user_adds_headers_for_state_list() {
		initRequest();
		addHeader("accept", "application/json");
	}

	@When("User sends {string} request to StateList endpoint")
	public void user_sends_request_to_state_list_endpoint(String request) {
		response = sendRequest(request, Endpoints.StateList);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the stateList response message matches {string} and save the state id")
	public void user_should_verify_the_state_list_response_message_matches_and_save_the_state_id(String expStateName) {

		StateList_Output_Pojo stateList_Output_Pojo = response.as(StateList_Output_Pojo.class);

		String message = stateList_Output_Pojo.getMessage();

		System.out.println(message);

		ArrayList<Datum> stateList = stateList_Output_Pojo.getData();

		for (Datum datum : stateList) {

			if (datum.getName().equals(expStateName)) {
				int stateIdNum = datum.getId();
				GlobalData.getGlobalDataInstance().setStateId(stateIdNum);
				

				//stateId = String.valueOf(stateIdNum);
				System.out.println(stateIdNum);
				break;
			}}
		System.out.println("State ID: "+GlobalData.getGlobalDataInstance().getStateId());
	}

	@Given("User adds headers for CityList")
	public void user_adds_headers_for_city_list() {
		
		initRequest();

		List<Header> lstHeader = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers allHeaders = new Headers(lstHeader);
		addHeaders(allHeaders);
		
	}

	@When("User adds request body with state id for city list")
	public void user_adds_request_body_with_state_id_for_city_list() {
		int stateId = GlobalData.getGlobalDataInstance().getStateId();
//		CityList_Input_Pojo city = new CityList_Input_Pojo(stateId);
//		addPayload(city);
		
		 CityList_Input_Pojo cityListPayload = PayloadObjectManager.getPayloadInstance().addCityListPayload(stateId);
		addPayload(cityListPayload);
			}

	@When("User sends {string} request to CityList endpoint")
	public void user_sends_request_to_city_list_endpoint(String request) {
		
		response = sendRequest(request, Endpoints.CityList);

		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the cityList response message matches {string} and save the city id")
	public void user_should_verify_the_city_list_response_message_matches_and_save_the_city_id(String cityName) {
		
		CityList_Output_Pojo cityList_Output_Pojo = response.as(CityList_Output_Pojo.class);

		ArrayList<Datum_City> cityList = cityList_Output_Pojo.getData();

		for (Datum_City datum : cityList) {

			if (datum.getName().equals(cityName)) {
				int cityIdd = datum.getId();
				
				GlobalData.getGlobalDataInstance().setCityId(cityIdd);
				System.out.println("City Id:"+GlobalData.getGlobalDataInstance().getCityId());
				break;
			}
		}
	}

	@Given("User adds headers and bearer authorization for accessing address endpoints")
	public void user_adds_headers_and_bearer_authorization_for_accessing_address_endpoints() {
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

	@When("User adds request body for add new address {string},{string},{string},{string},{int},{int},{int},{string},{string},{string}")
	public void user_adds_request_body_for_add_new_address(String firstName, String lastName, String mobile, String apartment, int stateIdDt, int cityIdDt, int country, String zipcode, String address, String addressType) {
		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(firstName, lastName, mobile, apartment,GlobalData.getGlobalDataInstance().getStateId(), GlobalData.getGlobalDataInstance().getCityId(), country, zipcode, address, addressType);
		addPayload(addUserAddress_Input_Pojo);
		
		
		AddUserAddress_Input_Pojo addressPayload = PayloadObjectManager.getPayloadInstance().addAddressPayload(firstName, lastName, mobile, apartment,GlobalData.getGlobalDataInstance().getStateId(), GlobalData.getGlobalDataInstance().getCityId(), country, zipcode, address, addressType);
			addPayload(addressPayload);
	}

	@Then("User sends {string} request to addUserAddress endpoint")
	public void user_sends_request_to_add_user_address_endpoint(String request) {
		response = sendRequest(request, Endpoints.AddUserAddress);
	}

	@Then("User should verify the addUserAddress response message matches {string} and save the address id")
	public void user_should_verify_the_add_user_address_response_message_matches_and_save_the_address_id(String expMessage) {
		getStatusCode(response);
		addUserAddress_Output_Pojo addreshIds = response.as(addUserAddress_Output_Pojo.class);
		String actMessage = addreshIds.getMessage();
		System.out.println(actMessage);
		Assert.assertEquals("Verify Response Message Matches", expMessage,actMessage);
		 int address_id = addreshIds.getAddress_id();
		 GlobalData.getGlobalDataInstance().setAddressId(address_id);
		 

		System.out.println("Address ID: " +  GlobalData.getGlobalDataInstance().getAddressId());
	}

	@When("User adds request body to update address {string},{string},{string},{string},{int},{int},{int},{string},{string},{string}")
	public void user_adds_request_body_to_update_address(String firstName, String lastName, String mobile, String apartment, int stateIdDt, int cityIdDt, int country, String zipcode, String address, String addressType) {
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
		addUserAddress_Update_Input_Pojo address1 = new addUserAddress_Update_Input_Pojo(GlobalData.getGlobalDataInstance().getAddressId(),firstName, lastName, mobile, apartment,GlobalData.getGlobalDataInstance().getStateId(), GlobalData.getGlobalDataInstance().getCityId(), country, zipcode, address, addressType);
		addPayload(address1);
	}

	@When("User sends {string} request to updateUserAddress endpoint")
	public void user_sends_request_to_update_user_address_endpoint(String request) {
		response = sendRequest(request, Endpoints.UpdateUserAddress);
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the updateUserAddress response message matches {string}")
	public void user_should_verify_the_update_user_address_response_message_matches(String expMessage) {
		//System.out.println(response.asPrettyString());
		UpdateUserAddress_Output_pojo updateUserAddress_Output_pojo = response.as(UpdateUserAddress_Output_pojo.class);
		String actMessage = updateUserAddress_Output_pojo.getMessage();
		Assert.assertEquals("Verify message after address update", expMessage,actMessage);
	}

	@Given("User adds headers and bearer authorization for accessing get address endpoints")
	public void user_adds_headers_and_bearer_authorization_for_accessing_get_address_endpoints() {
		initRequest();

		List<Header> lstHeader = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers allHeaders = new Headers(lstHeader);
		addHeaders(allHeaders);
	}

	@When("User sends {string} request to GetUserAddress endpoint")
	public void user_sends_request_to_get_user_address_endpoint(String reqType) {
		
		response = sendRequest(reqType , Endpoints.GetUserAddress);
		

	}

	@Then("User should verify the GetUserAddress response message matches {string}")
	public void user_should_verify_the_get_user_address_response_message_matches(String expMessage) {
		GetUserAddress_Output_Pojo getUserAddress_Output_Pojo = response.as(GetUserAddress_Output_Pojo.class);
		String actMessage = getUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verify message after address gets", expMessage,actMessage);
	}
	
	@Given("User adds headers and bearer authorization for accessing address endpoints delete")
	public void user_adds_headers_and_bearer_authorization_for_accessing_address_endpoints_delete() {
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

	@When("User adds request body with address id")
	public void user_adds_request_body_with_address_id() {
		System.out.println(GlobalData.getGlobalDataInstance().getAddressId());
		DeleteUserAddress_Input_Pojo deleteUserAddress_Input_Pojo = new DeleteUserAddress_Input_Pojo(GlobalData.getGlobalDataInstance().getAddressId());
		addPayload(deleteUserAddress_Input_Pojo);
		
	}

	@When("User sends {string} request to DeleteAddress endpoint")
	public void user_sends_request_to_delete_address_endpoint(String reqType) {
		response = sendRequest(reqType , Endpoints.DeleteAddress);
		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
	}

	@Then("User should verify the DeleteAddress response message matches {string}")
	public void user_should_verify_the_delete_address_response_message_matches(String expMessage) {
		DeleteAddress_Output_Pojo deleteAddress_Output_Pojo = response.as(DeleteAddress_Output_Pojo.class);
		String actMessage = deleteAddress_Output_Pojo.getMessage();
		System.out.println(actMessage);
		Assert.assertEquals("Verify message after address deletes", expMessage,actMessage);
	}

}

package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.getUserFavourite.GetUserFavourite_Output_Pojo;
import com.omrbranch.pojo.getUserFavouritesEmpty.GetUserFavouritesEmpty_Output_Pojo;
import com.omrbranch.pojo.manageUserFavourite.ManageUserFavourite_Input_Pojo;

import io.cucumber.java.en.*;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import junit.framework.Assert;

public class TC005_RemoveFavouriteStep extends BaseClass {
	

	@Given("User sets bearer authorization for managing favourites")
	public void userSetsBearerAuthorizationForManagingFavourites() {
		initRequest();
//System.out.println("authorization----------------"+GlobalData.getGlobalDataInstance().getLogtoken());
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
	@Given("User sets request body with saved variant ID to remove from favourites")
	public void userSetsRequestBodyWithSavedVariantIDToRemoveFromFavourites() {
	//	System.out.println("------------------"+GlobalData.getGlobalDataInstance().getProductIdd());
	//	System.out.println(GlobalData.getGlobalDataInstance().getVariationId() +"-------------------");
		//ManageUserFavourite_Input_Pojo  manageUserFavourite_Input_Pojo= new ManageUserFavourite_Input_Pojo(GlobalData.getGlobalDataInstance().getProductIdd(),GlobalData.getGlobalDataInstance().getVariationId() );
		ManageUserFavourite_Input_Pojo  manageUserFavourite_Input_Pojo= new ManageUserFavourite_Input_Pojo(18,23 );

		addPayload(manageUserFavourite_Input_Pojo);
	}
	
	@When("User sends {string} request to the ManageFavourites endpoint remove")
	public void userSendsRequestToTheManageFavouritesEndpoint(String request) {
		response = sendRequest(request, Endpoints.ManageUserFavourite);
		//System.out.println(response.asPrettyString());
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the response status code is {int}")
	public void verifyTheResponseStatusCodeIs(int expectedStatusCode) {
		int actualStatusCode = GlobalData.getGlobalDataInstance().getStatusCode();
		
		Assert.assertEquals("Verify Status Code",expectedStatusCode,actualStatusCode);
	}
	@Then("Verify the Remove product response message is {string}")
	public void verifyTheRemoveProductResponseMessageIs(String expMessage) {
		GetUserFavourite_Output_Pojo getUserFavourite_Output_Pojo = response.as(GetUserFavourite_Output_Pojo.class);
		String actMessage = getUserFavourite_Output_Pojo.getMessage();
		System.out.println("------------------------"+actMessage);
		Assert.assertEquals("Verify message after removed the product from Favourite List", expMessage,actMessage);
		
		
	}
	
	

	@Given("User sets bearer authorization for retrieving favourites")
	public void userSetsBearerAuthorizationForRetrievingFavourites() {
		initRequest();
	//	System.out.println("authorization----------------"+GlobalData.getGlobalDataInstance().getLogtoken());
				List<Header> lstHeader = new ArrayList<>();

				Header h1 = new Header("accept", "application/json");
				Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogtoken());
				lstHeader.add(h1);
				lstHeader.add(h2);

				Headers allHeaders = new Headers(lstHeader);
				addHeaders(allHeaders);
		
		
	}
	@When("User sends {string} request to the GetFavourites endpoint remove")
	public void userSendsRequestToTheGetFavouritesEndpoint(String request) {
		response = sendRequest(request, Endpoints.GetUserFavourites);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
		//System.out.println(response.asPrettyString());
	}
	@Then("Verify the favourites list response message is {string}")
	public void verifyTheFavouritesListResponseMessageIs(String expMessage) {
		
		GetUserFavouritesEmpty_Output_Pojo getUserFavouritesEmpty_Output_Pojo = response.as(GetUserFavouritesEmpty_Output_Pojo.class);
		String actMessage = getUserFavouritesEmpty_Output_Pojo.getMessage();
		Assert.assertEquals("Verify message after removed the product from Favourite List", expMessage,actMessage);

	}







}

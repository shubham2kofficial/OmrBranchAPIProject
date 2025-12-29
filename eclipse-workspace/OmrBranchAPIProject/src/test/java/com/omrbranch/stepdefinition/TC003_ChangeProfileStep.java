package com.omrbranch.stepdefinition;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.changeProfilePic.ChangeProfilePic_Output_Pojo;

import io.cucumber.java.en.*;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import junit.framework.Assert;

public class TC003_ChangeProfileStep extends BaseClass {

	@Given("User sets bearer authorization using the saved logtoken for profile picture endpoint")
	public void user_sets_bearer_authorization_using_the_saved_logtoken_for_profile_picture_endpoint() {
		
		initRequest();
		
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogtoken());
		Header h3 = new Header("Content-Type", "multipart/form-data");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader); 
		addHeaders(headers);
	}

	@Given("User sets multipart request body with valid image file for profile update")
	public void user_sets_multipart_request_body_with_valid_image_file_for_profile_update() {
		addFormData("profile_picture",new File("C:\\Users\\win 10\\eclipse-workspace\\OmrBranchAPIProject\\images\\images.png"));

	}

	@When("User sends {string} request to the ChangeProfile endpoint")
	public void user_sends_request_to_the_change_profile_endpoint(String reqType) {
		response = sendRequest(reqType, Endpoints.ChangeProfilePic);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the response message is {string}")
	public void user_should_verify_the_response_message_is(String expMessage) {
		ChangeProfilePic_Output_Pojo changeProfilePic_Output = response.as(ChangeProfilePic_Output_Pojo.class);
		String actMessage = changeProfilePic_Output.getMessage();
		System.out.println(actMessage);
		
		Assert.assertEquals("Verify message after profile pic changes", expMessage,actMessage);

	}

}

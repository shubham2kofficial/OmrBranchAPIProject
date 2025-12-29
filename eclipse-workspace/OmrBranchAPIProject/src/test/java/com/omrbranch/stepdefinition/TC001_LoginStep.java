package com.omrbranch.stepdefinition;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import junit.framework.Assert;

public class TC001_LoginStep extends BaseClass {
	Response response;
	
	@Given("User adds required login headers")
	public void user_adds_required_login_headers() {
		initRequest();
		addHeader("accept", "application/json");
	}

	@When("User adds basic authentication for login")
	public void user_adds_basic_authentication_for_login() {
		addBasicAuth(getUserName(), getPassword());
	}

	@When("User sends {string} request to the login endpoint")
	public void user_sends_request_to_the_login_endpoint(String request) {
		 response = sendRequest(request, Endpoints.PostmanBasicAuthLogin);

		getStatusCode(response);
		
		int statusCode = getStatusCode(response);
		
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
		System.out.println(statusCode);
	}

	@Then("User should verify the login response body contains firstName {string} and save the logtoken")
	public void user_should_verify_the_login_response_body_contains_first_name_and_save_the_logtoken(String firstName) {
		
		
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response.as(PostmanBasicAuthLogin_Output_Pojo.class);
		String actfirst_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		
		Assert.assertEquals("Verify First Name",firstName, actfirst_name);
		
		String logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		GlobalData.getGlobalDataInstance().setLogtoken(logtoken);
		System.out.println(GlobalData.getGlobalDataInstance().getLogtoken());
		
	}

}

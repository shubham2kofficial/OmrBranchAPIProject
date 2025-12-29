package com.omrbranch.stepdefinition;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.globaldata.GlobalData;

import io.cucumber.java.en.Then;
import junit.framework.Assert;

public class CommonStep extends BaseClass{

	
	@Then("User should verify the status code is {int}")
	public void user_should_verify_the_status_code_is(int expectedStatusCode) {
		
		int actualStatusCode = GlobalData.getGlobalDataInstance().getStatusCode();
		
		Assert.assertEquals("Verify Status Code",expectedStatusCode,actualStatusCode);
	}
}

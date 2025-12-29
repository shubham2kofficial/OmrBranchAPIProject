package com.omrbranch.stepdefinition;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.categoryList.CategoryList_Output_Pojo;

import io.cucumber.java.en.*;
import junit.framework.Assert;

public class TC007_CategoryCreateOrder extends BaseClass{

	
//	@Then("Verify the response message is {string}")
//	public void verify_the_response_message_is(String expMessage) {
//		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
//		String actMessage = categoryList_Output_Pojo.getMessage();
//		Assert.assertEquals("Verify message after getting categories", expMessage,actMessage);
//
//	}

	@Given("User sets headers for CategoryList")
	public void user_sets_headers_for_category_list() {
	}

	@Then("Save the category ID for main category {string} and subcategory {string}")
	public void save_the_category_id_for_main_category_and_subcategory(String string, String string2) {
	}

	@Given("User sets headers for ProductList")
	public void user_sets_headers_for_product_list() {
	}

	@When("User sets request body with category ID and page no {string}")
	public void user_sets_request_body_with_category_id_and_page_no(String string) {
	}

	@Then("Verify the response contains product {string}")
	public void verify_the_response_contains_product(String string) {
	}

	@Then("Save the variant ID with specification {string}")
	public void save_the_variant_id_with_specification(String string) {
	}

	@Then("Save the cart ID")
	public void save_the_cart_id() {
	}

	@Given("User sets bearer authorization for Address endpoint")
	public void user_sets_bearer_authorization_for_address_endpoint() {
	}

	@When("User sets request body to add address {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
	public void user_sets_request_body_to_add_address(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
	}

	@When("User sends {string} request to the AddUserAddress endpoint")
	public void user_sends_request_to_the_add_user_address_endpoint(String string) {
	}

	@Then("Save the address ID")
	public void save_the_address_id() {
	}

	@When("User sets request body to create order with {string}, {string}, {string}, {string}, {string}, {string}")
	public void user_sets_request_body_to_create_order_with(String string, String string2, String string3, String string4, String string5, String string6) {
	}

	@Then("Verify the response message is {string} and save the order id")
	public void verify_the_response_message_is_and_save_the_order_id(String string) {
	}

}

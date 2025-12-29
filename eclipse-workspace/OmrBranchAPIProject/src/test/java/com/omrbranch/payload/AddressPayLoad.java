package com.omrbranch.payload;

import com.omrbranch.pojo.addUserAddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.stateList.CityList_Input_Pojo;

public class AddressPayLoad {
	
	public CityList_Input_Pojo addCityListPayload(int stateId) {
	    CityList_Input_Pojo cityList_Input_Pojo = new CityList_Input_Pojo(stateId);  
	    return cityList_Input_Pojo;
	  }

	  public AddUserAddress_Input_Pojo addAddressPayload(String firstName, String lastName, String mobile, String appt,
	      int stateId, int cityId, int countryId, String zipCode, String address, String addressType) {
	    AddUserAddress_Input_Pojo adduserAddress_Input_pojo = new AddUserAddress_Input_Pojo(firstName, lastName, mobile,
	        appt, stateId, cityId, countryId, zipCode, address, addressType);
	    return adduserAddress_Input_pojo;

	  }

//	  public UpdateUserAddress_Input_Pojo updateUserAddressPayload(String addressId, String firstName, String lastName,
//	      String mobile, String appt, int stateId, int cityId, int countryId, String zipCode, String address,
//	      String addressType) {
//	    UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = new UpdateUserAddress_Input_Pojo(addressId, firstName,
//	        lastName, mobile, appt, stateId, cityId, countryId, zipCode, address, addressType);
//	    return updateUserAddress_Input_Pojo;
//	  }
//
//	  public DeleteUserAddress_Input_Pojo deleteAddressPayload(String addressId) {
//	    DeleteUserAddress_Input_Pojo deleteUserAddress_Input_Pojo = new DeleteUserAddress_Input_Pojo(addressId);
//	    return deleteUserAddress_Input_Pojo;
//
//	  }



}

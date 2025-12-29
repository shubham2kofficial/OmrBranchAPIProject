package com.omrbranch.pojo.addUserAddress;

import com.omrbranch.pojo.stateList.Datum_City;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddUserAddress_Input_Pojo {
	
	 public String first_name;
	    public String last_name;
	    public String mobile;
	    public String apartment;
	    public int state;
	    public int city;
	    public int country;
	    public String zipcode;
	    public String address;
	    public String address_type;

}

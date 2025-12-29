package com.omrbranch.pojo.getUserAddress;

import java.util.ArrayList;

import lombok.Data;


@Data

public class GetUserAddress_Output_Pojo {
	
	public int status;
    public String message;
    public ArrayList<Datum_getUserAddress> data;

}

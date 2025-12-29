package com.omrbranch.pojo.getUserFavourite;

import java.util.ArrayList;

import lombok.Data;

@Data
public class GetUserFavourite_Output_Pojo {

	
	public int status;
    public String message;
    public ArrayList<Datum_UserFavourite> data;
    public int cart_count;
    public String currency;
}

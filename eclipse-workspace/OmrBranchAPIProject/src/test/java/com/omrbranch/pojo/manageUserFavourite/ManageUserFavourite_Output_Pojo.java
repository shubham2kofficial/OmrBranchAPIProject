package com.omrbranch.pojo.manageUserFavourite;

import java.util.ArrayList;

import lombok.Data;

@Data
public class ManageUserFavourite_Output_Pojo {

	public int status;
    public String message;
    public ArrayList<Datum_ManageUser> data;
    public int cart_count;
    public String currency;
    
    

}

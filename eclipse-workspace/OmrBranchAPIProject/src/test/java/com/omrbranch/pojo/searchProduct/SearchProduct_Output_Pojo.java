package com.omrbranch.pojo.searchProduct;

import java.util.ArrayList;

import lombok.Data;

@Data
public class SearchProduct_Output_Pojo {
	
    public int status;
    public String message;
    public ArrayList<Datum_SearchProduct> data;
    public String currency;

}

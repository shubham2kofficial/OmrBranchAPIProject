package com.omrbranch.pojo.productList;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductList_Output_Pojo {
	
	
	 public int status;
	    public String message;
	    public String currency;
	    public ArrayList<Datum_ProductList> data;
	    public String banner;
	    public int cart_count;

}

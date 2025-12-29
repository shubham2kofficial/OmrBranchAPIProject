package com.omrbranch.pojo.manageUserFavourite;

import java.util.ArrayList;

public class Datum_ManageUser {
	
	 public int id;
	    public String product_code;
	    public String image;
	    public String name;
	    public String description;
	    public String manage_stock;
	    public String quick_grab;
	    public String is_exclusive;
	    public String status;
	    public int cart_count;
	    public String price;
	    public String special_price;
	    public String original_special_price;
	    public int discount;
	    public ArrayList<Integer> product_variation_option;
	    public int product_variation_id;
	    public ArrayList<Variation_ManageUser> variations;
	    public int is_favorite;

}

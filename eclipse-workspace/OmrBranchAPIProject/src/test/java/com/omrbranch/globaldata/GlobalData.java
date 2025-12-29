package com.omrbranch.globaldata;

import lombok.Data;

@Data
public class GlobalData {
	
	private static GlobalData globalDataInstance;
	private GlobalData() {
		
	}
	
	public synchronized static GlobalData getGlobalDataInstance() {
		if (globalDataInstance==null) {
			globalDataInstance=new GlobalData();
		}
		return globalDataInstance;
	}
	
	
	
	private int statusCode;
	private String logtoken;
	private int stateId;
	private int cityId;
	private int addressId;
	private int idFruitNut;
	private int variationId;
	private String specificationId;
	private int productIdd;
	private int categoryId;
	private int cartId;

}

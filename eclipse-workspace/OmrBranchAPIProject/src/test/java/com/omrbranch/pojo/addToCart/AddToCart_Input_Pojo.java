package com.omrbranch.pojo.addToCart;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddToCart_Input_Pojo {
	
	public int product_id;
    public int product_variation_id;
    public String type;

}

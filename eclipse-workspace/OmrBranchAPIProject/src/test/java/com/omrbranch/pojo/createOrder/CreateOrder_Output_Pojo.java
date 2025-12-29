package com.omrbranch.pojo.createOrder;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrder_Output_Pojo {
	public int status;
    public String message;
    public String currency;
    public CreateOrderData data;
    public int order_id;
}

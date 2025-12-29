package com.omrbranch.pojo.login;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@lombok.Data
@NoArgsConstructor
@AllArgsConstructor

public class PostmanBasicAuthLogin_Output_Pojo {
	
	//Read - Output (we are providing this name text in class name)
	//Write - Input
	
	//https://json2csharp.com/code-converters/json-to-pojo  (Using this website to convert json to pojo)
	
	public int status;
    public String message;
    public Data data;
    public String refer_msg;
    public int cart_count;
    public String role;

}

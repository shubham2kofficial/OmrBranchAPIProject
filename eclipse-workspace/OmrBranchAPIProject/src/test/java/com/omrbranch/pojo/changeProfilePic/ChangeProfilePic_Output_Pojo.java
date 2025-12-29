package com.omrbranch.pojo.changeProfilePic;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChangeProfilePic_Output_Pojo {
	
	public int status;
    public String message;
    public Data_ChangeProfile data;
    public int cart_count;

}

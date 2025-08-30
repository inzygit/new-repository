package com.financialtracker.util;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;


//coustom response padding  
public class ResponseUtil {
	public static Map<String,Object> frameResponse(String message,HttpStatus status){
		Map<String,Object> response=new HashMap<>();
		response.put("message", message);
		response.put("status", status);
		response.put("timeStamp", new Date());
		return response;
	}
	
	public static Map<String,Object> frameResponse(String message,HttpStatus status,Object data){
		Map<String,Object> response=new HashMap<>();
		response.put("message", message);
		response.put("status", status);
		response.put("timeStamp", new Date());
		response.put("data", data);
		return response;
	}

}

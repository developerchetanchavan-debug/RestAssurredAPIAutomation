package com.chetan;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class Basics {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		// Validate if Add place API is working as expected
		
		// given - all input details
		// when - Submit the response , https method
		// Then - Validate the response
		
		RestAssured.baseURI ="https://rahulshettyacademy.com";
		given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body("{\r\n"
				+ "  \"location\": {\r\n"
				+ "    \"lat\": 18.383494,\r\n"
				+ "    \"lng\": 72.427362\r\n"
				+ "  },\r\n"
				+ "  \"accuracy\": 50,\r\n"
				+ "  \"name\": \"Dombivali\",\r\n"
				+ "  \"phone_number\": \"(+91) 547142159\",\r\n"
				+ "  \"address\": \"Dombivali , Navi Mumbai\",\r\n"
				+ "  \"types\": [\r\n"
				+ "    \"New park\",\r\n"
				+ "    \"new area\"\r\n"
				+ "  ],\r\n"
				+ "  \"website\": \"https://rahulshettyacademy.com/\",\r\n"
				+ "  \"language\": \"French-IN\"\r\n"
				+ "}").when().post("maps/api/place/add/json")
		.then().log().all().assertThat().statusCode(200);
		
		
		
		
	}
}

package newpackage;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.Payload;

public class BasicAPI2 {

	// TODO Auto-generated method stub
	// Validate if Add place API is working as expected

	// given - all input details
	// when - Submit the response , https method
	// Then - Validate the response

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RestAssured.baseURI ="https://rahulshettyacademy.com";
		String response=given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
				.body(Payload.AddPlace()).when().post("maps/api/place/add/json")
				.then().log().all().assertThat().statusCode(200).body("scope",equalTo("APP"))
				.header("server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();

		System.out.println(response);

		JsonPath js=new JsonPath(response); // Parsing JSON

		String placeID=js.getString("place_id");

		System.out.println("Place ID = "+ placeID);

		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

		String putReponse=Payload.putPlace();

		putReponse=putReponse.replace("14cd145bcba69a08effd70310a31f7f2",placeID);
		putReponse=putReponse.replace("Dombivali New Area", "Navi Mumbai Area");

		String responseforPut=given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
				.body(putReponse)
				.when().put("maps/api/place/update/json")
				.then().assertThat().log().all().statusCode(200).body("msg",equalTo("Address successfully updated"))
				.header("server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();

		System.out.println("Response Put = "+ responseforPut);
		
		RestAssured.baseURI ="https://rahulshettyacademy.com";RestAssured.baseURI ="https://rahulshettyacademy.com";
		
	}

}

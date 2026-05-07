import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import FILES.ReusableMethods;
import FILES.payload;
import org.testng.Assert;

public class Basics {

	public static void main(String[] args) {
		//w ggogle maps mozemy dodawac edytowac i usuwac nowe miejsce i to bedzie testowane ponizej
		//add place dodaje nowe miejsce update Place updatuje i Get place wywala dane tego miejsca
		
		//1. TWORZYMY NOWE MIEJSCE
		// Validate if Add Place API is working as expected
		//resource and HTTP method will always go with when method
		RestAssured.baseURI= "https://rahulshettyacademy.com";
		given().log().all().queryParam("key", "qaclick123") // to access API we use wueryPAram to authenticate 
			   .header("Content-Type","application/json")
			   .body(payload.AddPlace())
			   .when().post("maps/api/place/add/json")
			   .then().log().all().assertThat().statusCode(200)
			   					               .body("scope", equalTo("APP")) // assertThat i mozemy sprawdzac kilka rzeczy m.in czy klucz sope ma artosć APP w body
											   .header("server", "APache/2.4.18"); //teraz chcemy sprawdzic w Headerze czy klucz Server jest rowny APache/2.4.18

		
		//2. UPDEJTUJEMY NOWO DODANE MIEJSCE
		//Add place -> update Place with new Address -? get Place to validate if New Address is present in response		
		RestAssured.baseURI= "https://rahulshettyacademy.com";
		String response=given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(payload.AddPlace())
		.when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP"))
		.header("server", "Apache/2.4.18 (Ubuntu)").extract().response().asString();//kiedy chcemy extract response into string
		
		System.out.println(response);
		
		JsonPath js = new JsonPath(response); //takes string as input and convert it as JSON. it will help to pass json in response aboce; now js obect will have knowladge about your json
		String placeId = js.getString("place_id");
		String newAddress = "70 summer Walk, Africa";
		//Update Place
		given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body("{\r\n" + 
				"\"place_id\":\""+placeId+"\",\r\n" + 
				"\"address\":\""+newAddress+"\",\r\n" + 
				"\"key\":\"qaclick123\"\r\n" + 
				"}")
		.when().put("maps/api/place/update/json")
		.then().assertThat().statusCode(200).body("msg", equalTo("Address successfullly updated"));

		//GET Place api to check if our update was successful for GET method there is no point to provide as header
		String getPlaceResponse = given().log().all().queryParam("key", "qaclick123")
		.queryParam("place_id", placeId) // to get to this API by get wee need to provide 2 quesry paramiters such as key and plaseID
		.when().get("maps/api/place/update/json")
		.then().assertThat().statusCode(200).body("msg",  equalTo("Address successfullly updated")).extract().response().asString();
	
		JsonPath jsonobject = ReusableMethods.convertStringToJSON(getPlaceResponse);
		String actualAddress = jsonobject.get("address");
		Assert.assertEquals(actualAddress, newAddress);
	}

}

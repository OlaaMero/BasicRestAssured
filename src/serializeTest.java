import io.restassured.RestAssured;
import io.restassured.response.Response;
import pojo.AddPlace;
import pojo.Location;
import static io.restassured.RestAssured.given;
import java.util.ArrayList;
import java.util.List;


public class serializeTest {

public static void serialize() 
{
	RestAssured.baseURI="https://rahulshettyacademy.com";
	AddPlace p = new AddPlace();
	ArrayList<String> listOfTypes = new ArrayList<String>();
	listOfTypes.add("shoe park");
	listOfTypes.add("shop");

	Location l = new Location();
	l.setLat(-34.2222);
	l.setLng(-34.2334);
	
	p.setAccurancy(50);
	p.setAddress("29, side layout, cohen 90");
	p.setLanguage("polish");
	p.setLocation(l);
	p.setPhone_number("(+01) 98778 8909");
	p.setTypes(listOfTypes);
	p.setWebsite("hhtps://google.com");
	p.setName("Frontline");
	
	Response response = given().queryParam("key","qaclick123")
	.body(p)
	.when().post("/maps/api/place/add/json")
	.then().statusCode(200).extract().response();
}
}

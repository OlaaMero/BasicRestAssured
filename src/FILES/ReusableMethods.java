package FILES;

import io.restassured.path.json.JsonPath;

public class ReusableMethods {

	public static JsonPath convertStringToJSON(String response) 
{
	JsonPath js = new JsonPath(response);
	return js;
}
}

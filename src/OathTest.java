import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import FILES.ReusableMethods;
import pojo.Api;
import pojo.GetCourse;
import pojo.WebAutomation;

public class OathTest {

	public static void main(String[] args) {
//to sie najpierw autoryzujemy
		String response = given()
		.formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com") //zobacz sobie w Body w postmanie to formData. to poprostu stores key-value pars
		.formParams("client_seceret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParams("grand_type", "client_credentials")
		.formParams("scope", "trust")
		.when().log().all().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
		.asString();
		
		String accessToken = ReusableMethods.convertStringToJSON(response).getString("access_token");
		
		//api GetCourse - -tu chcemy sie dostac do detali kursu dlatego dajemy get. tdo tego potrzebujemy acccess_tokenu z poprzedniego calla
		GetCourse gc = given()
		.queryParam("access_token", accessToken)
		.when().log().all().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
        .as(GetCourse.class);//convert response into java object with help of GetCourse  class
		
		gc.getLinkedin();//if we want ot retrive ";inkedin",
		gc.getCourses().getApi().get(1);// we want to see course price under api. get API is returning object - > it is list of object, we put 1 becuse it is in indext of 2
		
		//print price of soup UI title without using any index
		List<Api> apiCourses = gc.getCourses().getApi();
		for (int i=0; i<apiCourses.size(); i++)
		{
			if(apiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoupUI Webservices testing")) 
			{
				apiCourses.get(i).getPrice();
			}
		}
		
		
		//print all course titles in webAutomation
		String[] expectedWebAutomationCourseTitles= {"Selenium Webdriver Java","Cypress","Protractor"};
		List<WebAutomation> webAutomationCourses = gc.getCourses().getWebAutomation();
		ArrayList<String> aktualnalista = new ArrayList<String>();//for dynamic array we use Array List becuse we dont know how manu elements are there
		
		for(int i=0;i<webAutomationCourses.size();i++) 	
		{
			aktualnalista.add(webAutomationCourses.get(i).getCourseTitle());
		}		
		
		List<String> oczekiwanalista= Arrays.asList(expectedWebAutomationCourseTitles);
		Assert.assertTrue(aktualnalista.equals(oczekiwanalista));
		
	}

}

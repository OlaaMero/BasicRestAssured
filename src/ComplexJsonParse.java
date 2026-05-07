import org.testng.Assert;

import FILES.payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {


public static void main(String[] args)
{	
	JsonPath js = new JsonPath(payload.CoursePrice());
	
//1. Print No of courses returned by API	
	int countNumberOfCourses = js.getInt("courses.size()"); //size() can be only applied in arrays. It will anount elements in array
	
	
//2.Print Purchase Amount
	int totalAmountOfPurches = js.getInt("dashboard.purchaseAmount");

//3. Print Title of the first course
	String titleOfFirstCOurse = js.get("courses[0].title"); //you could also use getString method but by defualt get metho returns String also

//4. Print All course titles and their respective Prices
for(int i=0; i<countNumberOfCourses; i++) 
{
	String title = js.get("courses["+i+"].title");
	int prices = js.get("courses["+i+"].price");
	System.out.println(title + "has title: "+ prices);
}

//5. Print no of copies sold by RPA Course
for(int i=0; i<countNumberOfCourses; i++) 
{
	String titles = js.get("courses["+i+"].title");
	if(titles.equals("RPA")) 
	{
		int copies = js.get("courses["+i+"].copies");
		System.out.println(copies);
		break;
	}
}

//6. Verify if Sum of all Course prices matches with Purchase Amount
int SumOfAllPrices=0;
for(int i=0; i<countNumberOfCourses; i++) 
{
	SumOfAllPrices += js.getInt("courses["+i+"].price") * js.getInt("courses["+i+"].copies");
}
Assert.assertEquals(totalAmountOfPurches, SumOfAllPrices);

}
}

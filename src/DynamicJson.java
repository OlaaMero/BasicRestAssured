import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import FILES.ReusableMethods;
import FILES.payload;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.nio.file.Files;
import java.nio.file.Paths;


public class DynamicJson {

    ThreadLocal<String> createdId = new ThreadLocal<>(); //

	//ponizej test uzywajac AddBook kt jest POST requestem, znajdz to w folderze "API+RestAssured" w dok. "Library+API"
	@Test(dataProvider="BooksData")
	public void addBooks(String isbn, String aisle) 
	{
		RestAssured.baseURI = "http://216.10.245.166";
		String response= given().header("Content-Type","application/json").body(payload.AddBook(isbn,aisle))
		.when().post("/Library/Addbook.php")
		.then().assertThat().statusCode(200).extract().response().asString();
		
		String id = ReusableMethods.convertStringToJSON(response).get("ID");
		createdId.set(id);
	}
	
	@Test(dependsOnMethods = "addBooks", dataProvider="BooksData")
	public void deleteBooks( String isbn, String aisle) 
	{
		RestAssured.baseURI = "http://216.10.245.166";
		String id = createdId.get();
		
		 given().header("Content-Type","application/json").body(payload.DeleteBook(id))
				.when().post("/Library/DeleteBook.php")
				.then().assertThat().statusCode(200).body("msg", equalTo("book is successfully deleted"));
				
	}
	
	@Test(dataProvider="BooksData")
	public void addBooksUsingExternalJsonFile(String isbn, String aisle) 
	{
		RestAssured.baseURI = "http://216.10.245.166";
		//convrty content of file into String becuase .body() accept string values therefore we use Files class
		
		
		given().header("Content-Type","application/json").body( new String (Files.readAllBytes(Paths.get("C:\\Users\\Documents\\addPlace.json")))
		.when().post("/Library/Addbook.php")
		.then().assertThat().statusCode(200);
		
	}
	
	@DataProvider(name="BooksData")	public Object[][] getData() 
	{
		//multi dimentional array - it is collection of arrays with double []. array = collection of elements
		//in this case each array will have info of 1 book
		 return new Object[][] {
			 {"ojwoj","234"},
			 {"hello","443"}
			 }; 
	}
	
}

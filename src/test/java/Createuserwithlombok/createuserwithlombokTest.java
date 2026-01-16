package Createuserwithlombok;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

//import CreateuserwithPoJo.User;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class createuserwithlombokTest {


	public String getRandomEmailid() {
		return "Alan.Kirlin117"+System.currentTimeMillis()+"@hotmail.com";
	}
	@Test
	public void creatuserTest() {
		
		
		RestAssured.baseURI="https://gorest.co.in";
	String emailId=	getRandomEmailid();
	
	// create object of userlombok pojo class
	//User user= new User("shashi",emailId,"male","active");
	
	Userlombok user= new Userlombok("kala", emailId, "male", "active");
	
	
	
	int userId=given().log().all()
	.contentType(ContentType.JSON)
	.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
	.body(user)// serialization java object to json
	.when()
	.post("/public/v2/users")
	.then().log().all()
	.assertThat()
	.statusCode(201)
	.extract()
	.path("id");
	System.out.println("user id"+userId);
	
	
	}
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


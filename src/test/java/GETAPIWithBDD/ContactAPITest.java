package GETAPIWithBDD;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class ContactAPITest {
	
	
	@Test
	public void getAllContactsTest() {
		
		RestAssured.baseURI="https://thinking-tester-contact-list.herokuapp.com";
		
		given().log().all()
		.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OGRjM2I2NTM1OTE2NDAwMTViYTliZDciLCJpYXQiOjE3NTkyNjM1ODl9.LQt37RzR2RktGUn_OZm3rHsmqbxALEynMfhaPDktnwc")
		.when()
		.get("/contacts")
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.and()
		.contentType(ContentType.JSON);
		
		
	}
	@Test
	
public void getAllContactsWithWrongAuthTest() {
		
		RestAssured.baseURI="https://thinking-tester-contact-list.herokuapp.com";
		
		given().log().all()
		.header("Authorization","Bearer iJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OGRjM2I2NTM1OTE2NDAwMTViYTliZDciLCJpYXQiOjE3NTkyNjM1ODl9.LQt37RzR2RktGUn_OZm3rHsmqbxALEynMfhaPDktnwc")
		.when()
		.get("/contacts")
		.then().log().all()
		.assertThat()
		.statusCode(401)
		.and()
		.contentType(ContentType.JSON);

}
	
	
	@Test
public void getAuthoriztionerrorsTest() {
		
		RestAssured.baseURI="https://thinking-tester-contact-list.herokuapp.com";
		
	String errormessage=given().log().all()
		.header("Authorization","Bearer iJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OGRjM2I2NTM1OTE2NDAwMTViYTliZDciLCJpYXQiOjE3NTkyNjM1ODl9.LQt37RzR2RktGUn_OZm3rHsmqbxALEynMfhaPDktnwc")
		.when()
		.get("/contacts")
		.then().log().all()
		.extract()
		.path("error");
	System.out.println("Error message"+errormessage);
	Assert.assertEquals(errormessage, "Please authenticate.");
		
	}
	
	
}
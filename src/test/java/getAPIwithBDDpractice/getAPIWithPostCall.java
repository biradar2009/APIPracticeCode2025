package getAPIwithBDDpractice;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class getAPIWithPostCall {
	
	@Test
	
	public void getAPIwithPostCallTest() {
		
		
		RestAssured.baseURI="https://thinking-tester-contact-list.herokuapp.com";
		
		given().log().all()
		.header("Authorization","Bearer 876d4")
		.when()
		.get("/contacts")
		.then()
		.assertThat()
		.statusCode(401);
		
				
		
		
	}
	
	
	
	
	@Test
public void getAPIwitherrormsgTest() {
		
		
		RestAssured.baseURI="https://thinking-tester-contact-list.herokuapp.com";
		
	String errormsg=	given().log().all()
		.header("Authorization","Bearer 876d4")
		.when()
		.get("/contacts")
		.then().log().all()
		.extract()
		.path("error");
	System.out.println(errormsg);
	
	Assert.assertEquals(errormsg, "Please authenticate.");
		
				
		
		
	}


}

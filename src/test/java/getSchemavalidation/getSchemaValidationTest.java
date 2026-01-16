package getSchemavalidation;

import org.testng.annotations.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import java.io.File;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;


public class getSchemaValidationTest {
	
//	@Test
//	public void getSchemaValidationTest() {
//		
//		RestAssured.baseURI=("https://gorest.co.in");
//		given().log().all()
//		.header("Authorization", "Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
//		.when()
//		.get("/public/v2/users")
//		.then()
//		.assertThat()
//		.statusCode(200)
//		.body(matchesJsonSchemaInClasspath("getUserSchema.json"));
//		
//		
//		
//	}
	
	
	
	@Test
	public void createUserSchemaValidationTest() {
		
		RestAssured.baseURI=("https://gorest.co.in");
		given().log().all()
		.header("Authorization", "Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.body(new File("./src/test/resources/newUser.json"))
		.contentType(ContentType.JSON)
		.when().log().all()
		.post("/public/v2/users")
		.then().log().all()
		.assertThat()
		.statusCode(201)
		.body(matchesJsonSchemaInClasspath("getUserSchema.json"));
		
		
		
	}
	
	
	
	
	

}

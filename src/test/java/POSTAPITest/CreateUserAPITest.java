package POSTAPITest;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateUserAPITest {
	
	public String getRandomEmailid() {
		return "Alan.Kirlin117"+System.currentTimeMillis()+"@hotmail.com";
	}
	@Test
	public void createUserWithJsonStringTest() {
		
		
		
		RestAssured.baseURI="https://gorest.co.in";
		String emailid=getRandomEmailid();
		
		given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.body("{\r\n"
				+ "    \"name\": \"Tenali 222\",\r\n"
				+ "    \"gender\": \"male\",\r\n"
				+ "    \"email\": \"" +emailid+"\",\n"
				+ "    \"status\": \"active\"\r\n"
				+ "}")
		
	.when()
	.post("/public/v2/users")
	.then().log().all()
	.assertThat()
	.statusCode(201);
	}
	
	
	
	
	@Test
	
public void createUserWithJsonFileStringTest() throws IOException {
		
		
		
		RestAssured.baseURI="https://gorest.co.in";
		String emailid=getRandomEmailid();
		
		
		//convert json file content to string
	String rawJson=	new String(Files.readAllBytes(Paths.get("./src/test/resources/json/user.json")));
	
	String updatedjson=	rawJson.replace("{{email}}",emailid);
	int userId=	given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.body(updatedjson)
		
	.when()
	.post("/public/v2/users")
	.then().log().all()
	.assertThat()
	.statusCode(201)
		
		.extract()
		.path("id");
		System.out.println("user id is"+userId);
		
	}
	
	
	
	
	

}

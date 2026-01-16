package CreateUsewithPostAPI;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.equalTo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateuserWithPOst {
	
	
		
		public String getRandomEmailid() {
			return "Alan.Kirlin117"+System.currentTimeMillis()+"@hotmail.com";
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
			
			
			//2. get uer id by using sameuserid
			
			given()
			.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
			.when()
			.get("/public/v2/users/"+userId)
			.then()
			.assertThat()
			.statusCode(200)
			.and()
			.body("id",equalTo(userId));
			
			
		}
}

package postAPIscenario;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class PostAPIScenario {
//	//create user---useid is created
//	check
//	getcall:get singleuser id
//	/users/userid
//	
//	Scenario:Put
//	1.post:create userid 123
//	2.get:get userid 123
//	3.put update userid 123
//	4. get userid 123//
	
	
//	Scenario:delete
//	1.post:create userid 123
//	2.get:get userid 123
//	3.delete  userid 123
//	4. get userid 123//---404 error
	
	
//	Scenario Get-getUser
	//	1.post:create userid 123
//	2.get:get userid 123
	
	public String getRandomEmailid() {
		return "shashikalabiradr25" + System.currentTimeMillis()+"@gmail.com";	
		}
	

//	@Test
//	public void bodyWithPDfTest() throws IOException {
//		RestAssured.baseURI="https://gorest.co.in";
//		
//String emailId=		getRandomEmailid();
//
//System.out.println(emailId);
//
////Convert jsonfile to String:
//
//
//String rawJson=new String(Files.readAllBytes(Paths.get("./src/test/resources/json/user.json")));
//String updatedEmail=rawJson.replace("{{email}}",emailId);
//		given().log().all()
//		
//		.contentType(ContentType.JSON)
//		.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
//	
//		.body(updatedEmail)
//		
//		
//		.when()
//		.post("/public/v2/users")
//		.then().log().all()
//		.assertThat()
//		.statusCode(201)
//				.extract()
//		.path("id");
//		
//		
		
			
	
	
		
//	}
	
	
	@Test
	public void createUserTesttTest() throws IOException {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		String emailId = getRandomEmailid();
		
		//convert the json file content to string:
		//String rawJson = new String(Files.readAllBytes(Paths.get("./src/test/resources/json/user.json")));
		//String updatedJson = rawJson.replace("{{email}}", emailId);		
		
		int userId = given().log().all()
			.contentType(ContentType.JSON)
			.header("Authorization", "Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
			//.body(updatedJson)
			
			.body("{\n"
					+ "    \"name\": \"Api Automation\",\n"
					+ "    \"gender\": \"male\",\n"
					+ "    \"email\": \""+emailId+"\",\n"
					+ "    \"status\": \"active\"    \n"
					+ "}")
	    .when()
	    	.post("/public/v2/users")
	    .then().log().all()
	    	.assertThat()
	    		.statusCode(201)
	    			.extract()
	    				.path("id");
		System.out.println("user id: "+ userId);
		
		//2.get a User by using same user
		
		given().log().all()
		.header("Authorization", "Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.when().log().all()
		.get("/public/v2/users/"+userId)
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.and()
	.body("id",equalTo(userId))
		.body("name",equalTo("Api Automation"))
		.body("email",equalTo(emailId));
	}
	
	

	
	
}

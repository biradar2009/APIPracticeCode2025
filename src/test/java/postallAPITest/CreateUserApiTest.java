package postallAPITest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

public class CreateUserApiTest {
	
	
	
	public String getRandomemailid() {
		return "shashi22" + System.currentTimeMillis()+"@gmail.com";
	}
	
	
	
//	@Test
//	
//	public void CreateUserWithJsonStringTest() {
//		RestAssured.baseURI="https://gorest.co.in";
//String emailid=		getRandomemailid();
//	given().log().all()
//	.contentType(ContentType.JSON)
//	.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
//	.body("{\n"
//			+ "    \"name\": \"shashi33\",\n"
//			+ "    \"gender\": \"male\",\n"
//			+ "    \"email\": \""+emailid+"\",\n"
//			+ "    \"status\": \"active\"\n"
//			+ "}")
//	.when().log().all()
//	.post("/public/v2/users")
//	.then().log().all()
//		.assertThat()
//		.statusCode(201);
//	
//	
//	
//	
//	}
//	@Test
//	public void createUserWithJsonFileTest() {
//		
//		RestAssured.baseURI="https://gorest.co.in";
//		//String emailid=		getRandomemailid();
//			given().log().all()
//			.contentType(ContentType.JSON)
//			.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
//			.body(new File("./src/test/resources/json/user.json"))
//			.when().log().all()
//			.post("/public/v2/users")
//			.then().log().all()
//				.assertThat()
//				.statusCode(201);
//		
//	}
	@Test
	
public void createUserWithJsonFilewithReplaceTest() throws IOException {
	
	RestAssured.baseURI="https://gorest.co.in";
	String emailid=		getRandomemailid();
	
//	convert jsonfile to string
		
String rawJson=		new String(Files.readAllBytes(Paths.get("./src/test/resources/json/user.json")));

String updatJson=rawJson.replace("{{email}}", emailid);
		given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		//.body(new File("./src/test/resources/json/user.json"))
		.body(updatJson)
		.when().log().all()
		.post("/public/v2/users")
		.then().log().all()
			.assertThat()
			.statusCode(201);
		
	}
	
	
	
	
	
	
	
}

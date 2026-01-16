package putAPIScenario;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;

public class UpdateUserAPIwithJsonBody {
	public String getRandomEmailId() {
	return 	"shashikala25"+System.currentTimeMillis()+"@gmail.com";
	}
	
	
	
	
	@Test
	public void updateUserwithPutTest() {
		RestAssured.baseURI="https://gorest.co.in";
		
		String emailId=getRandomEmailId();
		System.out.println("-----------put call-------------------");
		
	int userId=	given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization", "Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.body("{\n"
				+ "    \"name\": \"Api Automation\",\n"
				+ "    \"gender\": \"male\",\n"
				+ "    \"email\": \""+emailId+"\",\n"
				+ "    \"status\": \"active\"    \n"
				+ "}")
		.when()
		.post("/public/v2/users")
		.then()
		.assertThat()
		.and()
		.statusCode(201)
		.extract()
		.path("id");
	System.out.println("UserIdis:"+userId);
	System.out.println("-----------getcall-------------------");
	
	//2.get user
	
	given().log().all()
	.header("Authorization", "Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
	.when().log().all()
	.get("/public/v2/users/"+userId)
	.then().log().all()
	.assertThat()
	
	.statusCode(200)
	.and()
	.body("id",equalTo(userId))
	.body("name", equalTo("Api Automation"));
	
	
	
		
		
	System.out.println("-----------delete call-------------------");
	
	//3deleteuser
	
	given().log().all()
	.header("Authorization", "Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
	.body("{\n"
			+ "    \"name\": \"Api Automation\",\n"
			+ "    \"gender\": \"male\",\n"
			+ "    \"email\": \""+emailId+"\",\n"
			+ "    \"status\": \"active\"    \n"
			+ "}")
	.when().log().all()
	.delete("/public/v2/users/"+userId)
	.then().log().all()
	.assertThat()
	.statusCode(204);
	
	//4.
	given().log().all()
	.header("Authorization", "Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
	.when().log().all()
	.get("/public/v2/users/"+userId)
	.then().log().all()
	.assertThat()
	
	.statusCode(404);
	
	
	
	}
	

}

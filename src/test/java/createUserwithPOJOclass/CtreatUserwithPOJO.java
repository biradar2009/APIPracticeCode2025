package createUserwithPOJOclass;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;

public class CtreatUserwithPOJO {
	
	public String getRandomEmailId() {
		return 	"shashikala25"+System.currentTimeMillis()+"@gmail.com";
		}
	
	
	
	@Test
	public void createUserTest() {
		RestAssured.baseURI="https://gorest.co.in";
		String emailId= getRandomEmailId();
		
				
			User user= new User("prakahar",emailId,"Female","active");	
		//User user= new User();
			
			
	int userId=	given().log().all()
		
		.contentType(ContentType.JSON)	
			.header("Authorization", "Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		//create object of userclass
			
		.body(user)
		.when().log().all()
		.post("/public/v2/users")
		.then().log().all()
		.assertThat()
		.statusCode(201)
		.and()
		.extract()
		.path("id");
	System.out.println("userid is"+userId);
	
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
		.body("name", equalTo(user.getName()));
		
		
	}

}

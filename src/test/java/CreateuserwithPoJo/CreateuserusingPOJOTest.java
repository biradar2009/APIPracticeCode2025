package CreateuserwithPoJo;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import CreateuserwithPoJo.User;

public class CreateuserusingPOJOTest {

	
	
	
	
	public String getRandomEmailid() {
		return "Alan.Kirlin117"+System.currentTimeMillis()+"@hotmail.com";
	}
	@Test
	public void creatuserTest() {
		
		
		RestAssured.baseURI="https://gorest.co.in";
	String emailId=	getRandomEmailid();
	
	//create object of User class:
	User user= new User("shashi",emailId,"male","active");
	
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
	
	
	//get userID
	
	
	
	given().log().all()
	.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
	.when()
	.get("/public/v2/users/"+userId)
	.then().log().all()
	.assertThat()
	.statusCode(200)
	.and()
	.body("id",equalTo(userId))
	.body("name",equalTo(user.getName()))
	.body("status",equalTo(user.getStatus()))
	.body("email",equalTo(emailId));
	
	}
	
	//put call
	
	user.setName("kalabiradr");
	user.setStatus("inactive");
	given().log().all()
	.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
	.when()
	.put("/public/v2/users/"+userId)
	.then().log().all()
	.assertThat()
	.statusCode(200)
	.and()
	.body("id",equalTo(userId))
	.body("name",equalTo(user.getName()))
	.body("status",equalTo(user.getStatus()))
	.body("email",equalTo(emailId));
	
	
	
	
}

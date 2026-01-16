package requestResponseSpecification;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.RestAssured;
//import static io.restassured.RestAssured.*;

public class RequestSpecificationTest {
	
	
	//jsonplaceholder.typicode.com/posts
	
//	@Test
//	public void requestResponseTest() {
//RequestSpecification requestSpec=		
//				RestAssured.given().log().all()
//					.baseUri("https://jsonplaceholder.typicode.com")
//						.header("Content-Type","application/json");
//
//	
////1./post
//
//requestSpec.get("/posts")
//.then().log().all()
//.statusCode(200);
////2 comments
//requestSpec.get("/comments")
//.then().log().all()
//.statusCode(200);
//	
//
////post creatpost using call
//
//requestSpec.body("")//need to supply body
//.post("/post")
//.then().log().all()
//.statusCode(201);
//	
//	}
	
	
	@Test
	public void goRestAPiTest() {
RequestSpecification requestSpec=		RestAssured.given().log().all()
.baseUri("https://gorest.co.in")
.queryParam("name", "karim")
.header("Content-Type","application/json")
.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b");

requestSpec.get("/public/v2/users")
.then().log().all()
.statusCode(200);
//2. specific user
requestSpec.get("/public/v2/users/8322779")
.then().log().all()
.statusCode(200);




	}
	

}
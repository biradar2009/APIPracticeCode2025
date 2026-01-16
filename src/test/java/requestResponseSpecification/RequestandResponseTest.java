package requestResponseSpecification;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;
public class RequestandResponseTest {
	RequestSpecification requestSpec,requestquerySpec,requestInvalidAuthSpec;
	ResponseSpecification responseSpec,responseInvalidSpec;
	
	@BeforeTest
	public void setup() {
		requestSpec=given().log().all()
				.baseUri("https://gorest.co.in")
		.header("Content-Type","application/json; charset=utf-8")
		.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b");
		
		
		requestquerySpec=given().log().all()
		.baseUri("https://gorest.co.in")
		.queryParam("name", "karim")
.header("Content-Type","application/json; charset=utf-8")
.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b");
		
		
		
		requestInvalidAuthSpec=given().log().all()
				.baseUri("https://gorest.co.in")
		.header("Content-Type","application/json; charset=utf-8")
		.header("Authorization","Bearer 111876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b");
	
		
		
		
		responseSpec=	expect().log().all()
				.statusCode(200)
				.header("Content-Type","application/json; charset=utf-8")
	.header("Server","cloudflare")
	.time(lessThan(5000L));
	
		responseInvalidSpec=	expect().log().all()
				.statusCode(401)
				.header("Content-Type","application/json; charset=utf-8")
	.header("Server","cloudflare")
	.time(lessThan(5000L));
		
		}
	
	@Test
	public void getUserTest() {
		requestSpec.get("/public/v2/users")
		.then()
		.spec(responseSpec);
		
	}
	@Test
	public void getUserwithQueryTest() {
		requestquerySpec.get("/public/v2/users")
		.then()
		.spec(responseSpec);
		
	}
	
	
	@Test
	public void getUserwithInvalidAuthTest() {
		requestInvalidAuthSpec.get("/public/v2/users")
		.then().log().all()
		.spec(responseInvalidSpec);
		
	}
	

}

package ResponseSpecification;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpecificationTest {
	
	
	@Test
	
	public void getUsersTest() {
		
ResponseSpecification resSpec=		RestAssured.expect()
		.statusCode(200)
		.header("Content-Type", "application/json; charset=utf-8")
		.header("Server","cloudflare" );

RestAssured.given()
.baseUri("https://gorest.co.in")
.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
.when()
.get("/public/v2/users/")
.then()
.spec(resSpec);
	}

}

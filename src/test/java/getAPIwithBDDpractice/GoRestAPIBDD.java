package getAPIwithBDDpractice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class GoRestAPIBDD {
	
	@Test
	public void getallUserTest() {
		
		
		RestAssured.baseURI="https://gorest.co.in";
		given().log().all()
			.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
				.when().log().all()
					.get("/public/v2/users/")
						.then().log().all()
							.assertThat()
									.statusCode(200)
										.and()
										.statusLine("HTTP/1.1 200 OK");
										
										
	
	}
	
	
	@Test
	public void authTest() {
		RestAssured.baseURI="https://gorest.co.in";
		given().log().all()
		.header("Authorization","Bearer 1876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
			.when()
			.get("/public/v2/users/")
			.then()
			.assertThat()
			.statusCode(401);
	}

	
	
	@Test
	public void getSingleUserTest() {
		
		RestAssured.baseURI="https://gorest.co.in";
		given().log().all()
		.header("Authorization","Bearer 1876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.when()
		.get("/public/v2/users/8115262")
		.then()
		.assertThat()
		.statusCode(200);
	}
}

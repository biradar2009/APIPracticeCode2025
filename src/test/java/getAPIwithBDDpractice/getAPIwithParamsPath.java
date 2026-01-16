package getAPIwithBDDpractice;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class getAPIwithParamsPath {
	
	@Test
	
	public void getAPiAllUserPathParamTest() {

		RestAssured.baseURI="https://gorest.co.in";
		given().log().all()
		.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		///public/v2/users/8115262"
		.pathParams("userId",8115219)
		.when()
		.get("/public/v2/users/{userId}")
		.then()
		.assertThat()
		.statusCode(200);
	}

}

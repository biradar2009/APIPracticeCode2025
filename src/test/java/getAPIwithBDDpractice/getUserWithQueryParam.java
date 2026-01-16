package getAPIwithBDDpractice;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;

public class getUserWithQueryParam {
	
	
	@Test
	public void getQueryParamUserTest() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
		
		
		
		
		
	given().log().all()
		.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.queryParam("name","Gaurang " )
		.queryParam("status", "Inactive")
		.when().log().all()
		.get("/public/v2/users/")
		.then().log().all()
		.assertThat()
		.statusCode(200);
	
	
		
		
		
		
		
	}
	
	
	
	
public void getAPiAllUserHASHMapTest() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
		Map<String,String> userqueryMap=new HashMap<String,String>();
		userqueryMap.put("name", "Gaurang");
		userqueryMap.put("status", "Inactive");
		
	given().log().all()
		.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.queryParams(userqueryMap)
		.queryParams(userqueryMap)
		.when().log().all()
		.get("/public/v2/users/")
		.then().log().all()
		.assertThat()
		.statusCode(200);
	
	
		
		
		
		
		
	}

public void getAPiAllUserPathParamTest() {

	RestAssured.baseURI="https://gorest.co.in";
	given().log().all()
	.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
	///public/v2/users/8115262"
	.pathParams("userId",8115262)
	.when()
	.get("/public/v2/users/")
	.then()
	.assertThat()
	.statusCode(200);
}

}

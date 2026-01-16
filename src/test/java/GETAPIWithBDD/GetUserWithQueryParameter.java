package GETAPIWithBDD;

import org.testng.Assert;
import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class GetUserWithQueryParameter {
	
	
	
	@Test
	public void GetAllUserswithQueryparamTest(){
		
		RestAssured.baseURI="https://gorest.co.in";
		
		given().log().all()
.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.queryParam("name", "Ranjith")
		.queryParam("status", "Active")
		.when()
		.get("/public/v2/users/")
		.then()
		.assertThat()
		.statusCode(200)
		.and()
		.contentType(ContentType.JSON);
		
	}
	
	
	
	//hasmap
	

	@Test
	public void GetAllUserswithHashMapTest(){
		
		RestAssured.baseURI="https://gorest.co.in";
		Map<String,String>userQueryMap=new HashMap<String,String>();
		userQueryMap.put("name", "Rnajith");
		userQueryMap.put("Status", "active");
		
		given().log().all()
.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.queryParams(userQueryMap)
		.queryParams(userQueryMap)
		.when()
		.get("/public/v2/users/")
		.then().log().all()
		.assertThat()
		.statusCode(200)  
		.and()
		.contentType(ContentType.JSON);
		
	}
	
	
	
	

}

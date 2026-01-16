package jaywayJsonfunction;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class JsonJaywayFunction {
	
	
	
	@Test
	public void getProductAPITest() {
		
		
		RestAssured.baseURI="https://fakestoreapi.com";
		Response response=given().log().all()
		.when()
		.get("/products");
		response.prettyPrint();
		
		Assert.assertEquals(response.statusCode(), 200);
		
	String jsResponse=	response.getBody().asString();
	ReadContext ctx= JsonPath.parse(jsResponse);
ctx.read("")
}
}

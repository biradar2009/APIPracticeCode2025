package deserializationetcall;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class GetApiCall {
	public String getRandomEmailid() {
		return "Alan.Kirlin117"+System.currentTimeMillis()+"@hotmail.com";
	}
	@Test
	public void getStringUserTest() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
		String emailId= getRandomEmailid();
	 Lombokclass user=	new  Lombokclass(null,"shashi",emailId,"male","active");
	
	 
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
		
		
		
		//-----------------getcall----------------
		
		
Response response=	given().log().all()
	.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
	.when()
	.get("/public/v2/users/"+userId);

//de-d=serialization json to pojoclass--------------	
//using object maaper class coming jaks
ObjectMapper mapper= new ObjectMapper()	;
try {
	Lombokclass userRes=	mapper.readValue(response.getBody().asString(),Lombokclass.class);
	
	System.out.println(userRes);
	
	Assert.assertEquals(userRes.getName(), user.getName());
	
} catch (JsonMappingException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
} catch (JsonProcessingException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
		

}
	@Test
public void getStringALLUserTest() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
//		String emailId= getRandomEmailid();
//	 Lombokclass user=	new  Lombokclass(null,"shashi",emailId,"male","active");
	
	 
	 Response response= given().log().all()
			.contentType(ContentType.JSON)
			.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		//	.body(user)// serialization java object to json
			.when()
			.get("/public/v2/users");
	 response.prettyPrint();
	 Assert.assertEquals(response.statusCode(), 200);
	 
	 //Json array to POJO class
	ObjectMapper mapper= new ObjectMapper();
	try {
		Lombokclass[] users=	mapper.readValue(response.getBody().asString(), Lombokclass[].class);
		
		
		for(Lombokclass user:users) {
			
			System.out.println("id"+ user.getId());
			
		}
		
		System.out.println(users);
	} catch (JsonMappingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (JsonProcessingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
}
}

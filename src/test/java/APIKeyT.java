import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class APIKeyT {
	
	
	@Test
	
	public void googleGeminiAI() {
		
	RestAssured.baseURI	="https://ai.google.dev/gemini-api/docs#rest";
	
	RestAssured.given()
	.header()
	.contentType()
	.body()
	.when().urlEncodingEnabled(false)
	.post()
	.then().log().all()
	.assertThat()
	.statusCode();
		
	}
		
	

}

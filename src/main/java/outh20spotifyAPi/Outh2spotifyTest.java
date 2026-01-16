package outh20spotifyAPi;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Outh2spotifyTest {
	
	private String accessToken;
	
	@BeforeMethod
	public void getAccessToken() {
		
		RestAssured.baseURI="https://accounts.spotify.com";
	Response response=	RestAssured.given().log().all()
		.contentType(ContentType.URLENC)
		.formParam("grant_type", "client_credentials")
.formParam	("client_id","645dc3edcfa44e619e2dab9811b6a982")
.formParam	("client_secret","fd978f4a44894f318ed9a61a8ffd7573")
	.when().log().all()
	.post("/api/token");
	Assert.assertEquals(response.getStatusCode(), 200);
	response.prettyPrint();
accessToken=	response.jsonPath().getString("access_token");
	System.out.println("accessTokenis"+accessToken);
	
	}
	
	@Test
	public void getAlumSpotity() {
		
		RestAssured.baseURI="https://api.spotify.com";
		
		RestAssured.given().log().all()
		.headers("Authorization","Bearer "+accessToken)
		.when().log().all()
		.get("/v1/albums/4aawyAB9vmqN3uQ7FjRGTy")
	.then().log().all()
	.assertThat()
	.statusCode(200);
	}
	
	@Test
	public void getwithoAuth2Spotity() {
		
		RestAssured.baseURI="https://api.spotify.com";
		
		RestAssured.given().log().all()
		.auth().oauth2(accessToken)
		.when().log().all()
		.get("/v1/albums/4aawyAB9vmqN3uQ7FjRGTy")
	.then().log().all()
	.assertThat()
	.statusCode(200);
	}

}

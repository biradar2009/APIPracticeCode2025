package authAPI;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class BasicAuthAPITest {
	
	//basic ,diget.apikey,oauth2,JWT,bearer token
	
	
@Test()
	public void basicAuthTest() {
	
	RestAssured.baseURI="https://the-internet.herokuapp.com";
	RestAssured.given().log().all()
	.auth()
	.basic("admin", "admin")
	.when()
	.get("/basic_auth")
	.then()
	.assertThat()
	.statusCode(200);
	
		
		
		
	}

@Test()
public void digestAuthTest() {

RestAssured.baseURI="https://postman-echo.com";
RestAssured.given().log().all()
.auth()
.digest("postman", "password")
.when()
.get("/digest-auth")
.then()
.assertThat()
.statusCode(200);

	
	
	
}
@Test()
public void premitiveAuthTest() {

RestAssured.baseURI="https://the-internet.herokuapp.com";
RestAssured.given().log().all()
.auth()
.preemptive().basic("admin", "admin")
.when()
.get("/basic_auth")
.then()
.assertThat()
.statusCode(200);

	
	
	
}


}

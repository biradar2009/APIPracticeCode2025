import io.restassured.RestAssured;

public class AuthAPI {

	
		// TODO Auto-generated method stub

		
		//basicoken\\\
		//digest
		//api key
		//out2
		//jwt t
		
		@Test
		public void basicAuthAPITest() {
			
			RestAssured.baseURI="";
			RestAssured.given()
			.auth()
			.basic("admin","admin")
			.when()
			.get("/basic_auth")
			.then().log().all()
			.assertThat()
			.statusCode(200);
			
		}
		
		
		public void digestAPITest() {
			
			RestAssured.baseURI="https://postman-echo.com";
			RestAssured.given()
			.auth()
			.digest("postman","password")
			.when()
			.get("/digest_auth")
			.then().log().all()
			.assertThat()
			.statusCode(200);
			
		}
		
		
	}

}

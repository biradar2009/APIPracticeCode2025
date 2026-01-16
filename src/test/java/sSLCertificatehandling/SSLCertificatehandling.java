package sSLCertificatehandling;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;

public class SSLCertificatehandling {
	
	
	
	@Test
	public void sslTest() {
		
		RestAssured.given().log().all()
		.relaxedHTTPSValidation()
		.when().log().all()
		.get("https://untrusted-root.badssl.com")
		.then().log().all()
		.statusCode(200);
		
	}
	
	@Test
	public void sslwithconfigTest() {
		
		RestAssured.config=RestAssuredConfig.config()
				.sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation());
		
		RestAssured.given().log().all()
		
		.when().log().all()
		.get("https://untrusted-root.badssl.com")
		.then().log().all()
		.statusCode(200);
		
	}

}

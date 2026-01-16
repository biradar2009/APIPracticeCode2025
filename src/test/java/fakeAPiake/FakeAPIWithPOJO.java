package fakeAPiake;

import org.testng.annotations.Test;

import fakeAPiake.Fakeuser.Address;
import fakeAPiake.Fakeuser.Address.Geolocation;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import org.hamcrest.Matchers;
import 
public class FakeAPIWithPOJO {
	
	
	@Test
	
	public void createUserTest() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
		
	Geolocation geolocation=	new Geolocation("-37.3455","84.990");
	
	Fakeuser.Address address= new Fakeuser.Address()
	
	}
	
	
	

}

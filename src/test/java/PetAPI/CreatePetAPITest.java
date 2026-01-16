package PetAPI;

import io.restassured.RestAssured;

public class CreatePetAPI {
	
	@Test
	
public void createPetAPITest() {
		
		RestAssured.baseURI="https://petstore.swagger.io";
		
		
	}

}

package fakeAPi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

import fakeAPi.PetAPIwithPOJO.Category;
import fakeAPi.PetAPIwithPOJO.Tag;

public class Pet {
	

	@Test
	public void PetPOJOTest() {
		
		RestAssured.baseURI="https://petstore.swager.io";
		
		List<String> photoUrls=Arrays.asList("htps:dog.com");
	Category category=	new Category(78,"shashi");
	
Tag tag1= new Tag(45,"red");

Tag tag2= new Tag(65,"blue");

List<Tag> tags=Arrays.asList(tag1,tag2);

Pet pet= new Pet(1,"tomy","aailable",photoUrls,category,tags);
			
		
		
		given().log().all()
		.contentType(ContentType.JSON)
				.body(pet)
		.when()
		.post("/v2/pet")
		.then()
		.assertThat()
		.statusCode(200);
		
		
	}
	

}

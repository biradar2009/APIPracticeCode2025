package desrialisationArrayWithPOJO;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static  io.restassured.RestAssured.*;

public class ProductarraywithPoJO {
	
	@Test
	public void GetProductsTest() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
	Response response=	given().log().all()
		.when().log().all()
		.get("/products");
	response.prettyPrint();
	Assert.assertEquals(response.statusCode(),200);
	
	//--deserialization 
	
	ObjectMapper mapper= new ObjectMapper();
	try {
		Productlombok[] products=	mapper.readValue(response.getBody().asString(), Productlombok[].class);
		
		
		for(Productlombok  product: products) {
			System.out.println("id"+product.getId());
			System.out.println("id"+product.getCategory());
			
			System.out.println("id"+product.getRating().getRate());
		}
		
		
	} catch (JsonMappingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (JsonProcessingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
		
	}

}

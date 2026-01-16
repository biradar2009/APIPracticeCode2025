package GETAPIWithBDD;

import org.testng.Assert;
import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class GetAPIBDD {
	
	@Test
	public void getSingleUserTest() {
		
	RestAssured.baseURI="https://gorest.co.in";
	
Response response=given().log().all()
.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
	
	.when().log().all()
		.get("/public/v2/users/");
			System.out.println("stastus code "+response.statusCode());

			System.out.println("stastus code "+response.statusLine());
			response.prettyPrint();
	String contenttype=response.getHeader("Content-Type");
	System.out.println("Content-Type" + contenttype);
	
	JsonPath js=response.jsonPath();
	
	//int userid=js.getInt("id");
	//System.out.println("user id "+ userid);
	
//	Assert.assertEquals(userid,8155298);
	
String name1=	js.getString("name");
System.out.println("name "+ name1);
	

// fetch the json body and list all id's

List<Integer>idList=js.getList("id");
System.out.println("id is"+idList);
for(Integer e:idList) {
	System.out.println(e);
	Assert.assertNotNull(e);
}


List<String> Listname=js.getList("name");
System.out.println(Listname);


for(String e:Listname) {
	System.out.println(e);
	Assert.assertNotNull(e);
}

}
}
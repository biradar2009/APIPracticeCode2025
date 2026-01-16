package getAPIwithBDDpractice;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static  io.restassured.RestAssured.*;

import java.util.List;

public class GoRestAPITest {
	
	@Test
	public void goRestAPISingleTest() {
		
		
		RestAssured.baseURI="https://gorest.co.in";
		Response response=
			given().log().all()
		.headers("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
		.when().log().all()
		.get("/public/v2/users/8115263");
		
//.then().log().all()
//.assertThat()
//.statusCode(200);

	System.out.println("Status code:"+ response.statusCode());
	response.prettyPrint();
	Assert.assertEquals(response.statusCode(), 200);
	String contenttype=	response.getHeader("Content-Type");
	System.out.println(contenttype);
Assert.assertEquals(contenttype,"application/json; charset=utf-8" );
//		
	JsonPath js=	response.jsonPath();
int userid=	js.getInt("id");
System.out.println("userid is"+userid);
Assert.assertEquals(userid, 8115263);
		
String name=js.getString("name");
	
System.out.println("username is"+name);
Assert.assertEquals(name,"Dhruv Sethi" );


	
	}
	
	
	@Test
	public void restAPIAllUserTest() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
	Response response=	given().log().all()
	.header("Authorization","Bearer 876d4f7d9373ac22e4839ea4bfaa2d1b7c1161c8a0d7d7551ca9a7b5b484ba5b")
	.when()
	.get("/public/v2/users/");
	response.prettyPrint();
	String contenttype=	response.getHeader("Content-Type");
	System.out.println("contenttypeis"+contenttype);
	Assert.assertEquals(contenttype, "application/json; charset=utf-8");
	
	
	
	JsonPath js=	response.jsonPath();
	
List<Integer> idList=	js.getList("id");
System.out.println(idList);
			

for(int e:idList) {
	System.out.println(idList);
	Assert.assertNotNull(idList);
	
}


List<String>nameList=js.getList("name");
System.out.println(nameList);
for(String e1:nameList) {
	System.out.println(e1);
	Assert.assertNotNull(e1);
}

			
			
		
		
	}
	
	
	
	
	
	
	
	
	
}

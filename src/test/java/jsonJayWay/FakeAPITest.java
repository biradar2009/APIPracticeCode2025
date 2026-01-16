package jsonJayWay;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import  static io.restassured.RestAssured.*;

import java.util.List;
import java.util.Map;
public class FakeAPITest {
	
	
	@Test
	public void getProductAPITest() {
		
		
		RestAssured.baseURI="https://fakestoreapi.com";
		Response response=given().log().all()
		.when()
		.get("/products");
		response.prettyPrint();
		
		Assert.assertEquals(response.statusCode(), 200);
		
	String jsResponse=	response.getBody().asString();
	ReadContext ctx= JsonPath.parse(jsResponse);
List<Number> prices=	ctx.read("$[?(@.price > 50)].price");
	
	System.out.println("total price>50:"+prices.size());
	System.out.println(prices);
	
	System.out.println("------------------");
List<Integer> ids=	ctx.read("$[?(@.price > 50)].id");
	
	System.out.println("total ids:"+ids.size());
	System.out.println(ids);
	
List<Integer> title=	ctx.read("$[?(@.title=~/.*Backpack.*/i)].id");
	
	System.out.println("total titles:"+title.size());
	System.out.println(title);
	//--ends with
	List<Integer> ends=	ctx.read("$[?(@.title=~/.*Laptop$.*/i)].id");
	System.out.println("total titles:"+ends.size());
	System.out.println(ends);
	}

	
	
	
	
	@Test
	public void getProductAPIwithMultipleJsonQueryTest() {
		
		
		RestAssured.baseURI="https://fakestoreapi.com";
		Response response=given().log().all()
		.when()
		.get("/products");
		response.prettyPrint();
		
		Assert.assertEquals(response.statusCode(), 200);
		
	String jsResponse=	response.getBody().asString();
	ReadContext ctx= JsonPath.parse(jsResponse);
	//single attribute
	//fech all id's
List<Integer>allids=	ctx.read("$[*].id");
System.out.println("total ids:"+allids.size());
System.out.println(allids);
//twoatt	ributes
List<Map<String,Object>>idstitles=	ctx.read("$[*].['id','title']");
System.out.println("total andtitles:"+idstitles.size());
System.out.println(idstitles);

for(Map<String,Object> e:idstitles) {
int id=	(Integer)e.get("id");
String title=(String)e.get("title");

System.out.println("ID"+id);
System.out.println("Title"+title);
	System.out.println("-------------------------");
	
}
//threeattributes
	List<Map<String,Object>>threeattr=	ctx.read("$[*].['id','title','category']");
	System.out.println("total andtitles:"+threeattr.size());
	System.out.println(threeattr);

	for(Map<String,Object> e:threeattr) {
	int id=	(Integer)e.get("id");
	String title=(String)e.get("title");
	String Category=(String)e.get("category");

	System.out.println("ID"+id);
	System.out.println("Title"+title);
	System.out.println("category"+Category);
		System.out.println("-------------------------");
	
		
}
	
	
	//four attributes
	List<Map<String,Object>>fourattr=	ctx.read("$[*].['id','title','category','price']");
	System.out.println("Fourattr:"+fourattr.size());
	System.out.println(fourattr);

	for(Map<String,Object> e:fourattr) {
	int id=	(Integer)e.get("id");
	String title=(String)e.get("title");
	String Category=(String)e.get("category");
double	 Price=(Double) e.get("price");

	System.out.println("ID"+id);
//	System.out.println("Title"+title);
//	System.out.println("category"+Category);
//	System.out.println("price"+Price);
	
		System.out.println("-------------------------");
	
	
	}
}
}
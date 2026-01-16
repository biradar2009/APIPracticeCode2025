package postAPidifferentbody;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;

import java.io.File;

import org.testng.annotations.Test;

public class PostAPiwithdirrerentBpdyTest {
	//@Test
//	
//	public void bodyWithTextTest() {
//		RestAssured.baseURI="https://postman-echo.com";
//		String payload="Hi this shashikala";
//		given().log().all()
//		.contentType(ContentType.TEXT)
//		.body(payload)
//		.when().log().all()
//		.post("/post")
//		.then().log().all()
//		.assertThat()
//		.statusCode(200);
//		
//	}
//	
//	//
//	
//	
//	
//@Test
//	
//	public void bodyWithjavascriptTest() {
//		RestAssured.baseURI="https://postman-echo.com";
//		String payload="<script>\r\n"
//				+ "	function myFunction() {\r\n"
//				+ "	  document.getElementById(\"demo\").innerHTML = \"Paragraph changed.\";\r\n"
//				+ "	}\r\n"
//				+ "	</script>";
//		given().log().all()
//		.contentType("application/javascript;charset=utf-8")
//		.body(payload)
//		.when().log().all()
//		.post("/post")
//		.then().log().all()
//		.assertThat()
//		.statusCode(200);
//	
//	
//}
//
//
//@Test
//
//public void bodyWithHtmlTest() {
//	RestAssured.baseURI="https://postman-echo.com";
//	String payload="<html>\r\n"
//			+ "<body>\r\n"
//			+ "\r\n"
//			+ "<h2>Demo JavaScript in Body</h2>\r\n"
//			+ "\r\n"
//			+ "<p id=\"demo\">A Paragraph.</p>\r\n"
//			+ "\r\n"
//			+ "<button type=\"button\" onclick=\"myFunction()\">Try it</button>\r\n"
//			+ "\r\n"
//			+ "\r\n"
//			+ "\r\n"
//			+ "</body>\r\n"
//			+ "</html> ";
//	given().log().all()
//	.contentType(ContentType.HTML)
//	.body(payload)
//	.when().log().all()
//	.post("/post")
//	.then().log().all()
//	.assertThat()
//	.statusCode(200);
//
//
//}
//
//@Test
//
//public void bodyWithfORMDATAmULTIPART() {
//	RestAssured.baseURI="https://postman-echo.com";
//	String payload="Hi this shashikala";
//	given().log().all()
//	.contentType(ContentType.MULTIPART)
//	.multiPart("NAME", "tOM")
//	.multiPart("RESUME",new File("/Users/bhimanyuD/esktop/TataElxsi_Shashikala Biradar.doc"))
//	.body(payload)
//	.when().log().all()
//	.post("/post")
//	.then().log().all()
//	.assertThat()
//	.statusCode(200);
//	
//}

@Test

public void bodyWithTextFileTest() {
	RestAssured.baseURI="https://postman-echo.com";
	//String payload="Hi this shashikala";
	given().log().all()
	.contentType("text/plain")
	
	.body(new File("/Users/Abhimanyu/Desktop/GitProject/initialAdminPassword Jenkins.text"))
	.when().log().all()
	.post("/post")
	.then().log().all()
	.assertThat()
	.statusCode(200);
	
}



}

package POstAPIdiffetentBodyTypes;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.File;

public class POstAPIwithDifferrentbodytypes {
	
	@Test
	public void bodyWithdifferenttype() {
		RestAssured.baseURI="https://postman-echo.com";
		String payload="hello world";
		given().log().all()
		.contentType(ContentType.TEXT)
		.body(payload)
		.when()
		.post("/post")
		.then().log().all()
		.assertThat()
		.statusCode(200);
		
	}

	
	
	public class PbodywithJavascriptTest {
		
		@Test
		public void bodyWithjavascripttypeTest() {
			RestAssured.baseURI="https://postman-echo.com";
			String payload="<script>\r\n"
					+ "function myFunction() {\r\n"
					+ "  document.getElementById(\"demo\").innerHTML = \"Paragraph changed.\";\r\n"
					+ "}\r\n"
					+ "</script>";
			given().log().all()
			.contentType("application/javascript;charset=utf-8")
			.body(payload)
			.when()
			.post("/post")
			.then().log().all()
			.assertThat()
			.statusCode(200);
			
		}
		
		
		
		
			
			@Test
			public void bodyWithHtmltypeTest() {
				RestAssured.baseURI="https://postman-echo.com";
				String payload="<html>\r\n"
						+ "<body>\r\n"
						+ "\r\n"
						+ "<h2>Demo JavaScript in Body</h2>\r\n"
						+ "\r\n"
						+ "<p id=\"demo\">A Paragraph.</p>\r\n"
						+ "\r\n"
						+ "<button type=\"button\" onclick=\"myFunction()\">Try it</button>\r\n"
						+ "\r\n"
						+ "<script>\r\n"
						+ "function myFunction() {\r\n"
						+ "  document.getElementById(\"demo\").innerHTML = \"Paragraph changed.\";\r\n"
						+ "}\r\n"
						+ "</script>\r\n"
						+ "\r\n"
						+ "</body>\r\n"
						+ "</html> ";
				given().log().all()
				.contentType(ContentType.HTML)
				.body(payload)
				.when()
				.post("/post")
				.then().log().all()
				.assertThat()
				.statusCode(200);
				
			}
			
			
			
			@Test
			public void bodyWitXMLtypeTest() {
				RestAssured.baseURI="https://postman-echo.com";
				String payload="<dependency>\r\n"
						+ "			<groupId>io.rest-assured</groupId>\r\n"
						+ "			<artifactId>rest-assured</artifactId>\r\n"
						+ "			<version>5.5.6</version>\r\n"
						+ "		</dependency>\r\n"
						+ " ";
				given().log().all()
				.contentType("application/xml;charset=utf-8")
				.body(payload)
				.when()
				.post("/post")
				.then().log().all()
				.assertThat()
				.statusCode(200);
				
			}
			
			

			@Test
			public void bodyWithJsontypeTest() {
				RestAssured.baseURI="https://postman-echo.com";
				String payload="{\r\n"
						+ "    \"firstName\": \"shash2222i\",\r\n"
						+ "    \"lastName\": \"1Biradar33332\",\r\n"
						+ "    \"email\": \"shashibiradarddd25@gmail.com\"\r\n"
						+ "   \r\n"
						+ "}";
				given().log().all()
				.contentType("application/json;charset=utf-8")
				.body(payload)
				.when()
				.post("/post")
				.then().log().all()
				.assertThat()
				.statusCode(200);
				
			}
			
			
			@Test
			public void bodyWithformmultipartTest() {
				RestAssured.baseURI="https://postman-echo.com";
				
				given().log().all()
				.contentType(ContentType.MULTIPART)
				.multiPart("name","sashi")
				.multiPart("resume",new File("/Users/Abhimanyu/Documents/shashikala/API practice.txt"))
				.when()
				.post("/post")
				.then().log().all()
				.assertThat()
				.statusCode(200);
				
			}
			
			
			

			@Test
			public void bodyWithPDfTest() {
				RestAssured.baseURI="https://postman-echo.com";
				
				given().log().all()
				.contentType("text/plain")
			
				.body(new File("/Users/Abhimanyu/Documents/shashikala/API practice.txt"))
				.when()
				.post("/post")
				.then().log().all()
				.assertThat()
				.statusCode(200);
				
			}
	}
}
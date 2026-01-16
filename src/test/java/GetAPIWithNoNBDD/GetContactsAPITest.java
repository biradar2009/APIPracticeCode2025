package GetAPIWithNoNBDD;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetContactsAPITest {
	
	@Test
	public void getContactsTest() {
		RestAssured.baseURI="https://thinking-tester-contact-list.herokuapp.com";
		
	RequestSpecification request=	RestAssured.given();
	request.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OGRjM2I2NTM1OTE2NDAwMTViYTliZDciLCJpYXQiOjE3NTkyNjM1ODl9.LQt37RzR2RktGUn_OZm3rHsmqbxALEynMfhaPDktnwc");
Response response=request.get("/contacts");
int statuscode=response.statusCode();
String statusline= response.statusLine();
System.out.println(statuscode);
System.out.println(statusline);
response.prettyPrint();

List<Header> headerList=response.headers().asList();
System.out.println(headerList.size());


for(Header e: headerList) {
String headername=	e.getName();
System.out.println("Headernameis" +headername);
	String headervalue=e.getValue();
	
	System.out.println("headervalueis" +headervalue);
}

	}

}

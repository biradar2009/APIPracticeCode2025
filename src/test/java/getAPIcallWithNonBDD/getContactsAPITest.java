package getAPIcallWithNonBDD;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class getContactsAPITest{
	@Test
	public void  getContactsAPITest () {
		
		
		RestAssured.baseURI="https://thinking-tester-contact-list.herokuapp.com";
	RequestSpecification request=	RestAssured.given();
	request.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTViZjhkYWE1MDZhZDAwMTU4NzJiYWIiLCJpYXQiOjE3Njc2MzUxNjJ9.I7us2hdHGH0vjNqhDCpZuW6w2GHbUXqAFhr7inPQrMM");
	Response response=request.get("/contacts");
int statusCode=	response.statusCode();
String  statusLine=response.statusLine();

System.out.println(statusCode);
response.prettyPrint();

List<Header> headersList=response.headers().asList();
System.out.println(headersList.size());

for(Header e:headersList) {
String headerNmae=	e.getName();

String headervalue= e.getValue();
e.

System.out.println(headerNmae + headervalue);
}
		
	}

}

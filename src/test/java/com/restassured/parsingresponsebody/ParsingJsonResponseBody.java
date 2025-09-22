package com.restassured.parsingresponsebody;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


import org.testng.annotations.Test;

public class ParsingJsonResponseBody {
	
	
	@Test
	void  testJsonResponse() {
		
		given()
		
		.contentType("ContentType.JSON")

		.when()
		.get("http://localhost:3000/bookstore")
		
		.then()
		.statusCode(200)
		.header("Content-Type", "application/json; charset=utf-8")
		.body("[3].title",equalTo("The Names"))
		.log().all();
		
	}
	
	


}

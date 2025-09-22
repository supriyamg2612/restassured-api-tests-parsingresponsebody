package com.restassured.parsingresponsebody;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class ParsingJsonResponseBody {
	
	
	@Test(priority = 1)
	void  testJsonResponseApproachOne() {
		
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
	
	
	@Test(priority = 2)
	void  testJsonResponseApproachTwo() {
		
		
		
		Response res = given()
				.contentType("ContentType.JSON")
				
		
			
		.when()
				.get("http://localhost:3000/bookstore");
		Assert.assertEquals(res.getStatusCode(), 200) ;//validation one : status code
		
		Assert.assertEquals(res.header("Content-Type"),"application/json; charset=utf-8");  //validation one :header
		String bookname 	= res.jsonPath().get("[3].title");
		Assert.assertEquals(bookname, "The Names");
	
		
	
			
		
		
		
	}
	


}

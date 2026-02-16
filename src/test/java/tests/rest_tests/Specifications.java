package tests.rest_tests;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Specifications {
	public static RequestSpecification requestSpecification(String url, String apiKey){
		RequestSpecBuilder builder = new RequestSpecBuilder()
				.setBaseUri(url)
				.setContentType(ContentType.JSON)
				.addHeader("x-api-key", apiKey);
		
		return builder.build();
	}

	public static ResponseSpecification responseSpecificationOk(){
		return new ResponseSpecBuilder()
				.expectStatusCode(200)
				.build();
	}

	public static ResponseSpecification responseSpecificationBadRequest(){
		return new ResponseSpecBuilder()
				.expectStatusCode(400)
				.build();
	}

	public static void initSpecifications(RequestSpecification requestSpecification, ResponseSpecification responseSpecification){
		RestAssured.requestSpecification = requestSpecification;
		RestAssured.responseSpecification = responseSpecification;
	}
}

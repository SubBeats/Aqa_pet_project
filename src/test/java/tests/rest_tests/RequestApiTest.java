package tests.rest_tests;

import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class RequestApiTest {
	static Dotenv dotenv = Dotenv.configure().load();
	private static final String BASE_URL = "https://reqres.in/api";
	private static final String API_KEY = dotenv.get("REQUEST_API_KEY");

	@AfterEach
	void resetRestAssured() {
		RestAssured.reset();
	}

	@Test
	void getUsers_page2_returns200() {
		Specifications.initSpecifications(Specifications.requestSpecification(BASE_URL, API_KEY), Specifications.responseSpecificationOk());
		given()
				.when()
				.get("/users?page=2")
				.then()
				.body("page", equalTo(2))
				.body("data", notNullValue());
	}

	@Test
	void checkUserAvatar() {
		Specifications.initSpecifications(Specifications.requestSpecification(BASE_URL, API_KEY), Specifications.responseSpecificationOk());
		List<Users> users = given()
				.when()
				.get("/users?page=2")
				.then()
				.extract()
				.body()
				.jsonPath()
				.getList("data", Users.class);
		users.forEach(user -> assertFalse(user.getAvatar().isEmpty()));
	}

	@Test
	void testSuccessLogin(){
		Specifications.initSpecifications(Specifications.requestSpecification(BASE_URL, API_KEY), Specifications.responseSpecificationOk());
		String body = "{\"email\": \"eve.holt@reqres.in\", \"password\": \"cityslicka\"}";
		String token = given()
				.body(body)
				.when()
				.post("/login")
				.then()
				.log().all()
				.extract()
				.body()
				.jsonPath()
				.getObject("token", String.class);
		assertNotNull(token);
	}

	@Test
	void testUnSuccessLogin(){
		Specifications.initSpecifications(Specifications.requestSpecification(BASE_URL, API_KEY), Specifications.responseSpecificationBadRequest());
		String token = given()
				.when()
				.post("/login")
				.then()
				.log().all()
				.extract()
				.body()
				.jsonPath()
				.getObject("token", String.class);

		assertNull(token);
	}
}

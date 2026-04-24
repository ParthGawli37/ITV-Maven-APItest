package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import utils.ConfigReader;


public class FSProdTest extends ConfigReader{
	
	@Test
	public static void getAllProducts() {
		
		Response response = given()
		.when()
			.get("products")
		.then()
			.statusCode(200)
			.extract().response();
			
		int prodId = response.jsonPath().getInt("id[0]");
		
		given()
		.when()
		.get("/products/" + prodId)
		.then()
			.statusCode(200);
	}

}

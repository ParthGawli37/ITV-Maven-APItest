package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class FSCartTest {
	
	@Test
	public void getCartBYId() {
		given()
		.when()
		    .get("https://fakestoreapi.com/carts/3")
		.then()
			.statusCode(200);
		}
	
	@Test
	public void getAllCarts() {
		given()
		.when()
		    .get("https://fakestoreapi.com/carts")
		.then()
			.statusCode(200);
		}
	@Test
	public void DeleteAllCart() {
		given()
		.when()
		    .delete("https://fakestoreapi.com/carts/1")
		.then()
			.statusCode(200);
		}
	
	@Test
	public void AddNewCart() {
	    given()
	        .header("Content-Type", "application/json")
	        .body("{\n" +
	                "  \"id\": 11,\n" +
	                "  \"userId\": 38,\n" +
	                "  \"products\": [\n" +
	                "    {\n" +
	                "      \"id\": 1,\n" +
	                "      \"title\": \"Sunglasses\",\n" +
	                "      \"price\": 9000.99,\n" +
	                "      \"description\": \"Men's Sunglasses\",\n" +
	                "      \"category\": \"EyeWear\",\n" +
	                "      \"image\": \"http://example.com\"\n" +
	                "    }\n" +
	                "  ]\n" +
	                "}")
	    .when()
	        .post("https://fakestoreapi.com/carts")
	    .then()
	        .statusCode(201);
	}
	
	@Test
	public void UpdateCart() {
	    given()
	        .header("Content-Type", "application/json")
	        .body("{\n" +
	                "  \"id\": 11,\n" +
	                "  \"userId\": 38,\n" +
	                "  \"products\": [\n" +
	                "    {\n" +
	                "      \"id\": 1,\n" +
	                "      \"title\": \"Sunglasses\",\n" +
	                "      \"price\": 9000.99,\n" +
	                "      \"description\": \"Men's Sunglasses\",\n" +
	                "      \"category\": \"EyeWear\",\n" +
	                "      \"image\": \"http://example.com\"\n" +
	                "    }\n" +
	                "  ]\n" +
	                "}")
	    .when()
	        .put("https://fakestoreapi.com/carts/11") // pass ID here
	    .then()
	        .statusCode(200);
	}
}

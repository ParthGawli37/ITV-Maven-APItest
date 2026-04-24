package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.response.Response;

public class APIChainProdTest {

    @Test
    public void productChainTest() {

        baseURI = "https://fakestoreapi.com/";

        // STEP 1: Get all products
        Response getAllResponse =
        given()
        .when()
            .get("products")
        .then()
            .statusCode(200)
            .extract().response();

        // Extract product ID (4th product)
        int prodId = getAllResponse.jsonPath().getInt("[3].id");
        System.out.println("Selected Product ID: " + prodId);

        // STEP 2: Get product by ID
        given()
        .when()
            .get("products/" + prodId)
        .then()
            .statusCode(200)
            .body("id", equalTo(prodId));

        // STEP 3: Update product
        String updatedBody = "{ \"title\": \"Updated Product QA\" }";

        given()
            .header("Content-Type", "application/json")
            .body(updatedBody)
        .when()
            .put("products/" + prodId)
        .then()
            .statusCode(200)
            .body("title", equalTo("Updated Product QA"));

        // STEP 4: Delete product
        given()
        .when()
            .delete("products/" + prodId)
        .then()
            .statusCode(anyOf(is(200), is(204)));

        System.out.println("Product deleted successfully");
    }
}
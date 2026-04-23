package tests;

import Base.Basetest;
import clients.Authclient;
import clients.Cartclient;
import clients.Cartclient;
import Models.Loginrequest;
import Models.Addcartrequest;
import Models.Addcartrequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Collections;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class Carttest extends Basetest {

    @Test
    public void testAddToCartFlow() {

        // STEP 1: LOGIN
        Loginrequest loginRequest = new Loginrequest("emilys", "emilyspass");

        Response loginResponse = Authclient.login(loginRequest);

        loginResponse.then().statusCode(200);

        String token = loginResponse.jsonPath().getString("accessToken");
        int userId = loginResponse.jsonPath().getInt("id");

        Assert.assertNotNull(token, "Token is null");

        // STEP 2: GET CART
        Response cartResponse = Cartclient.getUserCart(userId, token);
        cartResponse.then().statusCode(200);

        // STEP 3: ADD PRODUCT
        Addcartrequest.Product product = new Addcartrequest.Product(1, 2);

        Addcartrequest addRequest =
                new Addcartrequest(userId, Collections.singletonList(product));

        Response addResponse = Cartclient.addToCart(addRequest, token);

        // STEP 4: ASSERTIONS

        // Status Code
        int statusCode = addResponse.getStatusCode();
        Assert.assertTrue(statusCode == 200 || statusCode == 201);

        // Extract values
        int productId = addResponse.jsonPath().getInt("products[0].id");
        double price = addResponse.jsonPath().getDouble("products[0].price");
        int quantity = addResponse.jsonPath().getInt("products[0].quantity");
        double total = addResponse.jsonPath().getDouble("products[0].total");

        // Business validation
        Assert.assertEquals(total, price * quantity, 0.01);

        // Product validation
        Assert.assertEquals(productId, 1);

        // Schema validation
        addResponse.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schema/addCartSchema.json"));
    }
}
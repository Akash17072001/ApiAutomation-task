package clients;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class Cartclient {

    public static Response getUserCart(int userId, String token) {
        return given()
                .header("Authorization", "Bearer " + token)
                .get("/carts/user/" + userId);
    }

    public static Response addToCart(Object body, String token) {
        return given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(body)
                .post("/carts/add");
    }
}
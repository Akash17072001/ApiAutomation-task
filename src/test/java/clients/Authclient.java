package clients;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class Authclient {

    public static Response login(Object body) {
        return given()
                .contentType("application/json")
                .body(body)
                .post("/auth/login");
    }
}
package auth;

import config.AppConfig;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static specs.RequestSpecs.baseReqSpec;
import static specs.ResponseSpecs.baseRespSpec;

public class Auth {

    protected static String getAuthToken() {

        Map<String, Object> credentials = new HashMap<>();
        credentials.put("username", AppConfig.getUser());
        credentials.put("password", AppConfig.getPassword());

        try {
            System.out.println("\n AUTH TOKEN REQUEST\n");
            String token = given()
                    .spec(baseReqSpec())
                    .body(credentials)
                    .when()
                    .post("/auth")
                    .then()
                    .spec(baseRespSpec())
                    .extract().path("token");

            System.out.println("Authentication successful");
            return token;
        } catch (Exception e) {
            System.out.println("Failed to get authentication token");
            throw new RuntimeException("Authentication failed", e);
        }
    }
}

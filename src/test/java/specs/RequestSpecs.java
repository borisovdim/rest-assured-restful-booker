package specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import utils.BaseTest;

import static config.AppConfig.getBaseUrl;

public class RequestSpecs extends BaseTest {

    public static String BASE_URL = getBaseUrl();

    public static RequestSpecification baseReqSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setContentType(ContentType.JSON)
                .build();
    }

    public static RequestSpecification authReqSpec() {
        return new RequestSpecBuilder()
                .addRequestSpecification(baseReqSpec())
                .addCookie("token", authToken)
                .build();
    }

    public static RequestSpecification nonAuthReqSpec() {
        return new RequestSpecBuilder()
                .addRequestSpecification(baseReqSpec())
                .setAccept("application/json")
                .build();
    }
}

package clients;

import dto.BookingDto;
import io.restassured.response.ValidatableResponse;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static specs.RequestSpecs.authReqSpec;
import static specs.RequestSpecs.nonAuthReqSpec;
import static specs.ResponseSpecs.*;

public class RestfulBookerClient {

    public ValidatableResponse getBookingIds() {
        System.out.println("\nGET REQUEST\n");
        return given()
                .spec(nonAuthReqSpec())
                .log().uri()
                .when()
                .get("/booking")
                .then()
                .spec(getBookingIdsRespSpec());
    }

    public ValidatableResponse getBooking(int bookingId) {
        System.out.println("\nGET REQUEST\n");
        return given()
                .spec(nonAuthReqSpec())
                .log().uri()
                .when()
                .get("/booking/" + bookingId)
                .then()
                .spec(getBookingRespSpec())
                .log().body();
    }

    public ValidatableResponse createBooking(BookingDto booking) {
        System.out.println("\nPOST REQUEST\n");
        return given()
                .spec(nonAuthReqSpec())
                .body(booking)
                .when()
                .post("/booking")
                .then()
                .spec(createBookingRespSpec())
                .log().body();
    }

    public ValidatableResponse updateBooking(int bookingId, BookingDto updatedBooking) {
        System.out.println("\nPUT REQUEST\n");
        return given()
                .spec(authReqSpec())
                .accept("application/json")
                .body(updatedBooking)
                .log().uri()
                .log().body()
                .when()
                .put("/booking/" + bookingId)
                .then()
                .spec(updateBookingRespSpec())
                .log().body();
    }

    public ValidatableResponse partialUpdateBooking(int bookingId, Map<String, String> updatedBooking) {
        System.out.println("\nPATCH REQUEST\n");
        return given()
                .spec(authReqSpec())
                .accept("application/json")
                .body(updatedBooking)
                .log().uri()
                .log().body()
                .when()
                .patch("/booking/" + bookingId)
                .then()
                .spec(partialUpdateBookingRespSpec())
                .log().body();
    }

    public ValidatableResponse deleteBooking(int bookingId) {
        System.out.println("\n DELETE REQUEST\n");
        return given()
                .spec(authReqSpec())
                .log().uri()
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .spec(deleteBookingRespSpec());
    }

    public ValidatableResponse getBookingAfterDelete(int bookingId) {
        System.out.println("\nGET (NEGATIVE) REQUEST\n");
        return given()
                .spec(nonAuthReqSpec())
                .log().uri()
                .when()
                .get("/booking/" + bookingId)
                .then()
                .spec(getNonExistentBookingRespSpec())
                .log().body();
    }

    public ValidatableResponse getWrongBooking(int bookingId) {
        System.out.println("\nGET (NEGATIVE) REQUEST\n");
        return given()
                .spec(nonAuthReqSpec())
                .log().uri()
                .when()
                .get("/booking/" + bookingId)
                .then()
                .spec(getNonExistentBookingRespSpec())
                .log().body();
    }
}

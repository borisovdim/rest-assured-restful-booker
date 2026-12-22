package specs;

import dto.BookingDto;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.specification.ResponseSpecification;
import utils.TestDataGenerator;

import java.util.Map;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class ResponseSpecs {

    public static ResponseSpecification baseRespSpec() {
        return new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .expectStatusCode(200)
                .build();
    }

    public static ResponseSpecification getBookingIdsRespSpec() {
        return new ResponseSpecBuilder()
                .addResponseSpecification(baseRespSpec())
                .expectBody("$", notNullValue())
                .expectBody(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/getBookingIds.json"))
                .build();
    }

    public static ResponseSpecification getBookingRespSpec() {

        BookingDto booking = TestDataGenerator.getBookingData();

        return new ResponseSpecBuilder()
                .addResponseSpecification(baseRespSpec())
                .expectBody("lastname", equalTo(booking.getLastname()))
                .expectBody("depositpaid", equalTo(booking.getDepositpaid()))
                .expectBody(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/getBooking.json"))
                .build();
    }

    public static ResponseSpecification createBookingRespSpec() {
        return new ResponseSpecBuilder()
                .addResponseSpecification(baseRespSpec())
                .expectBody("bookingid", notNullValue())
                .expectBody(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/createBooking.json"))
                .build();
    }

    public static ResponseSpecification updateBookingRespSpec() {
        BookingDto updateBookingData = TestDataGenerator.getUpdatedBookingData();
        return new ResponseSpecBuilder()
                .addResponseSpecification(baseRespSpec())
                .expectBody("bookingdates.checkout", equalTo(updateBookingData.getBookingdates().get("checkout")))
                .expectBody("totalprice", equalTo(updateBookingData.getTotalprice()))
                .expectBody(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/getBooking.json"))
                .build();
    }

    public static ResponseSpecification partialUpdateBookingRespSpec() {
        Map<String, String> partialUpdatedBooking = TestDataGenerator.getPartialUpdatedBookingData();
        return new ResponseSpecBuilder()
                .addResponseSpecification(baseRespSpec())
                .expectBody("lastname", equalTo(partialUpdatedBooking.get("lastname")))
                .expectBody(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/getBooking.json"))
                .build();
    }

    public static ResponseSpecification deleteBookingRespSpec() {
        return new ResponseSpecBuilder()
                .expectStatusCode(201)
                .build();
    }

    public static ResponseSpecification getNonExistentBookingRespSpec() {
        return new ResponseSpecBuilder()
                .expectStatusCode(404)
                .build();
    }
}

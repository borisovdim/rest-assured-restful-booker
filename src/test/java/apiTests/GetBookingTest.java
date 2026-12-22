package apiTests;

import clients.RestfulBookerClient;
import dto.BookingDto;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestDataGenerator;

public class GetBookingTest {

    private RestfulBookerClient rfClient;
    private int bookingId;

    @BeforeClass
    public void setUpTestData() {
        rfClient = new RestfulBookerClient();
        BookingDto bookingData = TestDataGenerator.getBookingData();
        bookingId = rfClient.createBooking(bookingData).extract().path("bookingid");
    }

    @AfterClass
    public void removeTestData() {
        rfClient.deleteBooking(bookingId);
    }

    @Test(description = "Positive test: Get existing booking", priority = 1)
    void smokeTestGetBooking() {
        rfClient.getBooking(bookingId);
    }

    @Test(description = "Negative test: Get booking with very big bookingId", priority = 2, dependsOnMethods = "smokeTestGetBooking")
    void smokeTestGetBookingWithBigId() {
        rfClient.getWrongBooking(999999999);
    }

    @Test(description = "Negative test: Get booking with zero bookingId", priority = 3, dependsOnMethods = "smokeTestGetBookingWithBigId")
    void smokeTestGetBookingWithZeroId() {
        rfClient.getWrongBooking(0);
    }
}

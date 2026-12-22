package apiTests;

import clients.RestfulBookerClient;
import dto.BookingDto;
import listeners.RunTestAgain;
import org.testng.annotations.Test;
import utils.TestDataGenerator;

import java.util.Map;

public class BookingSmokeTests {
    private final RestfulBookerClient rfClient = new RestfulBookerClient();

    @Test(description = "E2E test: Create Booking -> Get -> Update -> Partial Update -> Delete -> Verify", retryAnalyzer = RunTestAgain.class)
    void smokeBookingTest() {
// CREATE
        BookingDto bookingData = TestDataGenerator.getBookingData();
        int bookingId = rfClient.createBooking(bookingData).extract().path("bookingid");
// GET
        rfClient.getBooking(bookingId);
// UPDATE
        BookingDto updateBookingData = TestDataGenerator.getUpdatedBookingData();
        rfClient.updateBooking(bookingId, updateBookingData);
// PATCH
        Map<String, String> partialUpdatedBooking = TestDataGenerator.getPartialUpdatedBookingData();
        rfClient.partialUpdateBooking(bookingId, partialUpdatedBooking);
// DELETE
        rfClient.deleteBooking(bookingId);
// GET after delete
        rfClient.getBookingAfterDelete(bookingId);
    }
}

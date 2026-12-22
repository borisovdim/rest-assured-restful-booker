package utils;

import dto.BookingDto;

import java.util.HashMap;
import java.util.Map;

public class TestDataGenerator {

    public static BookingDto getBookingData() {
        BookingDto booking = new BookingDto();

        booking.setFirstname("James");
        booking.setLastname("Brown");
        booking.setTotalprice(120);
        booking.setDepositpaid(true);

        Map<String, String> bookingdates = new HashMap<>();
        bookingdates.put("checkin", "2027-01-02");
        bookingdates.put("checkout", "2027-01-05");

        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("Breakfast");

        return booking;
    }


    public static BookingDto getUpdatedBookingData() {
        BookingDto booking = getBookingData();

        booking.getBookingdates().put("checkout", "2027-01-06");
        booking.setTotalprice(150);

        return booking;
    }

    public static Map<String, String> getPartialUpdatedBookingData() {
        Map<String, String> partialBooking = new HashMap<>();
        partialBooking.put("lastname", "White");

        return partialBooking;
    }
}

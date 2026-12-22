package dto;

import lombok.Data;

import java.util.Map;

@Data
public class BookingDto {
    private String firstname;
    private String lastname;
    private Integer totalprice;
    private Boolean depositpaid;
    private Map<String, String> bookingdates;
    private String additionalneeds;
}
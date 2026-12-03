package com.framework.lab.api;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.util.Map;

public class BookingApiTest {

    private BookingApiClient client;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        client = new BookingApiClient();
    }

    private Map<String, Object> newBooking() {
        LocalDate checkin = LocalDate.now().plusDays(7);
        return Map.of(
                "firstname", "Test" + System.currentTimeMillis() % 100000,
                "lastname", "Automation",
                "totalprice", 250,
                "depositpaid", true,
                "bookingdates", Map.of("checkin", checkin.toString(), "checkout", checkin.plusDays(3).toString()),
                "additionalneeds", "Breakfast");
    }

    @Test(groups = {"smoke", "api"}, description = "Create a booking and read it back")
    public void createAndGetBooking() {
        Map<String, Object> booking = newBooking();

        Response created = client.createBooking(booking);
        Assert.assertEquals(created.statusCode(), 200);
        int id = created.path("bookingid");

        Response fetched = client.getBooking(id);
        Assert.assertEquals(fetched.statusCode(), 200);
        String firstname = fetched.path("firstname");
        int totalPrice = fetched.path("totalprice");
        Assert.assertEquals(firstname, booking.get("firstname"));
        Assert.assertEquals(totalPrice, 250);
    }

    @Test(groups = {"api"}, description = "Delete a booking with a valid token")
    public void deleteBooking() {
        int id = createBookingId();
        String token = client.createToken();

        Assert.assertEquals(client.deleteBooking(id, token).statusCode(), 201);
        Assert.assertEquals(client.getBooking(id).statusCode(), 404);
    }

    @Test(groups = {"api"}, description = "Deleting without a token is forbidden")
    public void deleteWithoutTokenIsForbidden() {
        int id = createBookingId();

        Assert.assertEquals(client.deleteBooking(id, null).statusCode(), 403);
    }
    private int createBookingId() {
        Response response = client.createBooking(newBooking());
        Assert.assertEquals(response.statusCode(), 200, "Booking creation failed: " + response.asString());
        return response.path("bookingid");
    }

}

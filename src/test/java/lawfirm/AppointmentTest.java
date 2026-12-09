package lawfirm;

import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class AppointmentTest {

    private Client client;

    @Before
    public void setUp() {
        DataStore.reset();
        client = DataStore.findClientByID(1);
    }

    /**
     * Test of bookAppointment method, of class Appointment.
     */

    //Book appointment successfully when a lawyer is available
    @Test
    public void testBookAppointmentSuccessfully() {
        System.out.println("Book appointment successfully");

        LocalDate date = LocalDate.now().plusDays(5);
        LocalTime time = LocalTime.of(9, 0);

        Appointment result = Appointment.bookAppointment(client, "Family", date, time, "Consultation");

        assertNotNull(result);
        assertEquals(Appointment.STATUS_PENDING, result.getStatus());
        assertEquals(date, result.getAppointmentDate());
        assertEquals(time, result.getAppointmentTime());
        assertSame(client, result.getClient());
    }

    //Test no lawyer available at the requested time
    @Test(expected = IllegalArgumentException.class)
    public void testNoLawyerAvailable() {
        System.out.println("test no lawyer available");

        // In the sample data, all lawyers already have an appointment
        // on today + 3 days at 10:00
        LocalDate date = LocalDate.now().plusDays(3);
        LocalTime time = LocalTime.of(10, 0);

        Appointment.bookAppointment(client, "Family", date, time, "Consultation");
    }

    //Test booking a date in the past
    @Test(expected = IllegalArgumentException.class)
    public void testPastDate() {
        System.out.println("test past date");

        LocalDate pastDate = LocalDate.now().minusDays(1);
        LocalTime time = LocalTime.of(9, 0);

        Appointment.bookAppointment(client, "Family", pastDate, time, "Consultation");
    }

    //Test booking the same time slot twice once every lawyer is taken
    @Test(expected = IllegalArgumentException.class)
    public void testDoubleBooking() {
        System.out.println("test double booking");

        LocalDate date = LocalDate.now().plusDays(6);
        LocalTime time = LocalTime.of(14, 0);

        // Fill up every lawyer's slot at this exact date and time
        for (int i = 0; i < DataStore.lawyerCount; i++) {
            Appointment.bookAppointment(client, "Commercial", date, time, "Session " + i);
        }

        // Every lawyer is now booked at this slot, so this must fail
        Appointment.bookAppointment(client, "Commercial", date, time, "One more");
    }
}

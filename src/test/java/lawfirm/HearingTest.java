
package lawfirm;

/**
 *
 * @author Joori
 */
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class HearingTest {

    @Before
    public void setUp() {
        DataStore.reset();
    }

    @Test
    public void testAssignHearingSuccess() {
        LocalDate futureDate = LocalDate.now().plusDays(5);
        LocalTime time = LocalTime.of(9, 30);

        Hearing h = Hearing.assignHearing(1, futureDate, time, "Jeddah General Court - Room 3");

        assertNotNull(h);
        assertEquals(1, h.getHearingID());
        assertEquals(1, h.getCase().getCaseID());
        assertEquals(futureDate, h.getHearingDate());
        assertEquals(time, h.getHearingTime());
        assertEquals("Jeddah General Court - Room 3", h.getCourtDetails());
        assertEquals(1, DataStore.countHearingsForCase(1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAssignHearingMissingFields() {
        Hearing.assignHearing(1, LocalDate.now().plusDays(3), LocalTime.of(10, 0), "   ");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAssignHearingNullDate() {
        Hearing.assignHearing(1, null, LocalTime.of(10, 0), "Court Room 1");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAssignHearingPastDate() {
        Hearing.assignHearing(1, LocalDate.now().minusDays(1), LocalTime.of(10, 0), "Court Room 1");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAssignHearingCaseNotFound() {
        Hearing.assignHearing(999, LocalDate.now().plusDays(4), LocalTime.of(11, 0), "Court Room 2");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAssignHearingClosedCase() {
        // Case 5 in DataStore sample data has STATUS_CLOSED
        Hearing.assignHearing(5, LocalDate.now().plusDays(4), LocalTime.of(11, 0), "Court Room 2");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAssignHearingDuplicateSchedule() {
        LocalDate date = LocalDate.now().plusDays(6);
        LocalTime time = LocalTime.of(10, 0);

        Hearing.assignHearing(2, date, time, "Commercial Court - Hall A");
        Hearing.assignHearing(2, date, time, "Commercial Court - Hall B");
    }

    @Test
    public void testNotifyClient() {
        LocalDate date = LocalDate.now().plusDays(7);
        LocalTime time = LocalTime.of(10, 15);
        Hearing h = Hearing.assignHearing(1, date, time, "Family Court");

        String message = h.notifyClient();
        assertTrue(message.contains("Sara Alharbi"));
        assertTrue(message.contains("case #1"));
        assertTrue(message.contains("Family Court"));
    }
}
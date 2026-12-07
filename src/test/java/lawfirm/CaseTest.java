
package lawfirm;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author saraf
 */
public class CaseTest {
    
    private Lawyer lawyer;
    
    @Before
    public void setUp() {
    DataStore.reset();
    lawyer = DataStore.findLawyerByID(1);

    }

    /**
     * Test of createCase method, of class Case.
     */
    
    //Create Case successfully
    @Test
    public void testCreateCase() {
        System.out.println("Create Case successfully");
        Case result = Case.createCase("1023456789", "Family","Majed Ali", "1123456789", 10000, lawyer);
        assertNotNull(result);
        assertEquals("Family", result.getCaseType());
        assertEquals("Open", result.getCaseStatus());
        assertEquals(LocalDate.now(), result.getOpeningDate());
        assertSame(lawyer, result.getLawyer());
    }
    //test Client Not Found
    @Test(expected = IllegalArgumentException.class)
    public void testClientNotFound() {
        System.out.println("test Client Not Found");
        Case result = Case.createCase("9999999999", "Family", "Majed Ali", "1123456789", 10000, lawyer);
        
    }
    //Test lawyer not found
    @Test(expected = IllegalArgumentException.class)
    public void testLawyerNotFound() {
        System.out.println("test lawyer Not Found");

        Lawyer unknownLawyer = new Lawyer(99,"Unknown","1234567890","unknown@mail.com","0500000000");

        Case.createCase("1023456789","Family","Majed Ali","1123456789",10000,unknownLawyer);
    }
    //Test missing required fields
    @Test(expected = IllegalArgumentException.class)
    public void testMissingFields() {
        System.out.println("test missing required fields");

        Case.createCase(null,"Family","Majed Ali","1123456789",10000,lawyer);
    }

    //Test invalid case type
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidCaseType() {
        System.out.println("test invalid case type");

        Case.createCase("1023456789","","Majed Ali","1123456789",10000,lawyer);
    }


}   

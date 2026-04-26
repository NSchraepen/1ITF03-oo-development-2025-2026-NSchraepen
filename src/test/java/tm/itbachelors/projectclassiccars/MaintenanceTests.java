package tm.itbachelors.projectclassiccars;

import tm.itbachelors.projectclassiccars.model.Maintenance;
import tm.itbachelors.projectclassiccars.model.Staff;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@SpringBootTest
public class MaintenanceTests {

    /**
     * Test of constructor en getters
     */
    @Test
    public void testConstructorEnGetters() {
        Maintenance maintenance = new Maintenance("Oil Change", 60, 80.0);
        assertEquals("Oil Change", maintenance.getType());
        assertEquals(60, maintenance.getDuration());
        assertEquals(80.0, maintenance.getHourlyRate());
        assertNull(maintenance.getResponsible());
    }

    /**
     * Test of setType method, of class Maintenance.
     */
    @Test
    public void testSetType() {
        Maintenance maintenance = new Maintenance("Oil Change", 60, 80.0);
        maintenance.setType("Brake Inspection");
        assertEquals("Brake Inspection", maintenance.getType());
    }

    /**
     * Test of setDuration, of class Maintenance.
     */
    @Test
    public void testSetDuration() {
        Maintenance maintenance = new Maintenance("Oil Change", 60, 80.0);
        maintenance.setDuration(120);
        assertEquals(120, maintenance.getDuration());
    }

    /**
     * Test of setHourlyRate, of class Maintenance.
     */
    @Test
    public void setHourlyRate() {
        Maintenance maintenance = new Maintenance("Oil Change", 60, 80.0);
        maintenance.setHourlyRate(50.0);
        assertEquals(50.0, maintenance.getHourlyRate());
    }

    /**
     * Test of setResponsible method, of class Maintenance.
     */
    @Test
    public void testResponsible() {
        Maintenance maintenance = new Maintenance("Oil Change", 60, 80.0);
        Staff staff = new Staff("Luigi", "Mario");
        maintenance.setResponsible(staff);
        assertEquals(staff, maintenance.getResponsible());
    }

    /**
     * Test of getPrice method, of class Maintenance.
     */
    @Test
    public void testGetPrice() {
        Maintenance maintenance = new Maintenance("Oil Change", 60, 80.0);
        assertEquals(80.0, maintenance.getPrice());
        Maintenance maintenance2 = new Maintenance("Brake Inspection", 90, 75.0);
        assertEquals(112.5, maintenance2.getPrice());
    }
}
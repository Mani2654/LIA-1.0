

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class SeaFoodTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class SeaFoodTest
{
    /**
     * Default constructor for test class SeaFoodTest
     */
    public SeaFoodTest()
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }

    @Test
    public void testShellfishAndType()
    {
        SeaFood seaFood1 = new SeaFood("Shrimp", "Fresh");
        assertEquals("Sea food", seaFood1.getType());
        assertEquals(true, seaFood1.isShellfish());
    }



    @Test
    public void testSetterAndEquals()
    {
        SeaFood seaFood1 = new SeaFood("Salmon", "Frozen");
        assertEquals(false, seaFood1.isShellfish());
        SeaFood seaFood2 = new SeaFood("Salmon", "Frozen");
        assertEquals(true, seaFood1.equals(seaFood2));
    }
}



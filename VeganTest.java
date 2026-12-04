import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Tests the Vegan child class.
 */
public class VeganTest {

    @Test
    public void testVeganConstructor() {
        Vegan recipe = new Vegan("Lentil Soup", 4);

        assertEquals("Lentil Soup", recipe.getTitle());
        assertEquals(4, recipe.getServings());
        assertEquals("Vegan", recipe.getType());
        assertTrue(recipe.hasTag("Vegan"));
    }

    @Test
    public void testVeganRecipesCanBeCompared() {
        Vegan first = new Vegan("Bean Salad", 2);
        Vegan second = new Vegan("Bean Salad", 2);

        assertEquals(first, second);

        second.setTitle("Different Salad");
        assertNotEquals(first, second);
    }

    @Test
    public void testToStringContainsRecipeInformation() {
        Vegan recipe = new Vegan("Vegetable Curry", 3);

        assertTrue(recipe.toString().contains("Vegetable Curry"));
        assertTrue(recipe.toString().contains("Vegan"));
    }
}

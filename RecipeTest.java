import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Tests the methods inherited from Recipe by using a Vegan recipe.
 */
public class RecipeTest {

    @Test
    public void testDefaultValues() {
        Vegan recipe = new Vegan();

        assertEquals("Untitled Recipe", recipe.getTitle());
        assertEquals(1, recipe.getServings());
        assertEquals(0.0, recipe.getAverageRating(), 0.001);
    }

    @Test
    public void testAddRatingAndAverage() {
        Vegan recipe = new Vegan();

        recipe.addRating(4.0);
        recipe.addRating(5.0);

        assertEquals(4.5, recipe.getAverageRating(), 0.001);
        assertEquals(2, recipe.getRatingCount());
    }

    @Test
    public void testAddIngredientAndTag() {
        Vegan recipe = new Vegan();

        recipe.addIngredient("Tomatoes");
        recipe.addTag("Dinner");

        assertTrue(recipe.getIngredients().contains("Tomatoes"));
        assertTrue(recipe.hasTag("Dinner"));
    }
}

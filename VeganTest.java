import static org.junit.Assert.*;
import org.junit.Test;
import java.util.ArrayList;

/**
 * Tests the Vegan child class and the Recipe behaviour it inherits.
 *
 * @author (your name)
 * @version 2.0
 */
public class VeganTest
{
    @Test
    public void testDefaultConstructor()
    {
        Vegan recipe = new Vegan();

        assertEquals("Untitled Recipe", recipe.getTitle());
        assertEquals(1, recipe.getServings());
        assertEquals("Vegan", recipe.getType());
        assertEquals(0, recipe.getIngredients().size());
    }

    @Test
    public void testSettersChangeTitleAndServings()
    {
        Vegan recipe = new Vegan();
        recipe.setTitle("Lentil Soup");
        recipe.setServings(4);

        assertEquals("Lentil Soup", recipe.getTitle());
        assertEquals(4, recipe.getServings());
    }

    @Test
    public void testBadTitleAndServingsAreFixed()
    {
        Vegan recipe = new Vegan();
        recipe.setTitle(null);
        recipe.setServings(-3);

        assertEquals("Untitled Recipe", recipe.getTitle());
        assertEquals(1, recipe.getServings());
    }

    @Test
    public void testAddIngredientWithEnumerations()
    {
        Vegan recipe = new Vegan();
        recipe.addIngredient("Lentils", 200.0, IngredientCategory.LEGUME);
        recipe.addIngredient("Olive oil", 2.0, IngredientCategory.FAT_OR_OIL);

        assertEquals(2, recipe.getIngredients().size());
        assertEquals("Lentils", recipe.getIngredients().get(0));
        assertEquals(200.0, recipe.getAmounts().get(0), 0.001);
        assertEquals(IngredientCategory.FAT_OR_OIL, recipe.getCategories().get(1));
    }

    @Test
    public void testAddIngredientNameOnlyUsesDefaults()
    {
        Vegan recipe = new Vegan();
        recipe.addIngredient("Salt");

        assertEquals(0.0, recipe.getAmounts().get(0), 0.001);
        assertEquals(IngredientCategory.OTHER, recipe.getCategories().get(0));
    }

    @Test
    public void testScaleChangesServingsAndAmounts()
    {
        Vegan recipe = new Vegan();
        recipe.setServings(2);
        recipe.addIngredient("Carrots", 100.0, IngredientCategory.VEGETABLE);
        recipe.scale(6);

        assertEquals(6, recipe.getServings());
        assertEquals(300.0, recipe.getAmounts().get(0), 0.001);
    }

    @Test
    public void testRatingsAndAverage()
    {
        Vegan recipe = new Vegan();
        recipe.addRating(4.0);
        recipe.addRating(5.0);
        recipe.addRating(9.0);

        assertEquals(2, recipe.getRatingCount());
        assertEquals(4.5, recipe.getAverageRating(), 0.001);
    }

    @Test
    public void testTags()
    {
        Vegan recipe = new Vegan();
        recipe.addTag("Vegan");
        recipe.addTag("Vegan");

        assertTrue(recipe.hasTag("Vegan"));
        assertFalse(recipe.hasTag("Dinner"));
        assertEquals(1, recipe.getTags().size());
    }

    @Test
    public void testEqualsForSameContent()
    {
        Vegan first = new Vegan();
        Vegan second = new Vegan();
        first.setTitle("Bean Salad");
        second.setTitle("Bean Salad");
        first.addIngredient("Beans", 150.0, IngredientCategory.LEGUME);
        second.addIngredient("Beans", 150.0, IngredientCategory.LEGUME);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());

        second.setTitle("Different Salad");
        assertNotEquals(first, second);
    }

    @Test
    public void testEqualsWithNullAndOtherClass()
    {
        Vegan recipe = new Vegan();

        assertFalse(recipe.equals(null));
        assertFalse(recipe.equals("Vegan"));
        assertTrue(recipe.equals(recipe));
    }

    @Test
    public void testToStringContainsRecipeInformation()
    {
        Vegan recipe = new Vegan();
        recipe.setTitle("Vegetable Curry");
        recipe.setServings(3);

        assertTrue(recipe.toString().contains("Vegetable Curry"));
        assertTrue(recipe.toString().contains("Vegan"));
        assertTrue(recipe.toString().contains("3"));
    }

    @Test
    public void testGettersReturnCopies()
    {
        Vegan recipe = new Vegan();
        recipe.addStep("Chop the onion.");
        ArrayList<String> steps = recipe.getSteps();
        steps.clear();

        assertEquals(1, recipe.getSteps().size());
    }
}
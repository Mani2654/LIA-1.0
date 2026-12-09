/**
 * A vegan recipe. It is a child of Recipe, so it already has a title,
 * servings, ingredients, steps, tags and ratings.
 * Vegan adds two things of its own: if it is gluten free and a substitute
 * that replaces a non-vegan ingredient (for example "Flax egg").
 *
 * @author (your name)
 * @version 2.0
 */
public class Vegan extends Recipe
{
    private boolean glutenFree;
    private String substitutes;

    /**
     * Creates a vegan recipe with default values.
     */
    public Vegan()
    {
        super();
        setGlutenFree(false);
        setSubstitutes("");
    }

    /**
     * Creates a vegan recipe with a title and servings.
     */
    public Vegan(String title, int servings, boolean glutenFree, String substitutes)
    {
        super(title, servings);
        setGlutenFree(glutenFree);
        setSubstitutes(substitutes);
        loadDefaultDetails();
    }

    public boolean getGlutenFree()
    {
        return glutenFree;
    }

    public void setGlutenFree(boolean glutenFree)
    {
        this.glutenFree = glutenFree;
    }

    public String getSubstitutes()
    {
        return substitutes;
    }

    public void setSubstitutes(String substitutes)
    {
        if (substitutes == null)
        {
            this.substitutes = "";
        }
        else
        {
            this.substitutes = substitutes.trim();
        }
    }

    /**
     * Adds the vegan tag and a few ingredients and steps
     * depending on the substitute.
     */
    public void loadDefaultDetails()
    {
        addTag("vegan");

        if (glutenFree)
        {
            addTag("gluten-free");
        }

        if (substitutes.equals("Flax egg"))
        {
            addIngredient("Ground flaxseed (tbsp)", 1.0, IngredientCategory.GRAIN);
            addIngredient("Water (tbsp)", 3.0, IngredientCategory.LIQUID);

            addStep("Mix the ground flaxseed with the water.");
            addStep("Let it sit for 5 minutes until it gets thick.");
        }
        else if (substitutes.equals("Almond milk"))
        {
            addIngredient("Almond milk (cup)", 1.0, IngredientCategory.LIQUID);

            addStep("Use the almond milk in place of regular milk.");
        }
        else if (substitutes.equals("Tofu"))
        {
            addIngredient("Tofu (g)", 200.0, IngredientCategory.PROTEIN);

            addStep("Press the tofu and cut it into cubes.");
            addStep("Cook the tofu until golden.");
        }
    }

    /**
     * Fills this recipe with a vegan Caesar salad.
     */
    public void loadCaesarSalad()
    {
        setTitle("Vegan Caesar Salad");
        setServings(2);
        setSubstitutes("Vegan parmesan");
        addTag("vegan");
        addTag("salad");

        addIngredient("Romaine lettuce (head)", 1.0, IngredientCategory.VEGETABLE);
        addIngredient("Bread cubes (cup)", 1.0, IngredientCategory.GRAIN);
        addIngredient("Olive oil (tbsp)", 2.0, IngredientCategory.FAT_OR_OIL);
        addIngredient("Vegan mayonnaise (tbsp)", 3.0, IngredientCategory.FAT_OR_OIL);
        addIngredient("Lemon juice (tbsp)", 2.0, IngredientCategory.LIQUID);
        addIngredient("Garlic cloves", 1.0, IngredientCategory.VEGETABLE);
        addIngredient("Vegan parmesan (tbsp)", 2.0, IngredientCategory.OTHER);

        addStep("Toss the bread cubes in olive oil and toast them until crispy.");
        addStep("Mix the vegan mayonnaise, lemon juice and minced garlic to make the dressing.");
        addStep("Chop the romaine lettuce and put it in a bowl.");
        addStep("Add the dressing, croutons and vegan parmesan and toss.");
    }

    /**
     * Fills this recipe with a vegan potato salad.
     */
    public void loadPotatoSalad()
    {
        setTitle("Vegan Potato Salad");
        setServings(4);
        setSubstitutes("Vegan mayonnaise");
        addTag("vegan");
        addTag("salad");

        addIngredient("Potatoes (g)", 800.0, IngredientCategory.VEGETABLE);
        addIngredient("Vegan mayonnaise (tbsp)", 4.0, IngredientCategory.FAT_OR_OIL);
        addIngredient("Mustard (tsp)", 2.0, IngredientCategory.SPICE);
        addIngredient("Celery stalks", 2.0, IngredientCategory.VEGETABLE);
        addIngredient("Red onion", 0.5, IngredientCategory.VEGETABLE);
        addIngredient("Salt (tsp)", 1.0, IngredientCategory.SPICE);

        addStep("Boil the potatoes until soft, then let them cool and cut them into cubes.");
        addStep("Chop the celery and red onion.");
        addStep("Mix the vegan mayonnaise, mustard and salt in a bowl.");
        addStep("Add the potatoes, celery and onion and stir gently.");
        addStep("Chill in the fridge for 1 hour before serving.");
    }

    /**
     * Fills this recipe with a vegan Caprese salad.
     */
    public void loadCapreseSalad()
    {
        setTitle("Vegan Caprese Salad");
        setServings(2);
        setSubstitutes("Vegan mozzarella");
        addTag("vegan");
        addTag("salad");

        addIngredient("Tomatoes", 3.0, IngredientCategory.VEGETABLE);
        addIngredient("Vegan mozzarella (g)", 150.0, IngredientCategory.OTHER);
        addIngredient("Fresh basil leaves", 10.0, IngredientCategory.SPICE);
        addIngredient("Olive oil (tbsp)", 2.0, IngredientCategory.FAT_OR_OIL);
        addIngredient("Balsamic vinegar (tbsp)", 1.0, IngredientCategory.LIQUID);
        addIngredient("Salt (tsp)", 0.5, IngredientCategory.SPICE);

        addStep("Slice the tomatoes and the vegan mozzarella.");
        addStep("Layer the tomato, mozzarella and basil on a plate.");
        addStep("Drizzle with olive oil and balsamic vinegar.");
        addStep("Sprinkle with salt and serve.");
    }

    public String getType()
    {
        return "Vegan";
    }

    /**
     * Prints the substitute used in this recipe.
     */
    public void printSubstitutes()
    {
        if (substitutes.equals(""))
        {
            System.out.println("No substitutes.");
        }
        else
        {
            System.out.println("Substitute: " + substitutes);
        }
    }

    public String toString()
    {
        String substituteText = substitutes;
        if (substitutes.equals(""))
        {
            substituteText = "None";
        }
        return super.toString()
            + ", glutenFree: " + glutenFree
            + ", substitutes: " + substituteText;
    }

    public boolean equals(Object other)
    {
        if (!super.equals(other))
        {
            return false;
        }
        Vegan vegan = (Vegan) other;
        return glutenFree == vegan.glutenFree
            && substitutes.equals(vegan.substitutes);
    }

    public int hashCode()
    {
        int result = super.hashCode();
        if (glutenFree)
        {
            result = result + 1;
        }
        result = 31 * result + substitutes.hashCode();
        return result;
    }
}
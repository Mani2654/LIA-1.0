
/**
 * Write a description of class SeaFood here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Objects;

public class SeaFood extends Recipe
{
    private String seafoodType;
    private String freshOrFrozen;

    public SeaFood()
    {
        super();
        setSeafoodType("");
        setFreshOrFrozen("");
    }

    public SeaFood(String seafoodType, String freshOrFrozen)
    {
        this("Untitled " + (seafoodType == null ? "Seafood" : seafoodType.trim()),
             1,
             seafoodType,
             freshOrFrozen);
    }

    public SeaFood(String title, int servings, String seafoodType, String freshOrFrozen)
    {
        super(title, servings);
        setSeafoodType(seafoodType);
        setFreshOrFrozen(freshOrFrozen);
        loadDefaultDetails();
    }

    public String getSeafoodType()
    {
        return seafoodType;
    }

    public void setSeafoodType(String seafoodType)
    {
        if (seafoodType == null)
        {
            this.seafoodType = "";
        }
        else
        {
            this.seafoodType = seafoodType.trim();
        }
    }

    public String getFreshOrFrozen()
    {
        return freshOrFrozen;
    }

    public void setFreshOrFrozen(String freshOrFrozen)
    {
        if (freshOrFrozen == null)
        {
            this.freshOrFrozen = "";
        }
        else
        {
            this.freshOrFrozen = freshOrFrozen.trim();
        }
    }

    public void loadDefaultDetails()
    {
        addTag("seafood");

        if (seafoodType.equalsIgnoreCase("Shrimp"))
        {
            addIngredient("Shrimp", 300.0, IngredientCategory.PROTEIN);
            addIngredient("Garlic cloves", 2.0, IngredientCategory.VEGETABLE);
            addIngredient("Olive oil (tbsp)", 1.0, IngredientCategory.FAT_OR_OIL);

            addStep("Rinse and pat dry the shrimp.");
            addStep("Heat olive oil in a pan over medium heat and add minced garlic for 30 seconds.");
            addStep("Cook shrimp for 2 minutes per side until pink and opaque.");
        }
        else if (seafoodType.equalsIgnoreCase("Salmon"))
        {
            addIngredient("Salmon fillets", 2.0, IngredientCategory.PROTEIN);
            addIngredient("Lemon juice (tbsp)", 1.0, IngredientCategory.LIQUID);
            addIngredient("Olive oil (tbsp)", 1.0, IngredientCategory.FAT_OR_OIL);

            addStep("Preheat oven to 200C and line a baking tray.");
            addStep("Brush salmon with olive oil and lemon juice.");
            addStep("Bake for 12 to 15 minutes until flaky.");
        }
        else if (seafoodType.equalsIgnoreCase("Crab"))
        {
            addIngredient("Crab meat (g)", 250.0, IngredientCategory.PROTEIN);
            addIngredient("Butter (tbsp)", 2.0, IngredientCategory.FAT_OR_OIL);
            addIngredient("Chopped parsley (tbsp)", 1.0, IngredientCategory.VEGETABLE);

            addStep("Melt butter in a skillet over medium-low heat.");
            addStep("Gently fold in crab meat without breaking up large lumps.");
            addStep("Warm for 3 to 4 minutes and garnish with parsley.");
        }
        else
        {
            String label = seafoodType.isEmpty() ? "Seafood" : seafoodType;
            addIngredient(label, 250.0, IngredientCategory.PROTEIN);
            addIngredient("Cooking oil (tbsp)", 1.0, IngredientCategory.FAT_OR_OIL);

            addStep("Prep and season the " + label.toLowerCase() + ".");
            addStep("Cook thoroughly until done and serve.");
        }
    }

    public String getType()
    {
        return "Sea food";
    }

    public boolean isShellfish()
    {
        if (seafoodType == null)
        {
            return false;
        }
        return seafoodType.equalsIgnoreCase("Shrimp")
            || seafoodType.equalsIgnoreCase("Crab")
            || seafoodType.equalsIgnoreCase("Lobster");
    }

    public String toString()
    {
        String typeLabel = seafoodType.isEmpty() ? "Unspecified" : seafoodType;
        String freshLabel = freshOrFrozen.isEmpty() ? "Unspecified" : freshOrFrozen;
        return super.toString()
            + ", seafoodType: " + typeLabel
            + ", freshOrFrozen: " + freshLabel;
    }

    public boolean equals(Object other)
    {
        if (!super.equals(other))
        {
            return false;
        }
        SeaFood seaFood = (SeaFood) other;
        return seafoodType.equalsIgnoreCase(seaFood.seafoodType)
            && freshOrFrozen.equalsIgnoreCase(seaFood.freshOrFrozen);
    }

    public int hashCode()
    {
        int result = super.hashCode();
        result = 31 * result + seafoodType.toLowerCase().hashCode();
        result = 31 * result + freshOrFrozen.toLowerCase().hashCode();
        return result;
    }
}
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a general recipe (abstract parent class).
 * Vegan, Paestries and SeaFood inherit from this class and only have to
 * say what their type is by writing getType().
 *
 * Ingredients are stored in parallel lists: the item at position i of
 * ingredients, amounts and categories all describe the same ingredient.
 *
 * @author (your name)
 * @version 2.0
 */
public abstract class Recipe
{
    private static int nextId = 1;

    private int id;
    private String title;
    private int servings;
    private ArrayList<String> ingredients;
    private ArrayList<Double> amounts;
    private ArrayList<IngredientCategory> categories;
    private ArrayList<String> steps;
    private ArrayList<String> tags;
    private ArrayList<Double> ratings;

    /**
     * Creates a recipe with default values.
     */
    public Recipe()
    {
        this("Untitled Recipe", 1);
    }

    /**
     * Creates a recipe with a title and number of servings.
     */
    public Recipe(String title, int servings)
    {
        id = nextId;
        nextId++;
        ingredients = new ArrayList<String>();
        amounts = new ArrayList<Double>();
        categories = new ArrayList<IngredientCategory>();
        steps = new ArrayList<String>();
        tags = new ArrayList<String>();
        ratings = new ArrayList<Double>();
        setTitle(title);
        setServings(servings);
    }

    /**
     * Every child class must say what kind of recipe it is.
     */
    public abstract String getType();

    // ---------------------------------------------------------------
    // Getters and setters
    // ---------------------------------------------------------------

    public int getId()
    {
        return id;
    }

    public String getTitle()
    {
        return title;
    }

    /**
     * Sets the title. A null or empty title becomes "Untitled Recipe".
     */
    public void setTitle(String title)
    {
        if (title == null || title.trim().isEmpty())
        {
            this.title = "Untitled Recipe";
        }
        else
        {
            this.title = title;
        }
    }

    public int getServings()
    {
        return servings;
    }

    /**
     * Sets the servings. A value below 1 is changed to 1.
     */
    public void setServings(int servings)
    {
        if (servings < 1)
        {
            this.servings = 1;
        }
        else
        {
            this.servings = servings;
        }
    }

    public ArrayList<String> getIngredients()
    {
        return new ArrayList<String>(ingredients);
    }

    /**
     * Replaces the ingredient names. Amounts and categories are reset
     * to 0.0 and OTHER so all three lists stay the same size.
     */
    public void setIngredients(List<String> newIngredients)
    {
        ingredients = new ArrayList<String>();
        amounts = new ArrayList<Double>();
        categories = new ArrayList<IngredientCategory>();
        if (newIngredients != null)
        {
            for (String name : newIngredients)
            {
                addIngredient(name);
            }
        }
    }

    public ArrayList<Double> getAmounts()
    {
        return new ArrayList<Double>(amounts);
    }

    /**
     * Replaces the amounts. Ignored if the list size does not match the
     * number of ingredients.
     */
    public void setAmounts(List<Double> newAmounts)
    {
        if (newAmounts != null && newAmounts.size() == ingredients.size())
        {
            amounts = new ArrayList<Double>(newAmounts);
        }
    }

    public ArrayList<IngredientCategory> getCategories()
    {
        return new ArrayList<IngredientCategory>(categories);
    }

    /**
     * Replaces the categories. Ignored if the list size does not match the
     * number of ingredients.
     */
    public void setCategories(List<IngredientCategory> newCategories)
    {
        if (newCategories != null && newCategories.size() == ingredients.size())
        {
            categories = new ArrayList<IngredientCategory>(newCategories);
        }
    }

    public ArrayList<String> getSteps()
    {
        return new ArrayList<String>(steps);
    }

    public void setSteps(List<String> newSteps)
    {
        if (newSteps == null)
        {
            steps = new ArrayList<String>();
        }
        else
        {
            steps = new ArrayList<String>(newSteps);
        }
    }

    public ArrayList<String> getTags()
    {
        return new ArrayList<String>(tags);
    }

    public void setTags(List<String> newTags)
    {
        tags = new ArrayList<String>();
        if (newTags != null)
        {
            for (String tag : newTags)
            {
                addTag(tag);
            }
        }
    }

    public ArrayList<Double> getRatings()
    {
        return new ArrayList<Double>(ratings);
    }

    /**
     * Replaces the ratings. Values outside 0 to 5 are skipped.
     */
    public void setRatings(List<Double> newRatings)
    {
        ratings = new ArrayList<Double>();
        if (newRatings != null)
        {
            for (Double rating : newRatings)
            {
                if (rating != null)
                {
                    addRating(rating);
                }
            }
        }
    }

    public int getRatingCount()
    {
        return ratings.size();
    }

    public double getRatingSum()
    {
        double sum = 0.0;
        for (double rating : ratings)
        {
            sum += rating;
        }
        return sum;
    }

    // ---------------------------------------------------------------
    // Recipe behaviour
    // ---------------------------------------------------------------

    /**
     * Adds an ingredient with no amount (0.0, OTHER).
     */
    public void addIngredient(String name)
    {
        addIngredient(name, 0.0, IngredientCategory.OTHER);
    }

    /**
     * Adds an ingredient with an amount.
     */
    public void addIngredient(String name, double amount)
    {
        addIngredient(name, amount, IngredientCategory.OTHER);
    }

    /**
     * Adds an ingredient with an amount and a category.
     * A null name is ignored. A negative amount becomes 0.0.
     */
    public void addIngredient(String name, double amount, IngredientCategory category)
    {
        if (name == null || name.trim().isEmpty())
        {
            return;
        }
        if (amount < 0)
        {
            amount = 0.0;
        }
        if (category == null)
        {
            category = IngredientCategory.OTHER;
        }
        ingredients.add(name);
        amounts.add(amount);
        categories.add(category);
    }

    public void addStep(String step)
    {
        if (step != null && !step.trim().isEmpty())
        {
            steps.add(step);
        }
    }

    /**
     * Adds a tag. Empty tags and tags already in the recipe are ignored.
     */
    public void addTag(String tag)
    {
        if (tag != null && !tag.trim().isEmpty() && !tags.contains(tag))
        {
            tags.add(tag);
        }
    }

    public boolean hasTag(String tag)
    {
        return tags.contains(tag);
    }

    /**
     * Adds a rating between 0 and 5. Other values are ignored.
     */
    public void addRating(double rating)
    {
        if (rating >= 0.0 && rating <= 5.0)
        {
            ratings.add(rating);
        }
    }

    public double getAverageRating()
    {
        if (ratings.isEmpty())
        {
            return 0.0;
        }
        return getRatingSum() / ratings.size();
    }

    /**
     * Changes the number of servings and scales every ingredient amount
     * by the same ratio. A value below 1 is ignored.
     */
    public void scale(int newServings)
    {
        if (newServings < 1)
        {
            return;
        }
        double ratio = (double) newServings / servings;
        for (int i = 0; i < amounts.size(); i++)
        {
            amounts.set(i, amounts.get(i) * ratio);
        }
        servings = newServings;
    }

    public void printRecipeDetails()
    {
        System.out.println(toString());
        System.out.println("Ingredients:");
        for (int i = 0; i < ingredients.size(); i++)
        {
            System.out.println("  " + amounts.get(i) + " "
                + ingredients.get(i) + " (" + categories.get(i) + ")");
        }
        System.out.println("Steps:");
        for (int i = 0; i < steps.size(); i++)
        {
            System.out.println("  " + (i + 1) + ". " + steps.get(i));
        }
    }

    /**
     * Text description of the recipe.
     */
    public String toString()
    {
        return "Recipe type: " + getType()
            + ", id: " + id
            + ", title: " + title
            + ", servings: " + servings
            + ", tags: " + tags
            + ", average rating: " + getAverageRating();
    }

    /**
     * Two recipes are equal when they are the same class and have the same
     * title, servings, ingredients, amounts, categories, steps, tags
     * and ratings. The id is not used because every recipe gets its own id.
     */
    public boolean equals(Object other)
    {
        if (this == other)
        {
            return true;
        }
        if (other == null || getClass() != other.getClass())
        {
            return false;
        }

        Recipe recipe = (Recipe) other;
        return servings == recipe.servings
            && Objects.equals(title, recipe.title)
            && Objects.equals(ingredients, recipe.ingredients)
            && Objects.equals(amounts, recipe.amounts)
            && Objects.equals(categories, recipe.categories)
            && Objects.equals(steps, recipe.steps)
            && Objects.equals(tags, recipe.tags)
            && Objects.equals(ratings, recipe.ratings);
    }

    /**
     * Must stay consistent with equals().
     */
    public int hashCode()
    {
        return Objects.hash(title, servings, ingredients, amounts,
                            categories, steps, tags, ratings);
    }
}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Represents a general recipe.
 * Vegan and other recipe types inherit from this class.
 */
public abstract class Recipe {
    private String title;
    private int servings;
    private List<String> ingredients;
    private List<String> steps;
    private Set<String> tags;
    private double ratingSum;
    private int ratingCount;

    
    /**
     * Creates a recipe with default values.
     */
    public Recipe() {
        this("Untitled Recipe", 1);
    }

    /**
     * Creates a recipe with a title and number of servings.
     */
    public Recipe(String title, int servings) {
        setTitle(title);
        setServings(servings);
        ingredients = new ArrayList<String>();
        steps = new ArrayList<String>();
        tags = new HashSet<String>();
        ratingSum = 0.0;
        ratingCount = 0;
    }

    public abstract String getType();

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        title = title;
    }

    public int getServings() {
        return servings;
    }

    public void setServings(int servings) {
        servings = servings;
    }

    public List<String> getIngredients() {
        return new ArrayList<String>(ingredients);
    }

    public void setIngredients(List<String> ingredients) {
        ingredients = new ArrayList<String>(ingredients);
    }

    public List<String> getSteps() {
        return new ArrayList<String>(steps);
    }

    public void setSteps(List<String> steps) {
        steps = new ArrayList<String>(steps);
    }

    public Set<String> getTags() {
        return new HashSet<String>(tags);
    }

    public void setTags(Set<String> tags) {
        tags = new HashSet<String>(tags);
    }

    public double getRatingSum() {
        return ratingSum;
    }

    public void setRatingSum(double ratingSum) {
        ratingSum = ratingSum;
    }

    public int getRatingCount() {
        return ratingCount;
    }

    public void setRatingCount(int ratingCount) {
        this.ratingCount = ratingCount;
    }

    /**
     * Adds an ingredient to the recipe.
     */
    public void addIngredient(String ingredient) {
        ingredients.add(ingredient);
    }

    /**
     * Keeps the original method name from the starter project.
     * The ingredient and its amount are stored together as text.
     */
    public void addingredient(String ingredient, double amount) {
        addIngredient(ingredient + " - " + amount);
    }

    public void addStep(String step) {
        steps.add(step);
    }

    public void addTag(String tag) {
        tags.add(tag);
    }

    /**
     * Adds a rating between 0 and 5.
     */
    public void addRating(double rating) {
        ratingSum += rating;
        ratingCount++;
    }

    public double getAverageRating() {
        if (ratingCount == 0) {
            return 0.0;
        }
        return ratingSum / ratingCount;
    }

    /**
     * Changes the number of servings.
     * Ingredient amounts are not scaled because ingredients are stored as text.
     */
    public void scale(int newServings) {
        setServings(newServings);
    }

    public boolean hasTag(String tag) {
        return tags.contains(tag);
    }

    public void printRecipeDetails() {
        System.out.println(toString());
        System.out.println("Ingredients: " + ingredients);
        System.out.println("Steps: " + steps);
    }

    @Override
    public String toString() {
        return "Recipe type: " + getType()
            + ", title: " + title
            + ", servings: " + servings
            + ", tags: " + tags
            + ", average rating: " + getAverageRating();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }

        Recipe recipe = (Recipe) other;
        return servings == recipe.servings
            && Double.compare(ratingSum, recipe.ratingSum) == 0
            && ratingCount == recipe.ratingCount
            && Objects.equals(title, recipe.title)
            && Objects.equals(ingredients, recipe.ingredients)
            && Objects.equals(steps, recipe.steps)
            && Objects.equals(tags, recipe.tags);
    }

   
}

import java.util.ArrayList;

public class RecipeBook
{
    private ArrayList<Recipe> recipes = new ArrayList<Recipe>();

    public void addRecipe(Recipe recipe)
    {
        recipes.add(recipe);
    }

    // Returns null if no recipe has this id
    public Recipe getRecipe(int id)
    {
        for (Recipe r : recipes) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    public void printOne(Recipe r)
    {
        System.out.println(r.getId() + ". " + r.getTitle() + " (" + r.getType()
            + "), rating: " + r.getAverageRating());
    }

    public void listAllRecipes()
    {
        if (recipes.size() == 0) {
            System.out.println("No recipes yet.");
        }
        for (Recipe r : recipes) {
            printOne(r);
        }
    }

    public void search(String keyword)
    {
        for (Recipe r : recipes) {
            if (r.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                printOne(r);
            }
        }
        System.out.println("End of search.");
    }
}

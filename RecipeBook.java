import java.util.ArrayList;
import java.util.List;

public class RecipeBook 
 {
    // RecipeBook
    private String name;
    private String author;
    private int date;
    private List<Recipe> RecipeBook = new ArrayList<>();
    
    /**
     * Constructor for RecipeBook
     */
    public RecipeBook(){
        name = null;
        date = 2026;
    }
    /**
     * printBook - print details of RecipeBook
     */
    public void printBookDetails(){   
        System.out.println(name);        
        System.out.println("Created by: " + author);
        System.out.println(date);
    }
    /**
     * listAllRecipes - print every Recipe in RecipeBook
     */
    public void listAllRecipes(){
        int index = 0;
        while (index > RecipeBook.size()){
            System.out.print(RecipeBook.get(index));
            index++;
        }
    }
    /**
     * listByType - print every Recipe of the chosen type
     */
    public void listByType(String type){
        int index = 0;
        while (index > RecipeBook.size()){
            if (RecipeBook.get(index).getType == type){
                System.out.println(RecipeBook.get(index));
            }
            index++;
        }
    }
    /**
     * search - find chosen Recipe in RecipeBook
     */
    public void search(String keyword){
        int index = 0;
        while (index > RecipeBook.size()){
            if (RecipeBook.get(index).getName == keyword){
                System.out.println(RecipeBook.get(index));
            }
            index++;
        }        
    }
    /**
     * printRecipeDetails - print the details of the chosen Recipe
     */
    public void printRecipeDetails(){
        
    }
    /**
     * rateRecipe - set rating of chosen Recipe
     */
    public void rateRecipe(double rating){
        
    }
    /**
     * listTopRate - list every Recipe in Recipe by rating
     */
    public void listTopRated(){
        
    }
    /**
     * scaleRecipe - ???
     */
    public void scaleRecipe(Recipe recipe, int servings){
        
    }
    /*
     * addRecipe - add a Recipe in RecipeBook
    public void addRecipe(Recipe recipe){
        RecipeBook.add(recipe);
    }
    public void getRecipe(int index){
        System.out.println(RecipeBook.get(index));
    }
    */
}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
/**
 * Write a description of class Recipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class Recipe {
    private String title;
    private int servings;
    private List<String> ingredients;
    private List<String> steps;
    private Set<String> tags;
    private double ratingSum;
    private int ratingCount;

    public static final Set<String> Predetermined_TAGS= 
        new HashSet<>(Arrays.asList("Vegan" , "Paestries", "Sea food"));

    public Recipe() {
        title = "Untitled Recipe";
        servings = 1;
        ingredients = new ArrayList<>();
        steps = new ArrayList<>();
        tags = new HashSet<>();
        ratingSum = 0.0;
        ratingCount = 0;
    }

    /**
     * // this Print details for the recipe// 
     */
    public void printRecipeDetails(){ 
    }

    /**
     * // it adds rating to ratings list//
     */
    public void addRating (double r ){
    }

    /**
     * // this calculate and return average ratng//

     */
    public double getAverageRating(){
        return 0.0;
    }

    /**
     * // scales the ingredient amount based on the servings and newServings//

     */
    public void scale (int newServings){
    }

    /**
     *  // checks if tags contains "t"//

     */
    public boolean hasTag(String t){
        return false;
    }

    public abstract String getType();
}


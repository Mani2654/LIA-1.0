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
this.title = "Untitled Recipe";
this.servings = 1;
this.ingredients = new ArrayList<>();
this.steps = new ArrayList<>();
this.tags = new HashSet<>();
this.ratingSum = 0.0;
this.ratingCount = 0;

}
public void printRecipeDetails(){
// this Print details for the recipe// 

}
public void addRating (double r ){
// it adds rating to ratings list//
}
public double getAverageRating(){
// this calculate and return average ratng//
return 0.0;
}
public void scale (int newServings){
// scales the ingredient amount based on the servings and newServings//
}
public boolean hasTag(String t){
    // checks if tags contains "t"//
    return false;
}
public abstract String getType();
}


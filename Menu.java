import java.util.Scanner;

public class Menu
{
    private RecipeBook book = new RecipeBook();
    private Scanner input = new Scanner(System.in);
    private String exitKeyword = "exit";
    
    /**
     * start - Begin the session
     */
    public void start()
    {
        boolean running = true; // Check if menu is running
        
        // While the menu is running
        while (running) { 
            // Print :
            System.out.println(); 
            System.out.println("Please select one of the following actions: ");
            System.out.println("1. Add recipe");
            System.out.println("2. List recipes");
            System.out.println("3. Show details");
            System.out.println("4. Add ingredient");
            System.out.println("5. Add step");
            System.out.println("6. Rate recipe");
            System.out.println("7. Change servings");
            System.out.println("8. Search by title");
            System.out.println("Enter: '" + exitKeyword + "' to end the session");
            System.out.println("Your choice: ");
                        
            String rawChoice = input.nextLine(); // Read user input
            System.out.print(rawChoice);
            
            String normalized = rawChoice.trim().toLowerCase(); // Trim and toLowerCase input
            
            // If the input is "exit", end the session
            if (normalized.equals(exitKeyword.trim().toLowerCase())) {
                running = false;
            } else {
                try 
                {
                    int choice = Integer.parseInt(normalized); // Input to int
                    if (choice == 1) {
                        addRecipe();
                    } else if (choice == 2) {
                        book.listAllRecipes();
                    } else if (choice >= 3 && choice <= 7) {
                        useRecipe(choice);
                    } else if (choice == 8) {
                        book.search(readText("Keyword:"));
                    } else {
                        System.out.println("Invalid choice.");
                    }
                } catch (NumberFormatException choice) // If choice = this exception, do
                {
                    System.out.println("Invalid choice.");
                }
            }
        }
        exitMenu();
    }
    
    /**
     * addrecipe - Add a Recipe to the RecipeBook
     */
    private void addRecipe()
    {   
        String type = readText("Enter recipe type: vegan/pastry/seafood");
        String normalizedType = type.trim().toLowerCase();
        Recipe r;
        if (normalizedType.equals("vegan")) {
            r = new Vegan();
        } else if (normalizedType.equals("pastry")) {
            r = new Pastries();
        } else if (normalizedType.equals("seafood")) {
            String kind = readText("What kind?: Shrimp/Salmon/Crab");
            String state = readText("Fresh or Frozen?:");
            r = new SeaFood(kind, state);
        } else {
            System.out.println("Invalid type.");
            return;
        }
        r.setTitle(readText("Recipe name:"));
        r.setServings(readInt("Servings:"));
        book.addRecipe(r);
        System.out.println("Recipe added with id " + r.getId());
    }

    // Choices 3 to 7 work on one recipe
    private void useRecipe(int choice)
    {
        book.listAllRecipes();
        Recipe r = book.getRecipe(readInt("Recipe id:"));
        if (r == null) {
            System.out.println("Recipe not found.");
            return;
        }

        if (choice == 3) {
            r.printRecipeDetails();
        } else if (choice == 4) {
            String name = readText("Ingredient (with unit, ex: g flour):");
            r.addIngredient(name, readDouble("Amount:"));
        } else if (choice == 5) {
            r.addStep(readText("Step:"));
        } else if (choice == 6) {
            r.addRating(readDouble("Rating (0 to 5):"));
        } else if (choice == 7) {
            r.scale(readInt("New servings:"));
        }
    }
    
    /**
     * readText - Read Strings
     */
    private String readText(String question)
    {
        System.out.println(question);
        return input.nextLine();
    }

    /**
     * readInt - Read Integers
     */
    private int readInt(String question)
    {
        System.out.println(question);
        while (!input.hasNextInt()) {
            System.out.println("Please enter a whole number.");
            input.nextLine();
        }
        int number = input.nextInt();
        input.nextLine(); // removes the Enter key
        return number;
    }
    
    /**
     * readDouble - read Doubles
     */
    private double readDouble(String question)
    {
        System.out.println(question);
        while (!input.hasNextDouble()) {
            System.out.println("Please enter a number.");
            input.nextLine();
        }
        double number = input.nextDouble();
        input.nextLine();
        return number;
    }
    
    /**
     * exitMenu - Ends the session and asks if user wants to try again.
     */
    private void exitMenu()
    {
        System.out.println("Current session ended");
        String rawChoice = readText("Would you like to start a new session?: Y/N ");
        String normalized = rawChoice.trim().toLowerCase();
        
        if (normalized.equals("yes") || normalized.equals("y")) {
            start();
        } else if (normalized.equals("no") || normalized.equals("n")) {
            System.out.println("...");
        } else {
            System.out.println("Invalid answer...");
        }
    }
}

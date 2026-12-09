import java.util.Scanner;

public class Menu
{
    private RecipeBook book = new RecipeBook();
    private Scanner input = new Scanner(System.in);

    public static void main(String[] args)
    {
        Menu menu = new Menu();
        menu.start();
    }

    public void start()
    {
        int choice = -1;
        while (choice != 0) {
            System.out.println();
            System.out.println("1. Add recipe");
            System.out.println("2. List recipes");
            System.out.println("3. Show details");
            System.out.println("4. Add ingredient");
            System.out.println("5. Add step");
            System.out.println("6. Rate recipe");
            System.out.println("7. Change servings");
            System.out.println("8. Search by title");
            System.out.println("0. Quit");
            choice = readInt("Your choice:");

            if (choice == 1) {
                addRecipe();
            } else if (choice == 2) {
                book.listAllRecipes();
            } else if (choice >= 3 && choice <= 7) {
                useRecipe(choice);
            } else if (choice == 8) {
                book.search(readText("Keyword:"));
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        }
        System.out.println("Goodbye!");
    }

    private void addRecipe()
    {
        int type = readInt("1 = Vegan, 2 = Pastry, 3 = Seafood");
        Recipe r;
        if (type == 1) {
            r = new Vegan();
        } else if (type == 2) {
            r = new Paestries();
        } else if (type == 3) {
            String kind = readText("Kind of seafood:");
            String state = readText("Fresh or Frozen:");
            r = new SeaFood(kind, state);
        } else {
            System.out.println("Invalid type.");
            return;
        }
        r.setTitle(readText("Title:"));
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

    private String readText(String question)
    {
        System.out.println(question);
        return input.nextLine();
    }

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
}
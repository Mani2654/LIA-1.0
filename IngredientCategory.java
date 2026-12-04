/**
 * Enumeration of the categories an ingredient can belong to.
 * Used by the Recipe class.
 *
 * @author (your name)
 * @version 1.0
 */
public enum IngredientCategory
{
    VEGETABLE("Vegetable"),
    FRUIT("Fruit"),
    LEGUME("Legume"),
    GRAIN("Grain"),
    PROTEIN("Protein"),
    DAIRY("Dairy"),
    FAT_OR_OIL("Fat or oil"),
    SPICE("Spice"),
    LIQUID("Liquid"),
    OTHER("Other");

    private final String label;

    /**
     * Creates a category with its readable label.
     */
    private IngredientCategory(String label)
    {
        this.label = label;
    }

    public String getLabel()
    {
        return label;
    }

    public String toString()
    {
        return label;
    }
}

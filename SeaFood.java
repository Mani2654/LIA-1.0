
/**
 * Write a description of class SeaFood here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SeaFood extends Recipe
{
    public String seafoodType;
    public String freshOrFrozen;
    
    public SeaFood()
    {
        super();
        seafoodType = "";
        freshOrFrozen = "";
    }

    public String getType()
    {
        return "Sea food";
    }
    
    public boolean isShellfish()
    {
        if (seafoodType.equals("Shrimp") || seafoodType.equals("Crab") || seafoodType.equals("Lobster"))
        {
            return true;
        } else {
            return false;
        }
    }
}
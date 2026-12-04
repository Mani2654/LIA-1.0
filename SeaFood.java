
/**
 * Write a description of class SeaFood here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SeaFood extends Recipe
{
    private String seafoodType;
    private String freshOrFrozen;

    public SeaFood()
    {
        super();
        seafoodType = "";
        freshOrFrozen = "";
    }

    public SeaFood(String seafoodType, String freshOrFrozen)
    {
        super();
        this.seafoodType = seafoodType;
        this.freshOrFrozen = freshOrFrozen;
    }

    public String getSeafoodType()
    {
        return seafoodType;
    }

    public void setSeafoodType(String seafoodType)
    {
        this.seafoodType = seafoodType;
    }

    public String getFreshOrFrozen()
    {
        return freshOrFrozen;
    }

    public void setFreshOrFrozen(String freshOrFrozen)
    {
        this.freshOrFrozen = freshOrFrozen;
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
        }
        return false;
    }

    public String toString()
    {
        return "SeaFood (" + seafoodType + ", " + freshOrFrozen + ")";
    }

    public boolean equals(Object obj)
    {
        if (this == obj)
        {
            return true;
        }
        if (!(obj instanceof SeaFood))
        {
            return false;
        }
        SeaFood other = (SeaFood) obj;
        return seafoodType.equals(other.seafoodType) && freshOrFrozen.equals(other.freshOrFrozen);
    }
}
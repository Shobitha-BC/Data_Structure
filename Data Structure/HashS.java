import java.util.HashSet;
public class HashS
{
    public static void main(String[] args)
    {
        HashSet<String> colors=new HashSet<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        colors.add("Green"); // Duplicate, will not be added

        for(String color:colors)
        {
            System.out.println(color);
        }
    }
}
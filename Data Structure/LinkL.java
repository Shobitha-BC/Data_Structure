import java.util.LinkedList;
public class LinkL
{
    public static void main(String[] args)
    {
        LinkedList<String> names=new LinkedList<>();
        names.add("Anu");
        names.add("Raj");
        names.add("Tharun");
        for(String n:names)
        {
            System.out.println(n);
        }
    }
}
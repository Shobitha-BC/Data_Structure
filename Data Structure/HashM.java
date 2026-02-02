import java.util.HashMap;
public class HashM
{
    public static void main(String[] args)
    {
        HashMap<Integer,String> students= new HashMap<>();
        students.put(101,"Raghav");
        students.put(101,"Raghu");
        students.put(103,"Raju");
        System.out.println(students.get(101));

    }
}
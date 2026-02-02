import java.util.Hashtable;
public class HashT
{
    public static void main(String[] args) {
        Hashtable<Integer, String> Stud = new Hashtable<>();
        Stud.put(101,"Anu");
        Stud.put(102,"Raj");
        Stud.put(103,"Rani");
         for(int key : Stud.keySet()){
            System.out.println("Code: " + key + ", Country: " + Stud.get(key));
        }
    }
}
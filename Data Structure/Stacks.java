import java.util.Stack;
public class Stacks         
{
    public static void main(String[] args) {
        Stack<String> bookStack = new Stack<>();
        bookStack.push("The Great Gatsby");
        bookStack.push("1984");
        bookStack.push("To Kill a Mockingbird");
        bookStack.push("Pride and Prejudice");
        bookStack.push("The Catcher in the Rye");
        
        while(!bookStack.isEmpty()) {
            System.out.println("Popped: " + bookStack.pop());
        }
    }
}
import java.util.*;
class StackEx{
    public static void main(String args[]){
        Stack<String> stack = new Stack<String>();
        stack.push("apple");
        stack.push("mango");
        stack.push("orange");
        stack.push("kiwi");
        stack.push("kiwi");

        System.out.println(stack.peek());
        
        // System.out.println(stack.size());

        //stack.pop();
        //System.out.println(stack);

        //stack.remove("kiwi");
       // System.out.println(stack);

        //System.out.println(stack.indexOf("mango"));
    }
}
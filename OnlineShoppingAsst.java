import java.util.*;
class OnlineShoppingAsst{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String newItem= sc.nextLine();
        List<String> products = new ArrayList<String>();
        products.add("mobile");
        products.add("Laptop");
        products.add("AC");
        products.add("microwave");
        products.add("fridge");

        if(products.contains(newItem)){
            System.out.println("Already exists");
        }
        else{
            products.add(newItem);
            System.out.println("Item aaded successfully");
            System.out.println(products);
        }

    }
}
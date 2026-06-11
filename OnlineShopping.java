import java.util.*;
class OnlineShopping{
    public static void main(String args[])
    {
        List<String> products = new ArrayList<String>();
        products.add("mobile");
        products.add("Laptop");
        products.add("AC");
        products.add("microwave");
        products.add("fridge");

        for(String ele:products){
            System.out.println(ele);
        }

    }
}
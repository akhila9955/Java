import java.util.*;
class OnlineShoppingAsst2{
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

        

        boolean undi=false;

        for(String ele:products){
            if(ele.equals(newItem)){
                undi=true;
                break;
            }
        }
        if(undi==true){
            System.out.println("already exists");
        }
        else{
            products.add(newItem);
            System.out.println("item added successfully");
            System.out.println(products);
        }

    }
}
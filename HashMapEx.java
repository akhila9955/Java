import java.util.*;
class HashMapEx{
    public void caluclateBill(){

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        HashMap<String,Integer> menu = new HashMap<String,Integer>();

        menu.put("biryani",450);
        menu.put("starters",500);
        menu.put("butter-chicken",399);
        menu.put("juicy Mandi",300);

        int total=0;
        
        String choice="yes";
        while(choice.equals("yes")){
            System.out.println("enter food to order");
            String food=sc.next();
            if(menu.containsKey(food)){
                total+=menu.get(food);
            
        }
        else{
            System.out.println(food + "not available");
            
        }
        System.out.println(food + "wants to order more(yes/no)");
        choice=sc.next();
        }
        System.out.println(total+((total*10)/100));


        

         

        //System.out.println(menu);

        //System.out.println(menu.contains("butter-chicken",399));

        //System.out.println(menu.get("biryani"));
    }
}

import java.util.*;
class LinkedListEx{
    public static void main(String args[]){
         LinkedList<Integer> lis = new LinkedList<Integer>();
          
          lis.add(10);
          lis.add(20);
          lis.add(30);
          lis.add(40);
          lis.add(50);
          lis.add(2,8);

          //System.out.println(lis);

          //for(Integer ele: lis){
            //System.out.println(ele);
          //}

          //for(int i=0;i<lis.size()-1;i++){
            //System.out.println(lis.get(2));
         // }
         for(int i=lis.size()-1;i>=0;i--){
            System.out.println(lis.get(i));
          }

          
    }
}
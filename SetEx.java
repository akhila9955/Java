import  java.util.*;
    class SetEx{
        public static void main(String args[]){
           // HashSet<Integer> s = new HashSet<Integer>();

            TreeSet<Integer> s = new TreeSet<Integer>();

            s.add(10);
            s.add(20);
            s.add(30);
            s.add(40);
            s.add(40);
            s.add(50);

            Iterator itr = s.iterator();
            while(itr.hasNext()){
                System.out.println(itr.next());
            }

            for(int ele: s){
                System.out.println(ele);
            }


           // System.out.println(s.contains(30));

            //s.removeAll(s);
            //System.out.println(s);
           

             //System.out.println(s.size());

            //s.remove(10);

            //System.out.println(s);
        }
    }

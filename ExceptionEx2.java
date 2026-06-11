class ExceptionEx2{
    public static void main(String args[]){
         System.out.println("HI");
         String s=null;
         
         try{
            System.out.println(s.length());
         }
         catch(NullPointerException np )
         {
            System.out.println("Exception occured");
         }
         finally{
            System.out.println("today is monday");
         }
         

         
         System.out.println("bye");
    }
}
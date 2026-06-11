class StringEx2{
    public static void main(String args[])
    {
        String name="Akhii";//String name=new String("Akhii");
        int len=name.length();
        for(int i=len-1;i>=0;i--){
        System.out.println(name.charAt(i)+" ");
        }
    }
}
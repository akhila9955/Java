class GetAsciiValueEx{
    public static void main(String args[]){
        String s="akhii";
        int len=s.length();
        char[] chr =s.toCharArray();
        for(char c:chr){
            System.out.println(c+"->"+(c-96));
        }

        

    }
}
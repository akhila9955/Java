class Array
{
    public static void main(String args[])
    {
     
      int a=5,b=23,s=7,t=17;
      int [] apples={5,6,-2,12};
      int [] oranges={-9,-7,8,2};

      int acount=0,ocount=0;
      for(int i=0;i<apples.length;++)
      {
        if(a+apples[i]>=S && a+apples[i]<=t)
        {
            acount++;
        }
      }
      for(int i=0;i<oranges.length;++)
      {
        if(o+oranges[i]>=S && o+oranges[i]<=t)
        {
            acount++;
        }
      }
      System.out.println("Apples:"+acount);
      System.out.println("Oranges:"+bcount);
    }
}
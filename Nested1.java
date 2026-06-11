import java.util.Scanner;
class Nested1
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        float cgpa = sc.nextFloat();
        if(cgpa>=7.5f)
        {
            int back=sc.nextInt();
            if(back<=2)
            {
                int coading=sc.nextInt();
                if (coading>=2)
                {
                    int comm=sc.nextInt();
                    if(comm>=60)
                    {
                        System.out.println("Eligible for placement :");
               }
                else{
                    System.out.println("Improve your communication");
                }
            }
           else {
                 System.out.println("sorry,atmost 2 backlogs accepted");
            }
        }
        else{
            System.out.println("sorry you need to clear atleast 2 coding to qualify");
        }
    }
}
}

 class MethodsEx3{
    public static int evenArraySum(int nums[])
    {
        int sum=0;
        for(int ele:nums){
            if(ele%2==0){
                sum+=ele;
            }
        }
        return sum;
    }
    public static void main(String args[])
    {
        MethodsEx3 me = new MethodsEx3();
        int[] nums={4,9,12,35,23,14};
        
        
        System.out.println("This is even" +evenArraySum(nums));
    }
 }
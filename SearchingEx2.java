class SearchingEx2{
    public static int linearSearch(int[] arr,int target){
        int i,index=-1;
        
        for(i=0;i<arr.length;i++){
            if(arr[i]==target){
                index=i;
                break;
            }
        }
        
            return index;
        
        
    }
    public static void main(String args[]){
        int[] arr={5,10,6,2,4,67,89};
        int target=10;
        int result=linearSearch(arr,target);
        if(result!=-1){
        
        System.out.println("Element found at index:" +result);
    }
    else{
        System.out.println("Element not found");
    }
    }
}
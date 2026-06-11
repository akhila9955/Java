class Electronics{
     public void turnon(){
        System.out.println("Devices has turned on....");
     }
}
class Smartphone extends Electronics{
    public void takeSelfie(){
        System.out.println("woow it is nice.....");
    }
}
class SingleInh{
    public static void main(String args[]){
      Smartphone iphone = new Smartphone(); 
      iphone.turnon();
      iphone.takeSelfie(); 
    }
}
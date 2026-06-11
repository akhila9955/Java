import java.io.*;
class FileOperation{
    public static void main(String args[])
    {
        File file = new File( "demo.txt");
        try{
            if(file.createNewFile()){
                System.out.println("File "+file.getName()+"created successfully");
            }
            else{
                System.out.println("file is exists "+file.getName());
            }
        }
        catch(IOException e){
            System.out.println("issue while creating file");
        }
    }
}
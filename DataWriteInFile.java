import java.io.*;
class DataWriteInFile{
    public static void main(String args[]){
        try{
            File file = new File("deemo.text");
            FileWriter writer = new FileWriter(file);
            writer.write("hello good morning!\n");
            writer.write("this is BITS\n");
            writer.write("teaching to 4th yr students\n");
            writer.close();
            System.out.println("data written successfully ");
        }
        catch(IOException e){
            System.out.println("Issue while writing data");
        }
    }
}
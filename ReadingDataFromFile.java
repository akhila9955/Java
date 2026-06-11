import java.io.*;
class ReadingDataFromFile{
    public static void main(String args[]){
        try{
            File file = new File("demo.text");
            Scanner reader = new Scanner(file);
            while(reader.hasNextLine()){
                 String data=reader.nextLine();
                System.out.println(data);
            }
            reader.close();
        }
        catch(IOException e){
            System.out.println("File not found");
        }
    }
}
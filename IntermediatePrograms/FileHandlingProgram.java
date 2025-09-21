import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class FileHandlingProgram {
    public static void main(String[] args) {

        try {
            File myFile = new File("java.txt");
            // ! Create file
            // if (myFile.createNewFile()) {
            // System.out.println("File Created Successfully :" + myFile.getName());
            // }
            // else {
            // System.out.println("Sorry File Already Exist :");
            // }
            // ! Read text from file
            Scanner sc = new Scanner(myFile);
            while (sc.hasNextLine()) {
                String data = sc.nextLine();
                System.out.println(data);

            }
            sc.close();
            // ! Write text into file
            // FileWriter file = new FileWriter("java.txt");
            // file.write("Hello Paijan I am Java Your Official GF");
            // file.write("This file has information of Teachers");
            // file.write("Name: Rosy Fernandes, Age: 36");
            // file.write("Name: Isha Mheta, Age: 29");
            // file.close();
            // System.out.println("File has been written into.");

            // ! Delete file
            File file = new File("java.txt");
            if (file.delete()) {
                System.out.println("Deleted Sccessfully: " + file.getName());
            } else {
                System.out.println("Error......");
            }

        } catch (Exception e) {
            System.out.println("Something went wrong...");
            e.printStackTrace();
        }

    }
}

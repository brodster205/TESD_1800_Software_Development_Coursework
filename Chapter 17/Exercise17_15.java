import java.io.*;
import java.util.Scanner;
public class Exercise17_15 {
public static void main(String[] args) throws IOException{
    Scanner nameInput = new Scanner(System.in);
    System.out.println("Enter a file name: ");
    String inputName = nameInput.nextLine();
    File file = new File(inputName + ".dat");
    if (!file.exists()){
        System.out.println("Could not find the file");
        nameInput.close();
        return;
    }
      try (
        RandomAccessFile input = new RandomAccessFile(inputName + ".dat", "rw");
      ){
        input.seek(0);
        int value = input.readInt();
        System.out.println("Read from file: " + value);
        int newValue = value - 5;
        input.seek(0);
        input.writeInt(newValue);
      }
      nameInput.close();
}
}
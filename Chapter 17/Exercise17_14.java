import java.io.*;
import java.util.Scanner;
public class Exercise17_14{
public static void main(String[] args) throws IOException{
   Scanner input = new Scanner(System.in);
   System.out.println("Enter a file name: ");
   String outputName = input.nextLine();
   System.out.println("Enter a number: ");
   int num = input.nextInt();
   try (
       RandomAccessFile output = new RandomAccessFile(outputName + ".dat", "rw");
   ){
       output.setLength(0);
       output.writeInt(num + 5);
}
input.close();
}
}
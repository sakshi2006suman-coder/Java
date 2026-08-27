//Write a Java program to copy the contents of one file to another file using FileInputStream and FileOutputStream classes.

import java.io.*;

public class FileCopy {
    public static void main(String[] args) throws IOException {

        FileInputStream fin = new FileInputStream("input.txt");
        FileOutputStream fout = new FileOutputStream("output.txt");

        int ch;
        while ((ch = fin.read()) != -1) {
            fout.write(ch);
        }

        fin.close();
        fout.close();

        System.out.println("File copied successfully.");
    }
}

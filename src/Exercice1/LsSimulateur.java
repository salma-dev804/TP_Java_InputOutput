package Exercice1;
import java.io.File;
import java.util.Scanner;

public class LsSimulateur {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the full path to the directory: ");
        String path = scanner.nextLine();

        File directory = new File(path);

        if (directory.exists() && directory.isDirectory()) {
            File[] contents = directory.listFiles();
            if (contents != null) {
                for (File f : contents) {
                    String type = f.isDirectory() ? "< DIR >" : "< FILE >";
                    String r = f.canRead() ? "r" : "-";
                    String w = f.canWrite() ? "w" : "-";
                    String h = f.isHidden() ? "h" : "-";
                    
                    System.out.printf("%s %s %s%s%s%n", f.getAbsolutePath(), type, r, w, h);
                }
            }
        } else {
            System.out.println("Error: The path provided is not a valid directory.");
        }
        scanner.close();
    }
}
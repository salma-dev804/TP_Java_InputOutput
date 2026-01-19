package Exercice2;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        MetierProduitImpl metier = new MetierProduitImpl();
        metier.loadData(); 
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n1. List 2. Search 3. Add 4. Delete 5. Save 6. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> metier.getAll().forEach(System.out::println);
                case 2 -> {
                    System.out.print("Enter ID: ");
                    System.out.println(metier.findById(sc.nextLong()));
                }
                case 3 -> {
                    System.out.print("ID, Name, Brand, Price, Desc, Stock: ");
                    metier.add(new Product(sc.nextLong(), sc.next(), sc.next(), sc.nextDouble(), sc.next(), sc.nextInt()));
                }
                case 4 -> {
                    System.out.print("ID to delete: ");
                    metier.delete(sc.nextLong());
                }
                case 5 -> metier.saveAll();
            }
        }
        sc.close();
    }
}
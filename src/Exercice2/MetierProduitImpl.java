package Exercice2;
import java.io.*;
import java.util.*;

public class MetierProduitImpl implements IProduitMetier {
    private List<Product> products = new ArrayList<>();
    private final String fileName = "products.dat";

    @Override
    public void add(Product p) { products.add(p); }
    
    @Override
    public List<Product> getAll() { return products; }
    
    @Override
    public Product findById(long id) {
        for (Product p : products) { if (p.getId() == id) return p; }
        return null;
    }

    @Override
    public void delete(long id) { products.removeIf(p -> p.getId() == id); }

    @Override
    public void saveAll() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(products);
            System.out.println("Data saved to " + fileName);
        } catch (IOException e) { System.out.println("Save error: " + e.getMessage()); }
    }

    @SuppressWarnings("unchecked")
    public void loadData() {
        File file = new File(fileName);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
                products = (List<Product>) ois.readObject();
            } catch (Exception e) { System.out.println("Load error: " + e.getMessage()); }
        }
    }
}
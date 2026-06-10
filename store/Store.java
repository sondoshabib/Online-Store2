/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package online.store;

/**
 *
 * @author ayman
 */
 ;
import java.util.ArrayList;
import java.util.Scanner;

public class Store {
    private ArrayList<Product> products;
    public Store() {
        products = new ArrayList<Product>();
    }
     public void addProduct(Product product) {
        if (searchProduct(product.getId()) != null) {
            System.out.println("Error: Product ID already exists.");
        } else {
            products.add(product);  
            System.out.println("Product added successfully.");
        }
    }

   
    public void displayProducts() {
        if (products.isEmpty()) { 
            System.out.println("No products available.");
        } else {
           
            for (Product p : products) {
                p.displayInfo();
            }
        }
    }
    public Product searchProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p; 
            }
        }
        return null;  
    }
    
public void updateProduct(int id) {
    Product foundProduct = searchProduct(id); 
    if (foundProduct != null) {
        Scanner input = new Scanner(System.in); 
        System.out.print("Enter new name: ");
        String newName = input.nextLine();
        foundProduct.setName(newName);
        
        System.out.print("Enter new price: ");
        double newPrice =  input.nextDouble();
        foundProduct.setPrice(newPrice);
        
       input.nextLine();  
        
        System.out.print("Enter new category: ");
        foundProduct.setCategory(input.nextLine());
        
        System.out.println("Update complete.");
    } else {
        System.out.println("Error: Product not found.");
    }
}
    public void deleteProduct(int id) {
        Product p = searchProduct(id);
        if (p != null) {
        products.remove(p); 
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }
 
    public double calculateInventoryValue() {
        double totalValue = 0;
        for (Product p : products) { 
            totalValue += (p.getPrice() * p.getQuantity());
        }
        return totalValue;
    }
}
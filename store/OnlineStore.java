/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package online.store;

import java.util.Scanner;

/**
 *
 * @author ayman
 */
public class OnlineStore {
    public static void main(String[] args) {
         Store myStore = new Store();
Scanner input = new Scanner(System.in);

int choice;

do {

    System.out.println("\n=== Inventory Management System ===");
    System.out.println("1. Add a new product");
    System.out.println("2. Display all products");
    System.out.println("3. Search for a product by ID");
    System.out.println("4. Update product information");
    System.out.println("5. Delete a product");
    System.out.println("6. Calculate total inventory value");
    System.out.println("7. Exit");

    System.out.print("Enter your choice: ");
    choice = input.nextInt();

    switch (choice) {

        case 1:

            System.out.print("ID: ");
            int id = input.nextInt();
            input.nextLine();

            System.out.print("Name: ");
            String name = input.nextLine();

            System.out.print("Price: ");
            double price = input.nextDouble();

            System.out.print("Quantity: ");
            int quantity = input.nextInt();
            input.nextLine();

            System.out.print("Category: ");
            String category = input.nextLine();

            Product p = new Product(id, name, price, quantity, category);
            myStore.addProduct(p);
            break;

        case 2:

            myStore.displayProducts();
            break;

        case 3:

            System.out.print("Enter Product ID: ");
            int searchId = input.nextInt();

            Product found = myStore.searchProduct(searchId);

            if (found != null) {
                System.out.println(found);
            } else {
                System.out.println("Product not found.");
            }

            break;

        case 4:

            System.out.print("Enter Product ID: ");
            int updateId = input.nextInt();
            input.nextLine();

            myStore.updateProduct(updateId);
            break;

        case 5:

            System.out.print("Enter Product ID: ");
            int deleteId = input.nextInt();

            myStore.deleteProduct(deleteId);
            break;

        case 6:

            System.out.println("Total Inventory Value = "
                    + myStore.calculateInventoryValue());

            break;

        case 7:

            System.out.println("Program Ended");
            break;

        default:

            System.out.println("Invalid Choice");
    }

} while (choice != 7);
    }
}
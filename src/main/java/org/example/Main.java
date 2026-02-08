package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        if (DBConnection.getConnection() == null) {
            System.out.println("DB connection failed");
            return;
        }

        System.out.println("DB connected!");

        CustomerDAO dao = new CustomerDAO();

        dao.createTable();

        Scanner sc = new Scanner(System.in);

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("City: ");
        String city = sc.nextLine();

        Customer customer = new Customer(id, name, email, city);
        dao.addCustomer(customer);

        System.out.println("\nCustomers from DB:");
        dao.getAllCustomers().forEach(System.out::println);


        System.out.print("\nOld city: ");
        String oldCity = sc.nextLine();

        System.out.print("New city: ");
        String newCity = sc.nextLine();

        dao.updateCity(oldCity, newCity);

        System.out.print("\nDelete customer by ID: ");
        int deleteId = sc.nextInt();

        dao.deleteCustomer(deleteId);

        sc.close();
    }
}
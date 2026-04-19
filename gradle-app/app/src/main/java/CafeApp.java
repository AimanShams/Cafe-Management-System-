package cafe;

import java.util.Scanner;
import java.sql.*;
import java.util.ArrayList;

public class CafeApp {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Cafe Management System ===");
            System.out.println("1. View Menu Items");
            System.out.println("2. Place Order");
            System.out.println("3. View Orders");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    viewMenuItems();
                    break;
                case 2:
                    placeOrder();
                    break;
                case 3:
                    viewOrders();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    public static void viewMenuItems() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            String query = "SELECT * FROM MenuItems";
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n=== Menu Items ===");
            System.out.printf("%-5s %-20s %-10s%n", "ID", "Name", "Price");

            while (rs.next()) {
                int id = rs.getInt("ItemID");
                String name = rs.getString("Name");
                int price = rs.getInt("Price");
                System.out.printf("%-5d %-20s %-10d%n", id, name, price);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void placeOrder() {
        System.out.print("Enter Customer Name: ");
        String customerName = scanner.nextLine();

        ArrayList<Integer> itemIDs = new ArrayList<>();
        String more;
        do {
            System.out.print("Enter Item ID to add to order: ");
            int itemID = scanner.nextInt();
            scanner.nextLine();
            itemIDs.add(itemID);
            System.out.print("Add another item? (y/n): ");
            more = scanner.nextLine();
        } while (more.equalsIgnoreCase("y"));

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            String insertOrder = "INSERT INTO Orders (CustomerName) VALUES ('" + customerName + "')";
            stmt.executeUpdate(insertOrder, Statement.RETURN_GENERATED_KEYS);
            ResultSet rs = stmt.getGeneratedKeys();
            int orderID = 0;
            if (rs.next()) {
                orderID = rs.getInt(1);
            }

            for (int itemID : itemIDs) {
                String insertOrderItem = "INSERT INTO OrderItems (OrderID, ItemID) VALUES (" + orderID + ", " + itemID + ")";
                stmt.executeUpdate(insertOrderItem);
            }

            System.out.println("Order placed successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void viewOrders() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            String query = "SELECT o.OrderID, o.CustomerName, mi.Name AS ItemName, mi.Price " +
                    "FROM Orders o " +
                    "JOIN OrderItems oi ON o.OrderID = oi.OrderID " +
                    "JOIN MenuItems mi ON oi.ItemID = mi.ItemID " +
                    "ORDER BY o.OrderID";

            ResultSet rs = stmt.executeQuery(query);

            int lastOrderID = -1;
            int orderTotal = 0;
            String customerName = "";

            while (rs.next()) {
                int orderID = rs.getInt("OrderID");
                String itemName = rs.getString("ItemName");
                int price = rs.getInt("Price");

                if (orderID != lastOrderID) {
                    if (lastOrderID != -1) {
                        System.out.println("Total Payment: " + orderTotal);
                        System.out.println("-----------------------------------");
                    }

                    lastOrderID = orderID;
                    customerName = rs.getString("CustomerName");
                    orderTotal = 0;

                    System.out.println("\nOrder ID: " + orderID);
                    System.out.println("Customer: " + customerName);
                    System.out.println("Items:");
                }

                System.out.printf("  - %s (%d)%n", itemName, price);
                orderTotal += price;
            }

            if (lastOrderID != -1) {
                System.out.println("Total Payment: " + orderTotal);
                System.out.println("-----------------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


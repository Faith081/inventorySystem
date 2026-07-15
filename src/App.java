import models.Stocks;
import models.User;
import services.InventoryService;
import services.UserService;
import utils.IdGenerator;

import java.math.BigDecimal;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        InventoryService inventoryService = new InventoryService();
        UserService userService = new UserService();

        User registeredUser = null;

        boolean running = true;

        while (running) {

            System.out.println("\n===== USER MANAGEMENT SYSTEM =====");
            System.out.println("1. Register User");
            System.out.println("2. Login");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. View Users");
            System.out.println("6. Find User by ID");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String password = scanner.nextLine();

                    registeredUser = new User(username, email, password);
                    userService.registerUser(registeredUser);

//                    System.out.println("User registered successfully.");
                    break;

                case 2:

                    if (registeredUser == null) {
                        System.out.println("No registered user found.");
                        break;
                    }

                    System.out.print("Enter Email: ");
                    String loginEmail = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String loginPassword = scanner.nextLine();

                    if (registeredUser.getEmail().equals(loginEmail)
                            && registeredUser.getPassword().equals(loginPassword)) {

                        System.out.println("Login Successful.");

                        boolean loggedIn = true;

                        while (loggedIn) {

                            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
                            System.out.println("1. Add Stock");
                            System.out.println("2. View Stocks");
                            System.out.println("3. Update Stock");
                            System.out.println("4. Delete Stock");
                            System.out.println("5. Find Stock by ID");
                            System.out.println("6. Logout");
                            System.out.print("Enter your choice: ");

                            int inventoryChoice = scanner.nextInt();
                            scanner.nextLine();

                            switch (inventoryChoice) {

                                case 1:
                                    System.out.println("Enter product name");
                                    String productName = scanner.nextLine();

                                    System.out.println("Enter price");
                                    BigDecimal price = scanner.nextBigDecimal();
                                    scanner.nextLine();


                                    System.out.println("enter product quantity");
                                    int qunatity = scanner.nextInt();
                                    scanner.nextLine();


                                    Stocks stock = new Stocks();
                                    stock.setQuantity(qunatity);
                                    stock.setProductName(productName);
                                    stock.setPrice(price);

                                   inventoryService.addStock(stock);
                                    System.out.println("stock added successfully");

                                    break;

                                case 2:
                                   inventoryService.viewStocks();
                                    break;

                                case 3:
                                    System.out.println("Enter the stockId");
                                    String stockId = scanner.nextLine();


                                    System.out.println("Enter the new product Name");
                                    String newProductName = scanner.nextLine();


                                    System.out.println("Enter the new Quantity");
                                    int newQuantity = scanner.nextInt();
                                    scanner.nextLine();


                                    System.out.println("Enter the new price");
                                    BigDecimal newPrice = scanner.nextBigDecimal();
                                    scanner.nextLine();


                                     inventoryService.updateStock(stockId, newProductName, newPrice, newQuantity);

                                    break;

                                case 4:
                                    System.out.println("Enter the stockId");
                                    String idStock = scanner.nextLine();


                                    inventoryService.removeStock(idStock);
                                    break;

                                case 5:
                                    System.out.println("Enter the StockId");
                                    String stockIdToBeFind = scanner.nextLine();


                                    inventoryService.findStockById(stockIdToBeFind);

                                    System.out.println("viewed by Id successfully");
                                    break;

                                case 6:
                                    loggedIn = false;
                                    System.out.println("Logged out successfully.");
                                    break;

                                default:
                                    System.out.println("Invalid choice.");
                            }
                        }

                    } else {
                        System.out.println("Incorrect email or password.");
                    }

                    break;

                case 3:

                    if (registeredUser == null) {
                        System.out.println("No registered user found.");
                        break;
                    }

                    System.out.print("Enter your Email: ");
                    String updateEmail = scanner.nextLine();

                    if (registeredUser.getEmail().equals(updateEmail)) {

                        System.out.print("Enter New Username: ");
                        String newUsername = scanner.nextLine();

                        System.out.print("Enter New Password: ");
                        String newPassword = scanner.nextLine();

                        registeredUser.setUserName(newUsername);
                        registeredUser.setPassword(newPassword);

                        System.out.println("User updated successfully.");

                    } else {
                        System.out.println("User not found.");
                    }

                    break;

                case 4:

                    if (registeredUser == null) {
                        System.out.println("No registered user found.");
                        break;
                    }

                    System.out.print("Enter your Email: ");
                    String deleteEmail = scanner.nextLine();

                    if (registeredUser.getEmail().equals(deleteEmail)) {

                        registeredUser = null;
                        System.out.println("User deleted successfully.");

                    } else {
                        System.out.println("User not found.");
                    }

                    break;

                case 5:

                    if (registeredUser == null) {
                        System.out.println("No users available.");
                    } else {
                        System.out.println(registeredUser);
                    }

                    break;

                case 6:

                    if (registeredUser == null) {
                        System.out.println("No users available.");
                    } else {
                        System.out.println("User ID: " + registeredUser.getId());
                    }

                    break;

                case 7:

                    running = false;
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}
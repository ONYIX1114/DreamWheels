package dreamwheels;

import java.util.Scanner;

public class DreamWheels {
    public static void main(String[] args) {

        Menu.showWelcome();

        Car[] cars = {
            new Car(1,  "Toyota",   "Corolla",     "Sedan",     "Petrol",   2023, 5, 22000),
            new Car(2,  "Honda",    "Civic",       "Sedan",     "Petrol",   2024, 5, 25000),
            new Car(3,  "Hyundai",  "Tucson",      "SUV",       "Diesel",   2023, 5, 31000),
            new Car(4,  "Toyota",   "Land Cruiser","SUV",       "Diesel",   2024, 7, 78000),
            new Car(5,  "Suzuki",   "Swift",       "Hatchback", "Petrol",   2022, 5, 14000),
            new Car(6,  "Tesla",    "Model 3",     "Sedan",     "Electric", 2024, 5, 42000),
            new Car(7,  "BMW",      "X5",          "SUV",       "Hybrid",   2024, 5, 65000),
            new Car(8,  "Ford",     "Mustang",     "Sports",    "Petrol",   2023, 4, 55000),
            new Car(9,  "Nissan",   "Leaf",        "Hatchback", "Electric", 2023, 5, 29000),
            new Car(10, "Toyota",   "Prius",       "Hatchback", "Hybrid",   2024, 5, 27000)
        };
            
            
        
        Scanner s = new Scanner(System.in);
        boolean running = true;
        
        
            try{   
                
                
        while (running) {
            Menu.showMenu();
            System.out.print("  > Enter your choice: ");
            int selection = s.nextInt();
            System.out.println();

            switch (selection) {
                case 1:
                    Car.showTableHeader();
                    for (Car c : cars) {
                        c.showTableRow();
                    }
                    Car.showTableFooter();
                    break;

                case 2:
                    System.out.print("Enter The Car ID (1-10): ");
                    int carId = s.nextInt();
                    if (carId >= 1 && carId <= cars.length) {
                        cars[carId - 1].getInfo();
                    } else {
                        System.out.println("  [!] Invalid Car ID. Please choose between 1 and 10.");
                    }
                    break;

                case 3:
                    System.out.print("   Please enter car Id that you like to buy :> ");
                    int buyId = s.nextInt();

                    if (buyId >= 1 && buyId <= cars.length) {
                        cars[buyId - 1].getInfo();
                        System.out.println("   Great Choice Sir, Now fill the form");

                        s.nextLine();

                        System.out.print("   Enter Your Name : ");
                        String name = s.nextLine();

                        System.out.print("   Your Age : ");
                        int age = s.nextInt();

                        s.nextLine();

                        System.out.print("   Your Address : ");
                        String address = s.nextLine();

                        System.out.print("   Enter Your Number : ");
                        String number = s.nextLine();

                        System.out.println("\n   ==========================================");
                        System.out.println("                 RECEIPT                  ");
                        System.out.println("   ==========================================");
                        System.out.println("    Name    : " + name);
                        System.out.println("    Age     : " + age);
                        System.out.println("    Address : " + address);
                        System.out.println("    Number  : " + number);
                        System.out.println("    Cash    : " + cars[buyId - 1].getPrice());
                        System.out.println("   ==========================================");
                        System.out.println("   Thank you for Purchasing from Dream Wheels. Visit Again Sir.");
                    } else {
                        System.out.println("   [!] Invalid Car ID. Please choose between 1 and 10.");
                    }
                    break;

                case 0:
                    System.out.println("  Thank you for using Dream Wheels. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("  [!] Invalid selection. Please choose a valid option.");
            }
            System.out.println();
        }
        
        }catch(Exception e){
               System.out.println(e);
                             }
        s.close();
    }
}

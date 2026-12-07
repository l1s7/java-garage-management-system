import java.util.Scanner;


public class App {
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

int capacity = 0;

while (capacity <=0){
System.out.print("Enter garage capacity: ");
    if (scanner.hasNextInt()){
        capacity = scanner.nextInt();
        if (capacity <= 0) {
            IO.println("Capacity must be greater than 0!");
        }
    } else {
        IO.println("Invalid input! Please, enter a number.");
        scanner.next();
        continue;
    }
}

Garage garage = new Garage(capacity);
System.out.println("Garage created!");

int choice  =  -1;

while (choice != 0) {

    System.out.println("\\n=== GARAGE MENU ===");
    System.out.println("1. Add a car");
    System.out.println("2. Remove a car");
    System.out.println("3. Show all cars");
    System.out.println("4. Find the fastest car");
    System.out.println("5. Show car count");
    System.out.println("0. Exit");
    System.out.print("Enter your choice: ");

    if (scanner.hasNextInt()){
    choice = scanner.nextInt();
    } else {
        IO.println("Invalid input! Please enter a number.");
        scanner.next();
        continue;
    }
    switch (choice) {
    case 1:
        System.out.print("Enter car brand: ");
        String brand = scanner.next();
        

        System.out.print("Enter car color: ");
        String color = scanner.next();
        

        
        int speed = readNonNegative(scanner, "Enter speed: ");

        
        int howManyPeople = readNonNegative(scanner, "Enter passenger count: ");

        
        int hp = readPositiveInt(scanner, "Enter HP: ");

        
        int gear = readPositiveInt(scanner, "Enter gear: ");


        Car newCar = new Car(howManyPeople, gear, speed, brand, hp, color);

        garage.addCar(newCar);

        break;
    case 2:
        System.out.print("Enter car brand to remove: ");
        String brand1 = scanner.next();
        garage.removeCar(brand1);
        break;
    case 3:
        garage.printCars();
        break;
    case 4: 
        Car fastest = garage.findFastest();
        
        if (fastest != null) {
            IO.println("The fastest one is " + fastest.getBrand() + ", going " + fastest.getSpeed() + " km/h");
        } else {
            IO.println("Garage is empty!");
        }
        break;
    case 5:
        System.out.println("Cars in garage: " + garage.getCarCount());
        break;

    case 0:
        System.out.println("Exiting...");
        break;

    default:
        System.out.println("Unknown command!");
}
}

System.out.println("Goodbye!");
scanner.close();

    }

    public static int readPositiveInt (Scanner scanner, String message){
        int number = 0;

        while (number <= 0){
            System.out.print(message);

            if (scanner.hasNextInt()){
                number = scanner.nextInt();
                if (number <= 0){
                    IO.println("Number must be greater than 0!");
                }
            } else {
                IO.println("Invalid input! Please, enter a number");
                scanner.next();
            }
        }
        return number;
    }

    public static int readNonNegative (Scanner scanner, String message){
        int number = -1;

        while (number < 0){
            System.out.print(message);

            if (scanner.hasNextInt()){
                number = scanner.nextInt();
                if (number < 0){
                    IO.println("Number must be natural!");
                }
            } else {
                IO.println("Invalid input! Please, enter a number");
                scanner.next();
            }
        }
        return number;
    }
}

import java.util.ArrayList ;
import java.util.Scanner ;

public class FleetApp {
    private ArrayList<Vehicle> vehicles = new ArrayList<>() ;
    private Scanner scanner = new Scanner(System.in) ;

    public void run() {
        while(true) {
            System.out.println("\nFleet Management System");
            System.out.println("1. Print all vehicles");
            System.out.println("2. Add new car");
            System.out.println("3. Add new bus");
            System.out.println("4. Show total yearly insurance fees");
            System.out.println("5. Show vehicles older than N years");
            System.out.println("6. Perform service for all vehicles");
            System.out.println("7. Quit");

            int choice = scanner.nextInt();
            scanner.nextLine() ;

            switch(choice) {
                case 1 -> printVehicles() ;
                case 2 -> addCar() ;
                case 3 -> addBus() ;
                case 4 -> showTotalInsuranceFee() ;
                case 5 -> showOlderVehicles() ;
                case 6 -> performService() ;
                case 7 -> {
                    System.out.println("bye!");
                    return ;
                }
                default -> System.out.println("choice is invalid");
            }
        }
    }

    private void printVehicles(){
        if(vehicles.isEmpty()) {
            System.out.println("no vehicles here");
            return;
        }
        for(Vehicle v : vehicles){
            System.out.println(v);
        }
    }

    private void addCar() {
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Base price: ");
        double price = scanner.nextDouble();
        System.out.print("Number of doors: ");
        int doors = scanner.nextInt();

        vehicles.add(new Car(model,year,price,doors)) ;
        System.out.println("car added . ");
    }
    private void addBus(){
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Base price: ");
        double price = scanner.nextDouble();
        System.out.print("Passenger capacity: ");
        int capacity = scanner.nextInt();

        vehicles.add(new Bus(model, year, price, capacity));
        System.out.println("Bus added.");
    }

    private void showTotalInsuranceFee(){
        double total = 0;
        for(Vehicle v : vehicles){
            total += v.calculateInsuranceFee() ;
        }
        System.out.println("total insurance fee is " + total);
    }

    private void showOlderVehicles(){
        System.out.println("Current year : ");
        int currentYear = scanner.nextInt() ;
        System.out.println("Older than N years: ");
        int n = scanner.nextInt() ;

        for (Vehicle v : vehicles){
            if (v.getAge(currentYear) > n) {
                System.out.println(v);
            }
        }
    }

    private void performService() {
        for (Vehicle v : vehicles) {
            v.performService();

        }
    }

    public static void main(String[] args) {
        new FleetApp().run() ;
    }
}

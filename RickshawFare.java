import java.util.Scanner;

public class RickshawFare {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        
        int baseFare = 40;          // Rs. 30 fare for base meaning the customers have to pay minimum 40rs everytime
        double perKm = 30;             // Rs.30  per km travelled
        double perMinute = 2;          // Rs.2 per minute
        double localDiscount = 0.20; // 20% discount for locals , x*20% is the same as x*0.20
        double nightRaise= 0.20; // 20% surcharge at night

        
        System.out.print("Enter distance (km): ");
        double distance = scan.nextDouble();

        System.out.print("Enter time (min): ");
        double time = scan.nextDouble();

        System.out.print("Is the customer local? (yes/no): ");
        String local= scan.next();

        System.out.print("Is the travel during night? (yes/no): ");
        String night = scan.next();

        
        double fare = baseFare + (distance * perKm) + (time * perMinute);
        //being a local gives certain discount
        if (local.equals("yes") && distance > 10) {
            fare = fare - (fare * localDiscount);
        }

        // night raise increase the prices at night 
        if (night.equals("yes")) {
            fare = fare + (fare * nightRaise);
        // Display result in Nepali format
    }
        System.out.println("भाडा: Rs. " +fare);

        scan.close();
    }
}

// Name: Enoch Sarkodie Ofori
// Student ID: 22488969
// Question 2: Inheritance Testing

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

            new Trotro("GR-1234-24", 15, 10.00, "Madina to Legon"),

            new Taxi("GR-5678-24", 20.00, true),

            new IntercityBus("GR-9012-24", 50, 40.00, "VIP Jeoun"),

            new VipBus("GR-3456-24", 40, 60.00, "STC", true)
        };

        System.out.println("===== TRANSPORT FARE SYSTEM =====");

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println("--------------------------------");
        }
    }
}
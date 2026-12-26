
/*
 * Name: [Owusu-Afari Lois Afaribea]
 * Student ID: 22457456
 * Question: 2 - Inheritance
 */

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
                new Trotro("GT-1234-25", 15, 5.0, "Accra - Madina"),
                new Taxi("GT-5678-25", 10.0, true),
                new IntercityBus("AS-1234-25", 50, 20.0, "STC"),
                new VipBus("AS-5678-25", 30, 30.0, "VIP", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));
            System.out.println();
        }
    }
}

// Name: Caleb paa kwasi Cobbina| Student ID: 22439446 | Question: Q2 (Inheritance)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 3.0, "Circle - Madina"),
            new Taxi("GW-5521-23", 5.0, true),
            new IntercityBus("AS-9012-24", 45, 20.0, "STC"),
            new VipBus("GT-7788-25", 38, 25.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(distanceKm));
        }
    }
}
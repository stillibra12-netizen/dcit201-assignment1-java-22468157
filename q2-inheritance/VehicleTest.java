// Name: IBRAHIM LAWAL | Student ID: 22468157 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.0, true),
            new IntercityBus("GT-9012-22", 45, 25.0, "STC"),
            new VipBus("GE-3456-25", 32, 30.0, "VIP Jeoun", true)
        };

        double tripKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(tripKm));
        }
    }
}

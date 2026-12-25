// Name: Addy Maame Ama Boakyewaa
// Student ID: 22453702
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle");
        vehicles[1] = new Taxi("GW-5678-23", 10.00, true);
        vehicles[2] = new IntercityBus("AS-9012-22", 45, 40.00, "STC");
        vehicles[3] = new VipBus("GT-3456-24", 30, 60.00, "VIP Transport", true);

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i].getDetails());
            System.out.println("Fare for 20 km: GHS " + vehicles[i].calculateFare(20));
            System.out.println();
        }
    }
}
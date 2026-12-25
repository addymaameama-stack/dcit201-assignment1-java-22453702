// Name: Addy Maame Ama Boakyewaa
// Student ID: 22453702
// Question 2

public class VipBus extends IntercityBus {
    private final boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return 1.5 * super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        if (hasWifi) {
            return super.getDetails() + " | Wi-Fi: Yes";
        } else {
            return super.getDetails() + " | Wi-Fi: No";
        }
    }
}
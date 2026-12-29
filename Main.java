
public class Main {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle();

        Vehicle v2 = new Vehicle(101, "Toyota", "Innova",
                "Car", 2500, true);

        Vehicle v3 = new Vehicle(102, "Honda", "Activa",
                "Bike", 800, true);

        Vehicle v4 = new Vehicle(103, "Hyundai", "i20",
                "Car", 1800, false);

        Vehicle[] vehicles = new Vehicle[50];

        vehicles[0] = v2;
        vehicles[1] = v3;
        vehicles[2] = v4;

        int count = 3;

        System.out.println("ALL VEHICLE DETAILS");

        for (int i = 0; i < count; i++) {
            vehicles[i].displayDetails();
        }

        System.out.println("AVAILABLE VEHICLES");

        for (int i = 0; i < count; i++) {
            if (vehicles[i].getIsAvailable()) {
                vehicles[i].displayDetails();
            }
        }

        int searchId = 102;
        boolean found = false;

        System.out.println("SEARCH VEHICLE");

        for (int i = 0; i < count; i++) {
            if (vehicles[i].getVehicleId() == searchId) {
                vehicles[i].displayDetails();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Vehicle Not Found");
        }

        System.out.println("UPDATE RENTAL PRICE");

        vehicles[1].setRentalPrice(1000);

        vehicles[1].updateAvailability(false);

        System.out.println("UPDATED VEHICLE DETAILS");

        vehicles[1].displayDetails();
    }
}

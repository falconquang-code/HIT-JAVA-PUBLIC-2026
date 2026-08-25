import java.util.List;

public interface VehicleService {
    void addVehicle(Vehicel vehicel);
    boolean updateVehicle(String id, Vehicel newVehicle);
    boolean deleteVehicle(String id);
    List<Vehicel> searchByName(String name);
    void sortByPrice(boolean ascending);
    void displayAllVehicles();
}

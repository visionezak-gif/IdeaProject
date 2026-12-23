import java.util.ArrayList;
import java.util.List;

public class ResidentRepository {
    private final List<Resident> residents = new ArrayList<>();
    private int id = 321;
    public int numberOfElements;

    public Resident create(int id, String firstName, String lastName, String phoneNUmber, String houseNUmber) {
        if (firstName == null || firstName.isBlank()) {
            throw  new IllegalArgumentException("First name is required");
        }

        if (lastName == null || lastName.isBlank()) {
            throw  new IllegalArgumentException("Last name is required");
        }

        if (phoneNUmber == null || phoneNUmber.isBlank()) {
            throw  new IllegalArgumentException("Phone number is required");
        }

        if (houseNUmber == null || houseNUmber.isBlank()) {
            throw  new IllegalArgumentException("house number is required");
        }

        Resident resident = new Resident(id, firstName, lastName, phoneNUmber, houseNUmber);
        residents.add(resident);
        id++;
        numberOfElements++;
        return resident;
    }


    public int getNumberOfResidents() {
        return numberOfElements;
    }

    public Resident findResidentById(int id) {
        for (Resident resident : residents){
            if (resident.getId() == id){
                return resident;
            }
        }
        return null;
    }

    public int getId() {
        return id;
    }
}

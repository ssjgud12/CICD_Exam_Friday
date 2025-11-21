package ie.atu.cicd1_exam_friday;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VehicleService
{
    private final List<Vehicle> store = new ArrayList<>();

    public List <Vehicle> findAll()
    {
        return new ArrayList<>(store);
    }


}

package ie.atu.cicd1_exam_friday.Service;

import ie.atu.cicd1_exam_friday.model.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class VehicleService
{
    private final List<Vehicle> store = new ArrayList<>();

    public List <Vehicle> findAll()
    {
        return new ArrayList<>(store);
    }


}

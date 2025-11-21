package ie.atu.cicd1_exam_friday.Controller;
import ie.atu.cicd1_exam_friday.model.Vehicle;
import ie.atu.cicd1_exam_friday.Service.VehicleService;
import ie.atu.cicd1_exam_friday.model.Vehicle;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class VehicleController
{

@GetMapping("/vehicle{RegNumber}")
public String GetVehicle(@Valid @PathVariable("RegNumber") String RegNumber)
{
   return "Registration Number: " + RegNumber;
}
@PostMapping()
public  ResponseEntity<String> CreateVehicle(@Valid @RequestBody Vehicle Vehicle)
{

}
@RestControllerAdvice
public class GlobalControllerAdvice
{
   @ExceptionHandler(IllegalArgumentException.class)
   @ResponseStatus(HttpStatus.NOT_FOUND)
   public Map <String> handleNotfound (IllegalArgumentException ex)
   {
      return Map.of("error", ex.getMessage());
   }
}
}

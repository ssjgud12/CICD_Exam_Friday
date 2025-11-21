package ie.atu.cicd1_exam_friday;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
@Builder
public class Vehicle
{
    @NotBlank
    private String DriverName;
    @NotBlank
    private String RegNumber;
    @NotBlank
    @Email
    private String DriverEmail;
    @NotBlank
    @Size(min=1, max=8)
    private int PassengerCapacity;
}

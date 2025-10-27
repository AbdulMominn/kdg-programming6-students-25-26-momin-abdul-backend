package be.kdg.prog6.project.restaurantmanagement.adapter.in.response;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OwnerInfoSecured {
    private String subjectid;
    private String email;
    private String firstName;
    private String lastName;
    private String message;
}

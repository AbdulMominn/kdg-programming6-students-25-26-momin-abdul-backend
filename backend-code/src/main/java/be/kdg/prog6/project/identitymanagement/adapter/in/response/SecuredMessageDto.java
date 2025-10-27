package be.kdg.prog6.project.identitymanagement.adapter.in.response;



import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class SecuredMessageDto {
    private String subjectid;
    private String email;
    private String firstName;
    private String lastName;
    private String message;
}
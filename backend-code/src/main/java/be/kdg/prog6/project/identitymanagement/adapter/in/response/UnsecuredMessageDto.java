package be.kdg.prog6.project.identitymanagement.adapter.in.response;

import lombok.Data;

@Data
public class UnsecuredMessageDto {
    private String message = "I am not secured";
}

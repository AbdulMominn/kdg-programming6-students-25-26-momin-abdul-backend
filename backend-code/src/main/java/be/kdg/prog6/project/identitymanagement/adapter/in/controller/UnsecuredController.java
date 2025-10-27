package be.kdg.prog6.project.identitymanagement.adapter.in.controller;

import be.kdg.prog6.project.identitymanagement.adapter.in.response.UnsecuredMessageDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class UnsecuredController {

    @GetMapping("/unsecured")
    public UnsecuredMessageDto getUnsecured(){
        return new UnsecuredMessageDto();
    }

}

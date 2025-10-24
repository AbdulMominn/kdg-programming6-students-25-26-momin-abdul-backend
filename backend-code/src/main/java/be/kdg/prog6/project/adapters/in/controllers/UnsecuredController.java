package be.kdg.prog6.project.adapters.in.controllers;

import be.kdg.prog6.project.adapters.in.response.UnsecuredMessageDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class UnsecuredController {

    @GetMapping("/unsecured")
    public UnsecuredMessageDto getUnsecured(){
        return new UnsecuredMessageDto();
    }

}

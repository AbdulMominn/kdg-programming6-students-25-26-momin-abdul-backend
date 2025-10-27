package be.kdg.prog6.project.identitymanagement.adapter.in.controller;

import be.kdg.prog6.project.identitymanagement.adapter.in.response.SecuredMessageDto;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.StandardClaimNames;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/secured")
public class SecuredController {

    @GetMapping("message")
    public SecuredMessageDto getMessage(){
        return SecuredMessageDto.builder()
                .message("I'm a secured message")
                .build();
    }


    @GetMapping("annotation")
    public SecuredMessageDto getSecuredWithPrincipal(@AuthenticationPrincipal Jwt token){
        return getInfoFromToken(token, "I got the information via an annotation");
    }


    @GetMapping("owner")
    @PreAuthorize("hasAuthority('owner')")
    public SecuredMessageDto getSecuredWithOwnerRole(@AuthenticationPrincipal Jwt token){
        return getInfoFromToken(token, "I'm an owner");
    }




    private static SecuredMessageDto getInfoFromToken(Jwt token, String message){
        return SecuredMessageDto.builder()
                .subjectid(token.getClaimAsString(StandardClaimNames.SUB))
                .firstName(token.getClaimAsString(StandardClaimNames.GIVEN_NAME))
                .lastName(token.getClaimAsString(StandardClaimNames.FAMILY_NAME))
                .email(token.getClaimAsString(StandardClaimNames.EMAIL))
                .message(message)
                .build();

    }


}

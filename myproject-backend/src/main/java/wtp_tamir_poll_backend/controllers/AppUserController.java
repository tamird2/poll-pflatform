package wtp_tamir_poll_backend.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import wtp_tamir_poll_backend.dtos.AppUserDto;
import wtp_tamir_poll_backend.dtos.CreateAppUserDto;
import wtp_tamir_poll_backend.services.AppUserService;

@RestController

public class AppUserController {

        private final AppUserService appUserService;

        @Autowired
    public AppUserController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @PostMapping("/register")
    public AppUserDto register(@RequestBody CreateAppUserDto createAppUserDTO)  {
            return appUserService.create(createAppUserDTO);
    }


}

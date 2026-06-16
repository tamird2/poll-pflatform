package wtp_tamir_poll_backend.controllers;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;
import wtp_tamir_poll_backend.dtos.AppUserDto;
import wtp_tamir_poll_backend.dtos.CreateAppUserDto;
import wtp_tamir_poll_backend.services.AppUserService;

import java.util.List;

@EnableMethodSecurity
@CrossOrigin
@RestController public class AppUserController {
    private final AppUserService userService;

    @Autowired public AppUserController(AppUserService userService) {
        this.userService = userService;
    }

    @SecurityRequirement(name = "basicAuth")
    @GetMapping(value="/users", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<AppUserDto> listUsers() {
        return userService.list();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(value = "/users", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public AppUserDto createUser(@RequestBody CreateAppUserDto createAppUser) {
        return userService.create(createAppUser);
    }

    @SecurityRequirement(name = "basicAuth")
    @GetMapping(value="/users/current", produces = MediaType.APPLICATION_JSON_VALUE)
    public AppUserDto getCurrentUser() {
        return userService.getCurrent();
    }

    @SecurityRequirement(name = "basicAuth")
    @GetMapping(value="/users/{userName}", produces = MediaType.APPLICATION_JSON_VALUE)
    public AppUserDto getUser(@PathVariable String userName) {
        return userService.get(userName);
    }

    @SecurityRequirement(name = "basicAuth")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping(value = "/users/{userName}")
    public void deleteUser(@PathVariable String userName) {
        userService.delete(userName);
    }


}

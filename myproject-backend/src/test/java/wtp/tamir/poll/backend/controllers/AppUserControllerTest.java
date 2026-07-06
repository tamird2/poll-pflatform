package wtp.tamir.poll.backend.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.server.ResponseStatusException;
import wtp.tamir.poll.backend.dtos.AppUserDto;
import wtp.tamir.poll.backend.dtos.CreateAppUserDto;

import static org.junit.jupiter.api.Assertions.*;

public class AppUserControllerTest extends ControllerTestBase {

    @Autowired
    private AppUserController appUserController;

    @BeforeEach
    @Override
    public void beforeEach() {
        super.beforeEach();
    }


    @Test
    public void testGetCurrent() {
        assertThrows(ResponseStatusException.class, () -> appUserController.getCurrentUser());

        authenticateAsUser1();
        assertEquals("u1", appUserController.getCurrentUser().name());
    }

    @Test
    public void testCreateGetDelete() {
        appUserController.createUser(new CreateAppUserDto("user4", "9876"));

        AppUserDto user = appUserController.getUser("user4");

        assertEquals("user4", user.name());

        authenticateAs("user4");
        appUserController.deleteUser("user4");

        assertThrows(ResponseStatusException.class, () -> appUserController.getUser("user4"));
    }


    @Test
    public void testUniqueName() {
        appUserController.createUser(new CreateAppUserDto("user42", "9876"));
        assertThrows(ResponseStatusException.class, () ->
                appUserController.createUser(new CreateAppUserDto("user42", "8765")));
    }


    // more.... fix***


}

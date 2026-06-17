package Controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.server.ResponseStatusException;
import wtp_tamir_poll_backend.controllers.AppUserController;
import wtp_tamir_poll_backend.dtos.AppUserDto;
import wtp_tamir_poll_backend.dtos.CreateAppUserDto;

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

        AppUserDto user = appUserController.getUser("user42");

        assertEquals("user42", user.name());

        appUserController.deleteUser("user42");

        assertThrows(ResponseStatusException.class, () -> appUserController.getUser("user42"));
    }


    @Test
    public void testUniqueName() {
        appUserController.createUser(new CreateAppUserDto("user42", "9876"));
        appUserController.createUser(new CreateAppUserDto("user42", "9876"));
        assertThrows(ResponseStatusException.class, () ->
                appUserController.createUser(new CreateAppUserDto("user42", "8765")));
    }


    // more.... fix***


}

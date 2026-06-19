package wtp.tamir.poll.backend.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import wtp.tamir.poll.backend.dtos.CreateAppUserDto;
import wtp.tamir.poll.backend.services.AppUserService;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public abstract class ControllerTestBase {


    @Autowired private AppUserService appUserService;

    private String user1Name = "u1";
    private String user2Name = "u2";
    private String password = "ignored";

    @BeforeEach
    public void beforeEach() {
        appUserService.create(new CreateAppUserDto(user1Name, password));
        appUserService.create(new CreateAppUserDto(user2Name, password));
    }

    protected void authenticateAs(String username) {
        UserDetails user = User.builder().username(username).password("ignored").roles("USER").build();
        Authentication auth = new UsernamePasswordAuthenticationToken(user, user.getPassword(), user.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(auth);
    }



protected void authenticateAsUser1() { authenticateAs(user1Name); }
    protected void authenticateAsUser2() { authenticateAs(user2Name); }

    public String getUser1Name() { return user1Name; }
    public String getUser2Name() { return user2Name; }

}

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
import wtp_tamir_poll_backend.dtos.CreateAppUserDto;
import wtp_tamir_poll_backend.services.AppUserService;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public abstract class ControllerTestBase {

    protected static final String USER = "USER";

    @Autowired private AppUserService appUserService;

    @BeforeEach
    public void beforeEach() {
        appUserService.create(new CreateAppUserDto("u1", "ignored"));
        appUserService.create(new CreateAppUserDto("u2", "ignored"));
    }

    protected void authenticateAs(String username) {
        UserDetails user = User.builder().username(username).password("ignored").build();
        Authentication auth = new UsernamePasswordAuthenticationToken(user, user.getPassword(), user.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(auth);
    }

    protected void authenticateAsUser1() { authenticateAs("u1"); }
    protected void authenticateAsUser2() { authenticateAs("u2"); }

}
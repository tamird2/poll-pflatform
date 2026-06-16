
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.server.ResponseStatusException;
import wtp_tamir_poll_backend.controllers.AppUserController;
import wtp_tamir_poll_backend.controllers.PollController;

import static org.junit.jupiter.api.Assertions.*;

public class PollControllerTest extends ControllerTestBase {
    @Autowired private PollController pollController;
    @Autowired private AppUserController appUserController;
     // to be completed.....
    private long pollId;
    private long dishId1;
    private final String day1 = "2026-03-26";
    private long dishId2;
    private final String day2 = "2026-03-27";
    private long dishId3;

    @BeforeEach
    @Override
    public void beforeEach() {
        super.beforeEach();
    }

}
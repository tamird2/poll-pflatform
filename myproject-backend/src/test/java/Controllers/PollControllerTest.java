package Controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import wtp_tamir_poll_backend.PollStatus;
import wtp_tamir_poll_backend.QuestionType;
import wtp_tamir_poll_backend.controllers.AppUserController;
import wtp_tamir_poll_backend.controllers.PollController;
import wtp_tamir_poll_backend.dtos.*;
import wtp_tamir_poll_backend.entities.Poll;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PollControllerTest extends ControllerTestBase {
    @Autowired private PollController pollController;
    @Autowired private AppUserController appUserController;


    PollDto pollDto;

    private String title = "Poll Title";
    private String description = "Poll Description";
    private LocalDate dueDate = LocalDate.now().plusDays(100);
    private String questionString = "Question String";
    private QuestionType questionType = QuestionType.STRING_QUESTION;
    private boolean anonymous = false;

    @BeforeEach
    @Override
    public void beforeEach() {
        super.beforeEach();
        authenticateAsUser1();
        pollDto = pollController.createPoll(new CreatePollDto(
                title,
                description,
                dueDate,
                List.of(new CreateQuestionDto(questionString, questionType)),
                anonymous
        ));
    }

    // ***happy path:

    // create poll

    @Test
    public void testCreatePoll() {

        assertEquals(title, pollDto.title());
        assertEquals(description, pollDto.description());
        assertEquals(dueDate, pollDto.dueDate());
        assertEquals(1, pollDto.questionCount());
        assertFalse(pollDto.anonymous());
        assertEquals(getUser1Name(), pollDto.creatorName());
        assertEquals(1, pollDto.questions().size());
        assertEquals(questionString, pollDto.questions().get(0).questionString());
        assertEquals(QuestionType.STRING_QUESTION, pollDto.questions().get(0).questionType());

        // id maybe fix***
    }

        // edit poll

    @Test
    public void testEditPoll() {
        PollDto updatedDto = pollController.updatePoll(pollDto.id(), new UpdatePollDto("title updated", "updated", LocalDate.now().plusDays(200)));
        assertEquals("title updated", updatedDto.title());
        assertEquals("updated", updatedDto.description());
        assertEquals(LocalDate.now().plusDays(200), updatedDto.dueDate());
    }

        // participate, maybe needs to be isolated case fix***
        @Test
        public void testParticipate() {
            pollController.inviteToPoll(pollDto.id(), new InviteDto(List.of(getUser2Name())));
            authenticateAsUser2();
            pollController.participate(pollDto.id(),
                    new CreateParticipationDto(pollDto.id(),
                            List.of(new CreateAnswerDto(
                                    pollDto.questions().get(0).questionId(),
                                    "my answer",
                                    0,
                                    false,
                                    null
                            ))
                    )
            );

            authenticateAsUser1();
            pollController.finishPoll(pollDto.id());
            PollResultsDto results = pollController.results(pollDto.id());

            assertEquals(1, results.participantAnswers().size());
            assertEquals("my answer", results.participantAnswers().get(0).answers().get(0).stringAnswer());
            assertEquals(0, results.participantAnswers().get(0).answers().get(0).intAnswer());
            assertFalse(results.participantAnswers().get(0).answers().get(0).boolAnswer());
            assertNull(results.participantAnswers().get(0).answers().get(0).dateAnswer());
        }

        // invite

    @Test
    public void testInvite() {
        pollController.inviteToPoll(pollDto.id(), new InviteDto(List.of(getUser2Name())));
        authenticateAsUser2();
        List<PollDto> invitedPolls = pollController.listInvited();
        assertEquals(1, invitedPolls.size());
        assertEquals(pollDto.id(), invitedPolls.get(0).id());
    }


    // finish poll

    @Test
    public void testFinishPoll() {
        PollDto finished = pollController.finishPoll(pollDto.id());
        assertEquals(PollStatus.FINISHED, finished.status());
    }

        // delete poll

    @Test // I dont know if this works fix***
    public void testDeletePoll() {
        pollController.deletePoll(pollDto.id());
        assertThrows(ResponseStatusException.class, () ->
                pollController.getPoll(pollDto.id()));
    }



        // ***bad path:

        // creation:

        // non unique name
        @Test
        public void testNonUniquePollTitle() {
            assertThrows(ResponseStatusException.class, () ->
                    pollController.createPoll(new CreatePollDto(
                            title, description, dueDate,
                            List.of(new CreateQuestionDto(questionString, questionType)),
                            false
                    ))
            );
        }

        // date not valid
        @Test
        public void testDateNotValid() {
            assertThrows(ResponseStatusException.class, () ->
                    pollController.createPoll(new CreatePollDto(
                            title, description, LocalDate.now().minusDays(1),
                            List.of(new CreateQuestionDto(questionString, questionType)),
                            anonymous)));
        }

            // invited user dosent exist

    @Test
    public void testInviteUserNotFound() {
       assertThrows(ResponseStatusException.class, () ->
                pollController.inviteToPoll(pollDto.id(), new InviteDto(List.of("not a user"))));
    }

        // not the owner for delete or edit
        @Test
        public void testNotOwnerDelete() {
            authenticateAsUser2();
            assertThrows(ResponseStatusException.class, () ->
                    pollController.deletePoll(pollDto.id()));
        }

    @Test
    public void testNotOwnerEdit() {
        authenticateAsUser2();
        assertThrows(ResponseStatusException.class, () ->
                pollController.updatePoll(pollDto.id(), new UpdatePollDto("new title", "new desc", dueDate)));
    }

        // user already invited
        @Test
        public void testUserAlreadyInvited() {
            pollController.inviteToPoll(pollDto.id(), new InviteDto(List.of(getUser2Name())));
            assertThrows(ResponseStatusException.class, () ->
                    pollController.inviteToPoll(pollDto.id(), new InviteDto(List.of(getUser2Name()))));
        }

        // already participated
        @Test
        public void testAlreadyParticipated() {
            pollController.inviteToPoll(pollDto.id(), new InviteDto(List.of(getUser2Name())));
            authenticateAsUser2();
            pollController.participate(pollDto.id(),
                    new CreateParticipationDto(pollDto.id(),
                            List.of(new CreateAnswerDto(
                                    pollDto.questions().get(0).questionId(),
                                    "my answer", 0, false, null
                            ))
                    )
            );
            assertThrows(ResponseStatusException.class, () ->
                    pollController.participate(pollDto.id(),
                            new CreateParticipationDto(pollDto.id(),
                                    List.of(new CreateAnswerDto(
                                            pollDto.questions().get(0).questionId(),
                                            "my answer", 0, false, null
                                    ))
                            )
                    )
            );
        }

        // poll already finished
        @Test
        public void testPollAlreadyFinished() {
            pollController.inviteToPoll(pollDto.id(), new InviteDto(List.of(getUser2Name())));
            pollController.finishPoll(pollDto.id());
            authenticateAsUser2();
            assertThrows(ResponseStatusException.class, () ->
                    pollController.participate(pollDto.id(),
                            new CreateParticipationDto(pollDto.id(),
                                    List.of(new CreateAnswerDto(
                                            pollDto.questions().get(0).questionId(),
                                            "my answer", 0, false, null
                                    ))
                            )
                    )
            );
        }

        // cant invite owner

    @Test
    public void testCantInviteOwner() {
        assertThrows(ResponseStatusException.class, () ->
                pollController.inviteToPoll(pollDto.id(), new InviteDto(List.of(getUser1Name()))));
    }




}
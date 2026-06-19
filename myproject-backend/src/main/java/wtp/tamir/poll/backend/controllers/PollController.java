package wtp.tamir.poll.backend.controllers;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import wtp.tamir.poll.backend.dtos.*;
import wtp.tamir.poll.backend.dtos.*;
import wtp.tamir.poll.backend.services.ParticipationService;
import wtp.tamir.poll.backend.services.PollService;

import java.util.List;

@RestController
public class PollController {
    private final PollService pollService;
    private final ParticipationService participationService;

    @Autowired
    public PollController(PollService pollService, ParticipationService participationService) {
        this.pollService = pollService;
        this.participationService = participationService;
    }

    @SecurityRequirement(name = "basicAuth")
    @GetMapping(value = "/polls", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PollDto> listInvited() {
        return pollService.listInvited();
    }

    @SecurityRequirement(name = "basicAuth")
    @GetMapping(value = "/polls/created", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PollDto> listCreated() {
        return pollService.listCreated();
    }

    @SecurityRequirement(name = "basicAuth")
    @GetMapping(value = "/polls/{pollId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public PollDto getPoll(@PathVariable long pollId) {
        return pollService.get(pollId);
    }



    @SecurityRequirement(name = "basicAuth")
    @GetMapping(value = "/polls/{pollId}/results", produces = MediaType.APPLICATION_JSON_VALUE)
    public PollResultsDto results(@PathVariable long pollId) {
        return pollService.results(pollId);
    }

    @SecurityRequirement(name = "basicAuth")
    @GetMapping(value = "/polls/{pollId}/aggregate", produces = MediaType.APPLICATION_JSON_VALUE)
    public PollAggregateDto aggregate(@PathVariable long pollId) {
        return pollService.aggregate(pollId);
    }


    @SecurityRequirement(name = "basicAuth")
    @PostMapping(value = "/polls/{pollId}/participate", produces = MediaType.APPLICATION_JSON_VALUE)
    public ParticipationDto participate(@PathVariable long pollId, @RequestBody CreateParticipationDto dto) {
        return participationService.create(pollId, dto);
    }



    @SecurityRequirement(name = "basicAuth")
    @PostMapping(value = "/polls", produces = MediaType.APPLICATION_JSON_VALUE)
    public PollDto createPoll(@RequestBody CreatePollDto createPollDto) {
        return pollService.create(createPollDto);
    }

    @SecurityRequirement(name = "basicAuth")
    @PutMapping(value = "/polls/{pollId}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public PollDto updatePoll(@PathVariable long pollId, @RequestBody UpdatePollDto updatePollDto) {
        return pollService.update(pollId, updatePollDto);
    }

    @SecurityRequirement(name = "basicAuth")
    @DeleteMapping(value = "/polls/{pollId}")
    public void deletePoll(@PathVariable long pollId) {
        pollService.delete(pollId);
    }

    @SecurityRequirement(name = "basicAuth")
    @PostMapping(value = "/polls/{pollId}/invite", produces = MediaType.APPLICATION_JSON_VALUE)
    public PollDto inviteToPoll(@PathVariable long pollId, @RequestBody InviteDto inviteDto) {
        return pollService.invite(pollId, inviteDto);
    }

    @SecurityRequirement(name = "basicAuth")
    @PostMapping(value = "/polls/{pollId}/finish", produces = MediaType.APPLICATION_JSON_VALUE)
    public PollDto finishPoll(@PathVariable long pollId) {
        return pollService.finish(pollId);
    }
}




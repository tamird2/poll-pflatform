package wtp_tamir_poll_backend.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import wtp_tamir_poll_backend.dtos.*;
import wtp_tamir_poll_backend.services.PollService;

@RestController
public class PollController {
    private final PollService pollService;

    @Autowired
    public PollController(PollService pollService)
    {
        this.pollService = pollService;
    }

    @PostMapping(value = "/polls", produces = MediaType.APPLICATION_JSON_VALUE)
    public PollDto createPoll(@RequestBody CreatePollDto createPollDto)  {
        return pollService.create(createPollDto);
    }

    @PutMapping(value = "polls/{pollId}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public PollDto updatePoll(@PathVariable long pollId, @RequestBody UpdatePollDto updatePollDto) {
        return pollService.update(pollId, updatePollDto);
    }

    @DeleteMapping("polls/{pollId}")
    public void deletePoll(@PathVariable long pollId) {
        pollService.delete(pollId);
    }

    @PostMapping("polls/{pollId}/invite")
    public PollDto inviteToPoll(@PathVariable long pollId, @RequestBody InviteDto inviteDto) {
        return pollService.invite(pollId, inviteDto);
    }

    @PostMapping("polls/{pollId}/finish")
    public PollDto finishPoll(@PathVariable long pollId) {
        return pollService.finish(pollId);
    }



}




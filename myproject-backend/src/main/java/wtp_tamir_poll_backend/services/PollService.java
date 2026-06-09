package wtp_tamir_poll_backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import wtp_tamir_poll_backend.ClientErrors;
import wtp_tamir_poll_backend.PollStatus;
import wtp_tamir_poll_backend.dtos.*;
import wtp_tamir_poll_backend.entities.AppUser;
import wtp_tamir_poll_backend.entities.Poll;
import wtp_tamir_poll_backend.entities.Question;
import wtp_tamir_poll_backend.repositories.AppUserRepository;
import wtp_tamir_poll_backend.repositories.PollRepository;
import wtp_tamir_poll_backend.repositories.QuestionRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Service
public class PollService {
    private final AppUserRepository appUserRepo;
    private final QuestionRepository questionRepo;
    private final PollRepository pollRepo;
    private final QuestionService questionService;
    private final AppUserService appUserService;


    @Autowired
        public PollService (PollRepository pollRepo, QuestionRepository questionRepo, AppUserService appUserService, AppUserRepository appUserRepo, QuestionService questionService) {
            this.appUserRepo = appUserRepo;
            this.questionRepo = questionRepo;
            this.appUserService = appUserService;
            this.pollRepo = pollRepo;
            this.questionService = questionService;
    }

    private Poll toEntity(CreatePollDto createPollDto) { // ai
        Poll poll = new Poll(createPollDto.title(), createPollDto.description(), createPollDto.dueDate(), appUserService.getCurrentUserEntity(), new ArrayList<>());
        for (CreateQuestionDto questionDto : createPollDto.questions()) {
            Question q = questionService.toEntity(questionDto);
            q.setPoll(poll);           // <-- set the poll reference
            poll.getQuestions().add(q); // <-- add to poll's list
        }
        return poll;
    }

    private PollDto toDto(Poll poll) {
        return new PollDto(poll.getPollId());
    }

    @Transactional
    public void delete(long pollId) {
        if (!pollRepo.existsById(pollId)) {
            throw ClientErrors.pollNotFound(pollId);
        }
        pollRepo.deleteById(pollId);
    }

    // needs fixing
    public List<PollDto> listInvited() {
        return StreamSupport.stream(pollRepo.findAll().spliterator(), false).map(this::toDto).toList();
    }

    // get poll by id

    // POST /polls/{pollId}/participate

    //GET /polls/{pollId}/results

    // GET /polls/{pollId}/aggregate — view aggregate results (creator only, finished poll)

    

    public PollDto create(CreatePollDto createPollDto) {
        Poll poll = toEntity(createPollDto);
        System.out.println("Creating poll with title: " + poll.getTitle());

        try {
            pollRepo.save(poll);
        } catch (DataIntegrityViolationException e) {
            throw ClientErrors.pollTitleTaken(poll.getTitle());
        }
        return toDto(poll);
    }


    @Transactional
    public PollDto update(long pollId, UpdatePollDto updatePollDto) {

            Poll poll = pollRepo.findByPollId(pollId).orElseThrow(() -> ClientErrors.pollNotFound(pollId));
            poll.setTitle(updatePollDto.title());
            poll.setDescription(updatePollDto.description());
            poll.setDueDate(updatePollDto.dueDate());
            return toDto(poll);

    }

    @Transactional
    public PollDto invite(long pollId, InviteDto inviteDto) {

        Poll poll = pollRepo.findByPollId(pollId).orElseThrow(() -> ClientErrors.pollNotFound(pollId));
        for (AppUserDto appUserDto : inviteDto.invitedUsers()){
            long userId = appUserDto.id();
            AppUser appUser = appUserRepo.findById(userId).orElseThrow(() -> ClientErrors.userNotFound("poll service last"));
            if(appUser.getUserId() == poll.getCreator().getUserId()){
                throw ClientErrors.cantInviteOwner(appUser.getUserName());
            }
            else{
                poll.addInvitedUser(appUser);
            }

        }
        return toDto(poll);
    }

    @Transactional
    public PollDto finish(long pollId) {
        Poll poll = pollRepo.findById(pollId).orElseThrow(() -> ClientErrors.pollNotFound(pollId));
        if(poll.getCreator().getUserId() == appUserService.getCurrentUserEntity().getUserId()){
            poll.setStatus(PollStatus.FINISHED);
        }
        else{
            throw ClientErrors.notOwner();
        }
        return toDto(poll);
    }

}
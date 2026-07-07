package wtp.tamir.poll.backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import wtp.tamir.poll.backend.ClientErrors;
import wtp.tamir.poll.backend.PollStatus;
import wtp.tamir.poll.backend.dtos.*;
import wtp.tamir.poll.backend.entities.*;
import wtp.tamir.poll.backend.repositories.AppUserRepository;
import wtp.tamir.poll.backend.repositories.PollRepository;
import wtp.tamir.poll.backend.repositories.QuestionRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class PollService {
    private final AppUserRepository appUserRepo;
    private final QuestionRepository questionRepo;
    private final PollRepository pollRepo;
    private final QuestionService questionService;
    private final AppUserService appUserService;
    private final ParticipationService participationService;


    @Autowired
        public PollService (PollRepository pollRepo, QuestionRepository questionRepo, AppUserService appUserService, AppUserRepository appUserRepo, QuestionService questionService, ParticipationService participationService) {
            this.appUserRepo = appUserRepo;
            this.questionRepo = questionRepo;
            this.appUserService = appUserService;
            this.pollRepo = pollRepo;
            this.questionService = questionService;
        this.participationService = participationService;
    }

    private Poll toEntity(CreatePollDto createPollDto) {
        Poll poll = new Poll(createPollDto.title(), createPollDto.description(), createPollDto.dueDate(), appUserService.getCurrentUserEntity(), new ArrayList<>());
        poll.setAnonymous(createPollDto.anonymous());

        for (CreateQuestionDto questionDto : createPollDto.questions()) {
            Question q = questionService.toEntity(questionDto);
            q.setPoll(poll);
            poll.getQuestions().add(q);
        }
        return poll;
    }

    private PollDto toDto(Poll poll) {
        return new PollDto(
                poll.getPollId(),
                poll.getTitle(),
                poll.getDescription(),
                poll.getDueDate(),
                poll.getStatus(),
                poll.getQuestions().size(),
                poll.isAnonymous(),
                poll.getCreator().getUserName(),
                poll.getQuestions().stream()
                        .map(q -> new QuestionDto(q.getQuestionId(), q.getQuestionString(), q.getQuestionType()))
                        .toList()
        );
    }

    @Transactional
    public void delete(long pollId) {
        Poll poll = pollRepo.findByPollId(pollId).orElseThrow(() -> ClientErrors.pollNotFound(pollId));
        if (Long.compare(poll.getCreator().getUserId(), appUserService.getCurrentUserEntity().getUserId()) != 0) {
            throw ClientErrors.notOwner();
        }
        pollRepo.deleteById(pollId);
    }



    @Transactional
    public List<PollDto> listInvited() {
        AppUser currentUser = appUserService.getCurrentUserEntity();
        return pollRepo.findByInvitedUsersContainingOrderByDueDateDesc(currentUser)
                .stream()
                .filter(poll -> !participationService.hasParticipated(poll, currentUser))
                .map(this::toDto)
                .toList();
    }


    @Transactional
    public PollDto get(long pollId) {
        return pollRepo.findByPollId(pollId)
                .map(this::toDto)
                .orElseThrow(() -> ClientErrors.pollNotFound(pollId));
    }


    public List<ParticipationDto> viewParticipations(long pollId) {
        Poll poll = pollRepo.findById(pollId).orElseThrow(() -> ClientErrors.pollNotFound(pollId));
        List<Participation> participations = poll.getParticipations();
        ArrayList<ParticipationDto> participationDtos = new ArrayList<>();
        for (Participation participation : participations) {
            participationDtos.add(participationService.toDto(participation));
        }
        return participationDtos;
    }





    public PollDto create(CreatePollDto createPollDto) {
        if (createPollDto.questions() == null || createPollDto.questions().isEmpty()) {
            throw ClientErrors.pollNeedsQuestions();
        }

        Poll poll = toEntity(createPollDto);
        if (poll.getDueDate() == null) {
            throw ClientErrors.emptyDueDate();
        }
        if (poll.getDueDate().isBefore(LocalDate.now())) {
            throw ClientErrors.dateAlreadyEnded();
        }

        if(poll.getTitle() == null||poll.getTitle().isEmpty()) {
            throw ClientErrors.pollTitleEmpty();
        }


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
            if (Long.compare(poll.getCreator().getUserId(), appUserService.getCurrentUserEntity().getUserId()) != 0) {
                throw ClientErrors.notOwner();
            }

            if (updatePollDto.title() == null || updatePollDto.title().isEmpty()) {
                throw ClientErrors.pollTitleEmpty();
            }
            if (updatePollDto.dueDate() == null) {
                throw ClientErrors.emptyDueDate();
            }
            if (updatePollDto.dueDate().isBefore(LocalDate.now())) {
                throw ClientErrors.dateAlreadyEnded();
            }

            pollRepo.findByTitle(updatePollDto.title())
                    .filter(existing -> !existing.getPollId().equals(pollId))
                    .ifPresent(existing -> { throw ClientErrors.pollTitleTaken(updatePollDto.title()); });

            poll.setTitle(updatePollDto.title());
            poll.setDescription(updatePollDto.description());
            poll.setDueDate(updatePollDto.dueDate());
            return toDto(poll);

    }

    @Transactional
    public PollDto invite(long pollId, InviteDto inviteDto) {

        Poll poll = pollRepo.findByPollId(pollId).orElseThrow(() -> ClientErrors.pollNotFound(pollId));
        if (Long.compare(poll.getCreator().getUserId(), appUserService.getCurrentUserEntity().getUserId()) != 0) {
            throw ClientErrors.notOwner();
        }

        if (inviteDto.userNames() == null || inviteDto.userNames().isEmpty()) {
            throw ClientErrors.noInviteesProvided();
        }

        for (String userName : inviteDto.userNames()) {
            AppUser appUser = appUserRepo.findByUserName(userName).orElseThrow(() -> ClientErrors.userNotFound(userName));

            if (Long.compare(appUser.getUserId(), poll.getCreator().getUserId()) == 0) {
                throw ClientErrors.cantInviteOwner(appUser.getUserName());
            }

            boolean alreadyInvited = poll.getInvitedUsers().stream()
                    .anyMatch(u -> u.getUserId() == appUser.getUserId());
            if (alreadyInvited) {
                throw ClientErrors.userAlreadyInvited(appUser.getUserName());
            }

            poll.addInvitedUser(appUser);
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

    @Transactional
    public PollResultsDto results(long pollId) {
        Poll poll = pollRepo.findByPollId(pollId).orElseThrow(() -> ClientErrors.pollNotFound(pollId));
        AppUser currentUser = appUserService.getCurrentUserEntity();

        if (Long.compare(poll.getCreator().getUserId(), currentUser.getUserId()) != 0) {
            throw ClientErrors.notOwner();
        }
        if (poll.getStatus() != PollStatus.FINISHED) {
            throw ClientErrors.pollNotFinished();
        }

        List<ParticipantAnswersDto> participantAnswers = new ArrayList<>();
        for (Participation p : poll.getParticipations()) {
            String participantName = poll.isAnonymous() ? "Anonymous" : p.getParticipator().getUserName();
            List<AnswerDto> answerDtos = p.getAnswers().stream()
                    .map(a -> new AnswerDto(a.getAnswerId(), a.getQuestion().getQuestionId(), a.getStringAnswer(), a.getIntAnswer(), a.isBoolAnswer(), a.getDateAnswer()))
                    .toList();
            participantAnswers.add(new ParticipantAnswersDto(participantName, answerDtos));
        }
        return new PollResultsDto(pollId, participantAnswers);
    }

    @Transactional
    public PollAggregateDto aggregate(long pollId) {
        Poll poll = pollRepo.findByPollId(pollId).orElseThrow(() -> ClientErrors.pollNotFound(pollId));
        AppUser currentUser = appUserService.getCurrentUserEntity();

        if (Long.compare(poll.getCreator().getUserId(), currentUser.getUserId()) != 0) {
            throw ClientErrors.notOwner();
        }
        if (poll.getStatus() != PollStatus.FINISHED) {
            throw ClientErrors.pollNotFinished();
        }

        List<QuestionAggregateDto> questionResults = new ArrayList<>();
        for (Question q : poll.getQuestions()) {
            List<Answer> answers = poll.getParticipations().stream()
                    .flatMap(p -> p.getAnswers().stream())
                    .filter(a -> a.getQuestion().getQuestionId() == q.getQuestionId())
                    .toList();

            long yesCount = answers.stream().filter(Answer::isBoolAnswer).count();
            long noCount = answers.size() - yesCount;
            double average = answers.stream().mapToInt(Answer::getIntAnswer).average().orElse(0);
            double avgLength = answers.stream().mapToInt(a -> a.getStringAnswer() != null ? a.getStringAnswer().length() : 0).average().orElse(0);
            // fix, count dates?

            questionResults.add(new QuestionAggregateDto(q.getQuestionId(), q.getQuestionString(), q.getQuestionType(), yesCount, noCount, average, avgLength));
        }
        return new PollAggregateDto(pollId, questionResults);
    }

    @Transactional
    public List<PollDto> listCreated() {
        AppUser currentUser = appUserService.getCurrentUserEntity();
        return pollRepo.findByCreator(currentUser)
                .stream()
                .map(this::toDto)
                .toList();
    }


}
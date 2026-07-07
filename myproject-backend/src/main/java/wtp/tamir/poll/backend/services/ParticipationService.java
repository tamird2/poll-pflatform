package wtp.tamir.poll.backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import wtp.tamir.poll.backend.ClientErrors;
import wtp.tamir.poll.backend.PollStatus;
import wtp.tamir.poll.backend.QuestionType;
import wtp.tamir.poll.backend.dtos.CreateParticipationDto;
import wtp.tamir.poll.backend.dtos.ParticipationDto;
import wtp.tamir.poll.backend.entities.AppUser;
import wtp.tamir.poll.backend.entities.Poll;
import wtp.tamir.poll.backend.repositories.AnswerRepository;
import wtp.tamir.poll.backend.repositories.PollRepository;
import wtp.tamir.poll.backend.repositories.QuestionRepository;
import wtp.tamir.poll.backend.dtos.*;
import wtp.tamir.poll.backend.entities.*;
import wtp.tamir.poll.backend.entities.Participation;
import wtp.tamir.poll.backend.repositories.ParticipationRepository;

@Service public class ParticipationService {

    private final ParticipationRepository participationRepo;
    private final PollRepository pollRepo;
    private final AppUserService appUserService;
    private final AnswerRepository answerRepo;
    private final QuestionRepository questionRepo;

    @Autowired
    public ParticipationService(PollRepository pollRepo, ParticipationRepository participationRepo, AppUserService appUserService, AnswerRepository answerRepo, QuestionRepository questionRepo) {
        this.participationRepo = participationRepo;
        this.pollRepo = pollRepo;
        this.appUserService = appUserService;
        this.answerRepo = answerRepo;
        this.questionRepo = questionRepo;
    }

    @Transactional
    public ParticipationDto create(long pollId, CreateParticipationDto createParticipationDto) {
        Poll poll = pollRepo.findById(pollId).orElseThrow(() -> ClientErrors.pollNotFound(pollId));

        AppUser currentUser = appUserService.getCurrentUserEntity();

        boolean isInvited = poll.getInvitedUsers().stream()
                .anyMatch(u -> u.getUserId() == currentUser.getUserId());
        if (!isInvited) {
            throw ClientErrors.userNotInvited(currentUser.getUserName());
        }
        if (poll.getStatus() == PollStatus.FINISHED) {
            throw ClientErrors.pollAlreadyFinished();
        }


        if (participationRepo.existsByPollAndParticipator(poll, currentUser)) {
            throw ClientErrors.alreadyParticipated();
        }

        if (createParticipationDto.answers() == null || createParticipationDto.answers().isEmpty()) {
            throw ClientErrors.missingAnswers();
        }

        for (Question question : poll.getQuestions()) {
            boolean answered = createParticipationDto.answers().stream()
                    .anyMatch(a -> a.questionId() == question.getQuestionId());
            if (!answered) {
                throw ClientErrors.missingAnswers();
            }
        }

        for (CreateAnswerDto createAnswerDto : createParticipationDto.answers()) {
            Question question = questionRepo.findById(createAnswerDto.questionId())
                    .orElseThrow(() -> ClientErrors.questionNotFound(createAnswerDto.questionId()));
            if (question.getQuestionType() == QuestionType.INT_QUESTION
                    && (createAnswerDto.intAnswer() < 1 || createAnswerDto.intAnswer() > 5)) {
                throw ClientErrors.invalidScaleValue();
            }
        }

        Participation participation = new Participation(poll, currentUser);
        participationRepo.save(participation);

        for (CreateAnswerDto createAnswerDto : createParticipationDto.answers()) {
            Question question = questionRepo.findById(createAnswerDto.questionId())
                    .orElseThrow(() -> ClientErrors.questionNotFound(createAnswerDto.questionId()));

            Answer answer = new Answer(createAnswerDto.stringAnswer(), createAnswerDto.intAnswer(), createAnswerDto.boolAnswer(), createAnswerDto.dateAnswer());
            answer.setQuestion(question);
            answer.setAppUser(currentUser);
            answer.setParticipation(participation);
            answerRepo.save(answer);
        }

        return toDto(participation);
    }

    private Participation toEntity(long pollId, CreateParticipationDto dto) {
        AppUser currentUser = appUserService.getCurrentUserEntity();
        Poll poll = pollRepo.findByPollId(pollId)
                .orElseThrow(() -> ClientErrors.pollNotFound(pollId));
        return new Participation(poll, currentUser);
    }

    public ParticipationDto toDto(Participation Participation) {
        return new ParticipationDto(Participation.getParticipationId());
    }

    public boolean hasParticipated(Poll poll, AppUser user) {
        return participationRepo.existsByPollAndParticipator(poll, user);
    }



}
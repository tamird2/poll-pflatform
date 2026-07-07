package wtp.tamir.poll.backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wtp.tamir.poll.backend.ClientErrors;
import wtp.tamir.poll.backend.dtos.CreateAnswerDto;
import wtp.tamir.poll.backend.entities.Answer;
import wtp.tamir.poll.backend.entities.Participation;
import wtp.tamir.poll.backend.entities.Question;
import wtp.tamir.poll.backend.repositories.AnswerRepository;
import wtp.tamir.poll.backend.repositories.ParticipationRepository;
import wtp.tamir.poll.backend.repositories.PollRepository;
import wtp.tamir.poll.backend.repositories.QuestionRepository;

import java.time.LocalDate;

@Service
public class AnswerService {
    private final AnswerRepository answerRepo;
    private final PollRepository pollRepo;
    private final ParticipationRepository participationRepo;
    private final QuestionRepository questionRepo;
    private final AppUserService appUserService;


    @Autowired
    public AnswerService(AnswerRepository answerRepo, PollRepository pollRepo, ParticipationRepository participationRepo, QuestionRepository questionRepo, AppUserService appUserService) {
        this.answerRepo = answerRepo;
        this.pollRepo = pollRepo;
        this.participationRepo = participationRepo;
        this.questionRepo = questionRepo;
        this.appUserService = appUserService;
    }


    protected Answer toEntity(CreateAnswerDto createAnswerDto) {
        return new Answer(createAnswerDto.stringAnswer(), createAnswerDto.intAnswer(), createAnswerDto.boolAnswer(), createAnswerDto.dateAnswer());
    }

    private AnswerDto toDto(Answer answer) {
        return new AnswerDto(answer.getAnswerId(), answer.getQuestion().getQuestionId(), answer.getStringAnswer()
                            , answer.getIntAnswer(), answer.getBoolAnswer(), answer.getDateAnswer());
    }

    public record AnswerDto(long answerId, long questionId,
                            String stringAnswer, int intAnswer, boolean boolAnswer,
                            LocalDate dateAnswer) {}



    public AnswerDto create(CreateAnswerDto createAnswerDto,long participationId) {
        Answer answer = toEntity(createAnswerDto);

        Participation participation = participationRepo.findById(participationId)
                .orElseThrow(() -> ClientErrors.participationNotFound(participationId));
        Question question = questionRepo.findById(createAnswerDto.questionId())
                .orElseThrow(() -> ClientErrors.questionNotFound(createAnswerDto.questionId()));

        answer.setParticipation(participation);
        answer.setQuestion(question);
        answer.setAppUser(appUserService.getCurrentUserEntity());
        answerRepo.save(answer);

        return toDto(answer);
    }


}
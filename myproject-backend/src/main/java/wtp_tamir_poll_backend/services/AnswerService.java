package wtp_tamir_poll_backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import wtp_tamir_poll_backend.ClientErrors;
import wtp_tamir_poll_backend.dtos.*;
import wtp_tamir_poll_backend.entities.*;
import wtp_tamir_poll_backend.repositories.AppUserRepository;
import wtp_tamir_poll_backend.repositories.ParticipationRepository;
import wtp_tamir_poll_backend.repositories.PollRepository;
import wtp_tamir_poll_backend.repositories.AnswerRepository;

import java.time.LocalDate;
import java.util.Optional;


@Service
public class AnswerService {
    private final AnswerRepository answerRepo;
    private final PollRepository pollRepo;
    private final ParticipationRepository participationRepo;


    @Autowired
    public AnswerService(AnswerRepository answerRepo, PollRepository pollRepo, ParticipationRepository participationRepo) {
        this.answerRepo = answerRepo;
        this.pollRepo = pollRepo;
        this.participationRepo = participationRepo;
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
    @Transactional
    public void delete(long AnswerId) {
        if (!answerRepo.existsById(AnswerId)) {
            throw ClientErrors.answerNotFound(AnswerId);
        }
        answerRepo.deleteById(AnswerId);
    }

    public AnswerDto create(CreateAnswerDto createAnswerDto,long participationId) {
        Answer answer = toEntity(createAnswerDto);


                Participation participation = participationRepo.findById(participationId)
                        .orElseThrow(() -> ClientErrors.participationNotFound(participationId));

                answerRepo.save(answer);



        return toDto(answer);
    }


}
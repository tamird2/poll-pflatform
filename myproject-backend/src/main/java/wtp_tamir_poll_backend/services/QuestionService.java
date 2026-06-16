package wtp_tamir_poll_backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import wtp_tamir_poll_backend.ClientErrors;
import wtp_tamir_poll_backend.dtos.*;
import wtp_tamir_poll_backend.entities.AppUser;
import wtp_tamir_poll_backend.entities.Poll;
import wtp_tamir_poll_backend.entities.Question;
import wtp_tamir_poll_backend.repositories.AppUserRepository;
import wtp_tamir_poll_backend.repositories.PollRepository;
import wtp_tamir_poll_backend.repositories.QuestionRepository;
import wtp_tamir_poll_backend.QuestionType;

import java.util.Optional;


@Service
public class QuestionService {
    private final QuestionRepository questionRepo;
    private final PollRepository pollRepo;


    @Autowired
public QuestionService(QuestionRepository questionRepo, PollRepository pollRepo) {
    this.questionRepo = questionRepo;
    this.pollRepo = pollRepo;
}


    protected Question toEntity(CreateQuestionDto createQuestionDto) {
        return new Question(createQuestionDto.questionString(), createQuestionDto.questionType());
    }

    private QuestionDto toDto(Question question) {
        return new QuestionDto(question.getQuestionId(), question.getQuestionString(), question.getQuestionType());
    }


}
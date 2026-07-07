package wtp.tamir.poll.backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wtp.tamir.poll.backend.ClientErrors;
import wtp.tamir.poll.backend.dtos.CreateQuestionDto;
import wtp.tamir.poll.backend.dtos.QuestionDto;
import wtp.tamir.poll.backend.dtos.*;
import wtp.tamir.poll.backend.entities.Question;
import wtp.tamir.poll.backend.repositories.PollRepository;
import wtp.tamir.poll.backend.repositories.QuestionRepository;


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
        if (createQuestionDto.questionString() == null || createQuestionDto.questionString().isBlank()) {
            throw ClientErrors.questionTextEmpty();
        }
        if (createQuestionDto.questionType() == null) {
            throw ClientErrors.questionTypeRequired();
        }
        return new Question(createQuestionDto.questionString(), createQuestionDto.questionType());
    }

    private QuestionDto toDto(Question question) {
        return new QuestionDto(question.getQuestionId(), question.getQuestionString(), question.getQuestionType());
    }


}
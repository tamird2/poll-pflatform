package wtp.tamir.poll.backend.entities;

import jakarta.persistence.*;
import wtp.tamir.poll.backend.QuestionType;

@Entity

public class Question {

    @Id @GeneratedValue private Long questionId;

    private String questionString;
    private QuestionType questionType;

    @ManyToOne
    @JoinColumn(name = "pole_id")
    private Poll poll;





    public Question() {
    }

    public Question(String questionString, QuestionType questionType) {
        this.questionString = questionString;
        this.questionType = questionType;
    }



    public long getQuestionId() {
        return questionId;
    }

    public void setPoll(Poll poll) {
        this.poll = poll;
    }

    public QuestionType getQuestionType() { return questionType; }
    public String getQuestionString() { return questionString; }

}

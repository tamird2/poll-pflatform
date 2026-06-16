package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;
import wtp_tamir_poll_backend.QuestionType;

@Entity

public class Question {

    @Id @GeneratedValue private Long questionId;

    private String questionString;
    private int questionIndex; // starts with 1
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

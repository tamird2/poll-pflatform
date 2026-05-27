package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;
import wtp_tamir_poll_backend.QuestionType;

@Entity

public class Question {

    @Id @GeneratedValue private Long questionId;

    private QuestionType questionType;
    private String questionString;
    private int questionIndex; // 1-based



    public Question() {

    }






}

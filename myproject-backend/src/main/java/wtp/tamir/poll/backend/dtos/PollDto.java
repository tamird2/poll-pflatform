package wtp.tamir.poll.backend.dtos;


import wtp.tamir.poll.backend.PollStatus;

import java.time.LocalDate;
import java.util.List;

public record PollDto(long id, String title, String description, LocalDate dueDate, PollStatus status,int questionCount, boolean anonymous, String creatorName, List<QuestionDto> questions) {}
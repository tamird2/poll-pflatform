package wtp_tamir_poll_backend.dtos;


import wtp_tamir_poll_backend.PollStatus;

import java.time.LocalDate;
public record PollDto(long id, String title, String description, LocalDate dueDate, PollStatus status,int questionCount, boolean anonymous, String creatorName) {}
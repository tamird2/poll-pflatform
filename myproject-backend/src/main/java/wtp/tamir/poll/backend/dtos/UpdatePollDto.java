package wtp.tamir.poll.backend.dtos;

import java.time.LocalDate;

public record UpdatePollDto(String title, String description, LocalDate dueDate) {
}

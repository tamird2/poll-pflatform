package wtp_tamir_poll_backend.dtos;

import java.time.LocalDate;

public record UpdatePollDto(String title, String description, LocalDate dueDate) {
}

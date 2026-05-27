package wtp_tamir_poll_backend.dtos;

import java.util.List;

public record CreatePollDto(String title, String description, String dueDate, String pollStatus, String creatorName, List<AppUserDto> invitedUsers, List<CreateQuestionDto> questions) {
}

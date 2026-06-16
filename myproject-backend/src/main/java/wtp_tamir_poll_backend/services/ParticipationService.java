package wtp_tamir_poll_backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import wtp_tamir_poll_backend.ClientErrors;
import wtp_tamir_poll_backend.dtos.*;
import wtp_tamir_poll_backend.entities.*;
import wtp_tamir_poll_backend.entities.Participation;
import wtp_tamir_poll_backend.repositories.*;
import wtp_tamir_poll_backend.repositories.ParticipationRepository;


@Service public class ParticipationService {

    private final ParticipationRepository participationRepo;
    private final PollRepository pollRepo;
    private final AppUserService appUserService;
    private final AnswerRepository answerRepo;
    private final QuestionRepository questionRepo;

    @Autowired
    public ParticipationService(PollRepository pollRepo, ParticipationRepository participationRepo, AppUserService appUserService, AnswerRepository answerRepo, QuestionRepository questionRepo) {
        this.participationRepo = participationRepo;
        this.pollRepo = pollRepo;
        this.appUserService = appUserService;
        this.answerRepo = answerRepo;
        this.questionRepo = questionRepo;
    }

    public ParticipationDto create(long id, CreateParticipationDto createParticipationDto) {
        Participation participation = toEntity(id, createParticipationDto);

            participationRepo.save(participation);

        return toDto(participation);
    }

    private Participation toEntity(long pollId, CreateParticipationDto dto) {
        AppUser currentUser = appUserService.getCurrentUserEntity();
        Poll poll = pollRepo.findByPollId(pollId)
                .orElseThrow(() -> ClientErrors.pollNotFound(pollId));
        return new Participation(poll, currentUser);
    }

    public ParticipationDto toDto(Participation Participation) {
        return new ParticipationDto(Participation.getParticipationId());
    }



}
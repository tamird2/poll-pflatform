package wtp_tamir_poll_backend.services;

import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import wtp_tamir_poll_backend.ClientErrors;
import wtp_tamir_poll_backend.dtos.AppUserDto;
import wtp_tamir_poll_backend.dtos.CreateAppUserDto;
import wtp_tamir_poll_backend.entities.AppUser;
import wtp_tamir_poll_backend.repositories.AppUserRepository;

import java.util.List;
import java.util.stream.StreamSupport;

@Service public class AppUserService implements UserDetailsService {
    private final AppUserRepository appUserRepo;
    private final PasswordEncoder passwordEncoder;

    @Autowired public AppUserService (AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepo = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public List<AppUserDto> list() {
        return StreamSupport.stream(appUserRepo.findAll().spliterator(), false).map(this::toDto).toList();
    }

    private AppUser toEntity(CreateAppUserDto createAppUser) {
        String encodedPassword = passwordEncoder.encode(createAppUser.password());
        return new AppUser(createAppUser.userName(), encodedPassword);
    }

    private AppUserDto toDto(AppUser user) {
        return new AppUserDto(user.getUserId(), user.getUserName());
    }

    public AppUser getCurrentUserEntity() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw ClientErrors.unauthorized();
        }
        String userName = auth.getName();
        return appUserRepo.findByUserName(userName)
                .orElseThrow(() -> ClientErrors.userNotFound(userName));
    }

    @Override
    @NullMarked
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        AppUser user = appUserRepo.findByUserName(userName)
                .orElseThrow(() -> new UsernameNotFoundException(userName));

        return User.builder()
                .username(user.getUserName())
                .password(user.getEncodedPassword())
                .build();
    }


    public AppUserDto create(CreateAppUserDto createAppUser) {
        AppUser user = toEntity(createAppUser);
        try {
            appUserRepo.save(user);
        } catch (DataIntegrityViolationException e) {
            throw ClientErrors.userNameTaken(createAppUser.userName());
        }
        return toDto(user);
    }

    public AppUserDto get(String userName) {
        return appUserRepo.findByUserName(userName)
                .map(this::toDto)
                .orElseThrow(() -> ClientErrors.userNotFound(userName));
    }

    public AppUserDto getCurrent() {
        return toDto(getCurrentUserEntity());
    }

    @Transactional
    public void delete(String userName) {
        AppUser user = appUserRepo.findByUserName(userName)
                .orElseThrow(() -> ClientErrors.userNotFound(userName));
        user.changeNameDelete();
        user.changePasswordDelete();
    }



}

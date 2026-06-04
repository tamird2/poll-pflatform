package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;

import java.util.List;

import static jakarta.persistence.FetchType.EAGER;

@Entity
public class AppUser {
    @Id @GeneratedValue private long id;
    @Column(unique = true) private String userName;
    private String encodedPassword;
    @ElementCollection(fetch = EAGER) @CollectionTable private List<String> roles;

    public AppUser() { }

    public AppUser(String userName, String encodedPassword) {
        this.userName = userName;
        this.encodedPassword = encodedPassword;
    }

    public long getUserId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getEncodedPassword() {
        return encodedPassword;
    }


}


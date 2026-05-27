package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;

import java.util.List;

import static jakarta.persistence.FetchType.EAGER;

@Entity
public class AppUser {
    @Id @GeneratedValue private long id;
    @Column(unique = true) private String name;
    private String encodedPassword;
    @ElementCollection(fetch = EAGER) @CollectionTable private List<String> roles;

    public AppUser() { }

    public AppUser(String name, String encodedPassword) {
        this.name = name;
        this.encodedPassword = encodedPassword;
    }

    public long getUserId() {
        return id;
    }

    public String getUserName() {
        return name;
    }

    public String getEncodedPassword() {
        return encodedPassword;
    }


}


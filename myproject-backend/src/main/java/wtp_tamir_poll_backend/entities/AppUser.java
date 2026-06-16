package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;

@Entity
public class AppUser {
    @Id @GeneratedValue private long id;
    @Column(unique = true) private String userName;
    private String encodedPassword;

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

    public void changeNameDelete(){
        userName = "deleted user: " + userName;
    }

    public void changePasswordDelete(){
        encodedPassword = "secret!@#$4" + getUserId();
    }
}


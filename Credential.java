package PasswordManager;


import java.io.Serializable;

public class Credential implements Serializable {
    private String website;
    private String username;
    private String encryptedPassword;

    public Credential(String website, String username, String encryptedPassword) {
        this.website = website;
        this.username = username;
        this.encryptedPassword = encryptedPassword;
    }

    public String getWebsite() {
        return website;
    }

    public String getUsername() {
        return username;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }
}
package ru.aston.hometask.patterns.builder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class User {
    private final String login;
    private final String email;
    private final String avatarUrl;
    private final String about;
    private final String hobbies;
    private final String studyPlace;
    private final String relationshipStatus;
    private final String favoriteMusicGenre;
    private final List<String> social;
    private final LocalDate birthdate;

    private User(UserBuilder ub) {
        this.login = ub.login;
        this.email = ub.email;
        this.avatarUrl = ub.avatarUrl;
        this.about = ub.about;
        this.hobbies = ub.hobbies;
        this.studyPlace = ub.studyPlace;
        this.relationshipStatus = ub.relationshipStatus;
        this.favoriteMusicGenre = ub.favoriteMusicGenre;
        this.social = List.copyOf(ub.social);
        this.birthdate = ub.birthdate;
    }

    public static UserBuilder builder(String login, String email) {
        return new UserBuilder(login, email);
    }

    public String getLogin() {
        return login;
    }

    public String getEmail() {
        return email;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public String getAbout() {
        return about;
    }

    public String getHobbies() {
        return hobbies;
    }

    public String getStudyPlace() {
        return studyPlace;
    }

    public String getRelationshipStatus() {
        return relationshipStatus;
    }

    public String getFavoriteMusicGenre() {
        return favoriteMusicGenre;
    }

    public List<String> getSocial() {
        return List.copyOf(social);
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    @Override
    public String toString() {
        return String.format("User={login=%s, email=%s, avatarUrl=%s, about=%s, hobbies=%s, " +
                "studyPlace=%s, relationshipStatus=%s, favoriteMusicGenre=%s, social=%s, birthdate=%s}",
                login, email, avatarUrl, about, hobbies, studyPlace, relationshipStatus, favoriteMusicGenre, social, birthdate);
    }

    public static class UserBuilder {
        private final String login;
        private final String email;

        private String avatarUrl = "avatar-placeholder.png";
        private String about = "";
        private String hobbies = "";
        private String studyPlace = "";
        private String relationshipStatus = "";
        private String favoriteMusicGenre = "";
        private List<String> social = new ArrayList<>();
        private LocalDate birthdate;

        UserBuilder(String login, String email) {
            if (login == null || login.isBlank()) throw new IllegalArgumentException("login не должен быть пустым");
            if (email == null || email.isBlank()) throw new IllegalArgumentException("email не должен быть пустым");
            this.login = login;
            this.email = email;
        }

        public UserBuilder avatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
            return this;
        }

        public UserBuilder about(String about) {
            this.about = about;
            return this;
        }

        public UserBuilder hobbies(String hobbies) {
            this.hobbies = hobbies;
            return this;
        }

        public UserBuilder studyPlace(String studyPlace) {
            this.studyPlace = studyPlace;
            return this;
        }

        public UserBuilder relationshipStatus(String relationshipStatus) {
            this.relationshipStatus = relationshipStatus;
            return this;
        }

        public UserBuilder favoriteMusicGenre(String favoriteMusicGenre) {
            this.favoriteMusicGenre = favoriteMusicGenre;
            return this;
        }

        public UserBuilder social(List<String> social) {
            this.social = List.copyOf(social);
            return this;
        }

        public UserBuilder birthdate(LocalDate birthdate) {
            this.birthdate = birthdate;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}

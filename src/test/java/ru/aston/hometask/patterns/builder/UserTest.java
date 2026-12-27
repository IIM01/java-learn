package ru.aston.hometask.patterns.builder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private static final String LOGIN = "user";
    private static final String EMAIL = "user@example.com";

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n"})
    void shouldThrowWhenLoginIsBlank(String badLogin) {
        assertThrows(IllegalArgumentException.class, () -> User.builder(badLogin, EMAIL));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n"})
    void shouldThrowWhenEmailIsBlank(String badEmail) {
        assertThrows(IllegalArgumentException.class, () -> User.builder(LOGIN, badEmail));
    }

    @Test
    void shouldStoreRequiredFields() {
        User user = User.builder(LOGIN, EMAIL).build();

        assertEquals(LOGIN, user.getLogin());
        assertEquals(EMAIL, user.getEmail());
    }

    @Test
    void shouldHaveDefaultsWhenOptionalFieldsNotSet() {
        User user = User.builder(LOGIN, EMAIL).build();

        assertEquals("avatar-placeholder.png", user.getAvatarUrl());
        assertEquals("", user.getAbout());
        assertEquals("", user.getHobbies());
        assertEquals("", user.getStudyPlace());
        assertEquals("", user.getRelationshipStatus());
        assertEquals("", user.getFavoriteMusicGenre());
        assertTrue(user.getSocial().isEmpty());
        assertNull(user.getBirthdate());
    }

    @Test
    void shouldReturnSameBuilderInstanceFromSetters() {
        User.UserBuilder builder = User.builder(LOGIN, EMAIL);

        assertSame(builder, builder.avatarUrl("a"));
        assertSame(builder, builder.about("b"));
        assertSame(builder, builder.hobbies("c"));
        assertSame(builder, builder.studyPlace("d"));
        assertSame(builder, builder.relationshipStatus("e"));
        assertSame(builder, builder.favoriteMusicGenre("f"));
        assertSame(builder, builder.social(List.of("x")));
        assertSame(builder, builder.birthdate(LocalDate.of(2000, 5, 10)));
    }

    @Test
    void shouldStoreAllOptionalFields() {
        LocalDate birthdate = LocalDate.of(2000, 5, 10);
        List<String> social = List.of("telegram", "vk");

        User user = User.builder(LOGIN, EMAIL)
                .avatarUrl("https://example.com/avatar.png")
                .about("about")
                .hobbies("hobbies")
                .studyPlace("study")
                .relationshipStatus("single")
                .favoriteMusicGenre("rock")
                .social(social)
                .birthdate(birthdate)
                .build();

        assertEquals("https://example.com/avatar.png", user.getAvatarUrl());
        assertEquals("about", user.getAbout());
        assertEquals("hobbies", user.getHobbies());
        assertEquals("study", user.getStudyPlace());
        assertEquals("single", user.getRelationshipStatus());
        assertEquals("rock", user.getFavoriteMusicGenre());
        assertEquals(social, user.getSocial());
        assertEquals(birthdate, user.getBirthdate());
    }

    @Test
    void shouldNotBeAffectedByMutationOfSourceSocialList() {
        List<String> source = new ArrayList<>(List.of("telegram", "vk"));

        User user = User.builder(LOGIN, EMAIL).social(source).build();
        source.add("max");

        assertEquals(List.of("telegram", "vk"), user.getSocial());
    }

    @Test
    void shouldNotBeAffectedByMutationOfSourceListAfterBuild() {
        List<String> source = new ArrayList<>(List.of("telegram", "vk"));
        User.UserBuilder builder = User.builder(LOGIN, EMAIL).social(source);

        source.add("max");
        User user = builder.build();

        assertEquals(List.of("telegram", "vk"), user.getSocial());
    }

    @Test
    void shouldRejectNullElementsInSocial() {
        List<String> withNull = new ArrayList<>();
        withNull.add("telegram");
        withNull.add(null);

        assertThrows(NullPointerException.class, () -> User.builder(LOGIN, EMAIL).social(withNull));
    }

    @Test
    void shouldReturnDifferentInstancesOnTwoBuilds() {
        User.UserBuilder builder = User.builder(LOGIN, EMAIL).about("about");

        User first = builder.build();
        User second = builder.build();

        assertNotSame(first, second);
        assertEquals(first.getLogin(), second.getLogin());
        assertEquals(first.getEmail(), second.getEmail());
        assertEquals(first.getAbout(), second.getAbout());
    }

    @Test
    void shouldNotAffectPreviousUserWhenBuilderMutatedBetweenBuilds() {
        User.UserBuilder builder = User.builder(LOGIN, EMAIL).about("first");
        User first = builder.build();

        builder.about("second");
        User second = builder.build();

        assertEquals("first", first.getAbout());
        assertEquals("second", second.getAbout());
    }

    @Test
    void shouldIncludeAllFieldsInToString() {
        User user = User.builder(LOGIN, EMAIL)
                .avatarUrl("avatar.png")
                .about("about")
                .hobbies("hobbies")
                .studyPlace("study")
                .relationshipStatus("single")
                .favoriteMusicGenre("rock")
                .social(List.of("telegram", "vk"))
                .birthdate(LocalDate.of(2000, 5, 10))
                .build();

        String s = user.toString();
        assertTrue(s.contains("login=user"), s);
        assertTrue(s.contains("email=user@example.com"), s);
        assertTrue(s.contains("avatarUrl=avatar.png"), s);
        assertTrue(s.contains("about=about"), s);
        assertTrue(s.contains("hobbies=hobbies"), s);
        assertTrue(s.contains("studyPlace=study"), s);
        assertTrue(s.contains("relationshipStatus=single"), s);
        assertTrue(s.contains("favoriteMusicGenre=rock"), s);
        assertTrue(s.contains("social=[telegram, vk]"), s);
        assertTrue(s.contains("birthdate=2000-05-10"), s);
    }

    @Test
    void shouldShowNullBirthdateInToString() {
        User user = User.builder(LOGIN, EMAIL).build();
        assertTrue(user.toString().contains("birthdate=null"));
    }
}
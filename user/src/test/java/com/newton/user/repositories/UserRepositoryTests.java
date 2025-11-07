package com.newton.user.repositories;

import com.newton.user.entities.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserRepositoryTests {

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    public void setup() {
        userRepository.deleteAll();
        userRepository.save(User.builder().name("admin").username("admin").password("admin").role("ADMIN").build());
    }

    @Test
    void shouldGetAllUsers() {
        assertThat(userRepository.findAll())
                .hasSize(1)
                .first()
                .extracting(User::getUsername)
                .isEqualTo("admin");
    }

    @Test
    void shouldFindUserByUsername() {
        assertThat(userRepository.findByUsername("admin"))
                .isPresent()
                .get()
                .extracting(User::getUsername)
                .isEqualTo("admin");
    }

    @Test
    void shouldSaveUser() {
        User user = User.builder()
                .name("user")
                .username("user")
                .password("user")
                .role("USER")
                .build();

        userRepository.save(user);

        assertThat(userRepository.findByUsername("user"))
                .isPresent()
                .get()
                .extracting(User::getUsername)
                .isEqualTo("user");
    }

    @Test
    void shouldUpdateUser() {
        User user = userRepository.findByUsername("admin")
                .orElseThrow(() -> new AssertionError("User not found"));

        user.setName("updated");
        userRepository.save(user);

        assertThat(userRepository.findById(user.getId()))
                .isPresent()
                .get()
                .extracting(User::getName)
                .isEqualTo("updated");
    }


}

package ru.itone.jun2middle.shop.service;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;
import ru.itone.jun2middle.shop.repository.UserRepository;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Testcontainers
public class UserServiceTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>(
            DockerImageName.parse("postgres:latest"));

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    UserService userService;

    @Autowired
    UserRepository userRepository;

    @BeforeAll
    static void setUp() {
        postgres.start();
    }

    @AfterAll
    static void tearDown() {
        postgres.stop();
    }

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @BeforeEach
    void clear() {
        jdbcTemplate.execute("TRUNCATE TABLE shop.users CASCADE;");
    }

    @Test
    void createUser_Exists() {
        var fio = "Уваров Александр Александрович";
        var email = "test1@gmail.com";
        var locationX = 1334543;
        var locationY = 1235342;
        userService.createUser(fio, email, locationX, locationY);

        var updatedEmail = "test2@gmail.com";
        var updatedUser = userService.createUser(fio, updatedEmail, locationX, locationY);

        var expected = updatedUser.getEmail();
        var actual = userRepository.findByFioIgnoreCase("Уваров Александр Александрович").get().getEmail();

        assertThat(actual).isEqualTo(expected);
        assertThat(userRepository.findAll()).hasSize(1);
    }

    @Test
    void createUser_NonExists() {
        String fio = "Уваров Александр Александрович";
        String email = "test123@gmail.com";
        Integer locationX = 1334543;
        Integer locationY = 1235342;

        var expected = fio;

        var actual = userService.createUser(fio, email, locationX, locationY).getFio();

        assertThat(actual).isEqualTo(expected);
        assertThat(userRepository.findAll()).hasSize(1);
    }

}
package ru.itone.jun2middle.shop.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import ru.itone.jun2middle.shop.mapper.UserMapper;
import ru.itone.jun2middle.shop.model.dto.UserDto;
import ru.itone.jun2middle.shop.model.entity.User;
import ru.itone.jun2middle.shop.service.UserService;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(controllers = UserController.class)
public class UserControllerTest {

    @Autowired
    MockMvc mvc;

    @MockBean
    UserService userService;

    @MockBean
    UserMapper userMapper;


    @Test
    void createUser_success() throws Exception {
        var validUser = getValidUser();
        var dto = UserDto.builder()
                .id(validUser.getId())
                .fio(validUser.getFio())
                .email(validUser.getEmail())
                .locationX(validUser.getLocationX())
                .locationY(validUser.getLocationY())
                .build();

        when(userService.createUser(any(), any(), any(), any()))
                .thenReturn(validUser);
        when(userMapper.toDto(any())).thenReturn(dto);

        this.mvc.perform(MockMvcRequestBuilders.post("/api/shop/v1/user/create-user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "fio": "Кононова Юлия Александровна",
                                    "email": "test1@gmail.com",
                                    "locationX": 123,
                                    "locationY": 123
                                }
                              """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.fio").value("Кононова Юлия Александровна"))
                .andExpect(jsonPath("$.email").value("test1@gmail.com"))
                .andExpect(jsonPath("$.locationX").value("123"))
                .andExpect(jsonPath("$.locationY").value("123"));
    }

    @Test
    void createUser_incorrectEmail() throws Exception {
        this.mvc.perform(MockMvcRequestBuilders.post("/api/shop/v1/user/create-user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "fio": "Кононова Юлия Александровна",
                                    "email": "incorrect email",
                                    "locationX": 123,
                                    "locationY": 123
                                }
                              """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createUser_incorrectFio() throws Exception {
        this.mvc.perform(MockMvcRequestBuilders.post("/api/shop/v1/user/create-user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "fio": "",
                                    "email": "test1@gmail.com",
                                    "locationX": 123,
                                    "locationY": 123
                                }
                              """))
                .andExpect(status().isBadRequest());
    }


    private static User getValidUser() {
        return User.builder()
                .id(UUID.randomUUID())
                .fio("Кононова Юлия Александровна")
                .email("test1@gmail.com")
                .locationX(123)
                .locationY(123)
                .build();
    }

}
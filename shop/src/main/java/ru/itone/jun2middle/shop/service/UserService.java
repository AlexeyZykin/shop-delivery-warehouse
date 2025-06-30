package ru.itone.jun2middle.shop.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.itone.jun2middle.shop.model.entity.User;
import ru.itone.jun2middle.shop.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(
            String fio, String email, Integer locationX, Integer locationY
    ) {
        return userRepository.findByFioIgnoreCase(fio)
                .map(existingUser -> {
                    var updatedUser = User.builder()
                            .id(existingUser.getId())
                            .fio(existingUser.getFio())
                            .email(email)
                            .locationX(locationX)
                            .locationY(locationY)
                            .build();
                    return userRepository.save(updatedUser);
                })
                .orElseGet(() -> {
                    var newUser = User.builder()
                            .id(null)
                            .fio(fio)
                            .email(email)
                            .locationX(locationX)
                            .locationY(locationY)
                            .build();
                    return userRepository.save(newUser);
                });
    }


}

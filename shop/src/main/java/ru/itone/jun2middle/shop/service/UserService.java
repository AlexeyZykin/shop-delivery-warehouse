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
        User user = User.builder()
                .fio(fio)
                .email(email)
                .locationX(locationX)
                .locationY(locationY)
                .build();

        return userRepository.findByFioIgnoreCase(fio)
                .map(existingUser -> {
                    user.setId(existingUser.getId());
                    return userRepository.save(user);
                })
                .orElseGet(() -> userRepository.save(user));
    }

}

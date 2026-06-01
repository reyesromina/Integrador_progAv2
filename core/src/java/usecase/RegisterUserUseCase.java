package usecase;

import exception.ValidationException;
import input.RegisterUserInput;
import model.User;
import output.UserRepository;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

public class RegisterUserUseCase implements RegisterUserInput {

    private final UserRepository userRepository;
    private final Clock clock;

    public RegisterUserUseCase(UserRepository userRepository, Clock clock) {
        this.userRepository = userRepository;
        this.clock = clock;
    }

    @Override
    public User registerUser(String email, String password) {
        if (userRepository.existByEmail(email)){
            throw new ValidationException("Email already exists");
        }
        String code = UUID.randomUUID().toString();

        User user1 = User.createUserFactory(email,password,
                LocalDateTime.now(clock),code);

        User savedUser = userRepository.saveUser(user1);

        if (savedUser == null) {
            throw new ValidationException("User could not be saved");
        }

        return savedUser;
    }
}
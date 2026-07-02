package pl.egzamin.wypozyczalnia.security;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import pl.egzamin.wypozyczalnia.model.Role;
import pl.egzamin.wypozyczalnia.model.User;
import pl.egzamin.wypozyczalnia.repository.UserRepository;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .email("admin@test.com")
                    .role(Role.ADMIN)
                    .enabled(true)
                    .age(30)
                    .build();
            userRepository.save(admin);
        }
    }
}
package developer.mohammadnuridin.app.service;

import developer.mohammadnuridin.app.dto.*;
import developer.mohammadnuridin.app.entity.User;
import org.springframework.transaction.annotation.Transactional;

public interface AuthService {
    @Transactional
    void register(RegisterUserRequest request);

    TokenResponse login(LoginUserRequest request);

    UserResponse get(User user);

    @Transactional
    UserResponse update(User user, UpdateUserRequest request);

    @Transactional
    void logout(User user);
}

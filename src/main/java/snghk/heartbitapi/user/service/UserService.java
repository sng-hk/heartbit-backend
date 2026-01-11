package snghk.heartbitapi.user.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import snghk.heartbitapi.user.User;
import snghk.heartbitapi.user.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User findById(Long userId) {
        return userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
    }
}

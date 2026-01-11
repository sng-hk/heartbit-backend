package snghk.heartbitapi.auth.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import snghk.heartbitapi.auth.dto.LoginRequest;
import snghk.heartbitapi.auth.dto.RegisterRequest;
import snghk.heartbitapi.jwt.JwtTokenProvider;
import snghk.heartbitapi.user.Role;
import snghk.heartbitapi.user.User;
import snghk.heartbitapi.user.repository.UserRepository;

import java.util.HashMap;
import java.util.Map;

@RequestMapping("/api/auth")
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // SecurityConfig에 등록한 것
    private final JwtTokenProvider tokenProvider;  // 방금 만든 공장

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        if (!userRepository.existsByEmail(request.getEmail())) {
            userRepository.save(
                    User.builder()
                            .email(request.getEmail())
                            .password(passwordEncoder.encode(request.getPassword()))
                            .nickname(request.getNickname())
                            .role(Role.USER)
                            .build()
            );
        }
        return ResponseEntity.status(200).body("SUCCESS");
    }

    // 로그인 (JWT token 발급)
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {
        String token = null;
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("가입되지 않은 이메일입니다."));
        if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            token = tokenProvider.createToken(user);
        } else {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("name", user.getNickname());
        response.put("coupleCode", user.getCoupleUUID());

        return ResponseEntity.status(200).body(response);
    }
}

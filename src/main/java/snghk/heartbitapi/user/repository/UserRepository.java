package snghk.heartbitapi.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import snghk.heartbitapi.user.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // 회원가입
    Optional<User> findByEmail(String email);

    // email 중복 검사
    boolean existsByEmail(String email);

    boolean existsByCoupleUUID(String coupleUUID);

    Optional<User> findByCoupleUUID(String coupleUUID);
}

package se.lexicon.datajparest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import se.lexicon.datajparest.entity.User;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    // SELECT COUNT(*) > 0 FROM users WHERE email = ?
    boolean existsByEmail(String email);

    // SELECT * FROM users WHERE full_name LIKE %?%
    List<User> findByFullNameContainsIgnoreCase(String fullName);

    // SELECT * from users WHERE create_date > ?
    List<User> findByCreateDateAfter(Instant createDate);

    // JPQL: Java Persistence Query Language
    @Query("SELECT u FROM User u WHERE u.createDate > :createDate")
    List<User> selectByCreateDateAfter(Instant createDate);

    @Modifying
    @Query("UPDATE User u SET u.fullName = :name WHERE u.email = :email")
    int updateFullNameByEmail(@Param("name") String name, @Param("email") String email);

}

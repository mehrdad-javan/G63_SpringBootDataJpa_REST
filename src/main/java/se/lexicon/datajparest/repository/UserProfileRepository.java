package se.lexicon.datajparest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.lexicon.datajparest.entity.UserProfile;

import java.util.List;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    // SELECT * FROM user_profile WHERE nickname = ?
    List<UserProfile> findByNickname(String nickname);
}

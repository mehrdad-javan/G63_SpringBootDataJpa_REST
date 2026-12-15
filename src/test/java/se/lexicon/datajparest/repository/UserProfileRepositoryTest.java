package se.lexicon.datajparest.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import se.lexicon.datajparest.entity.User;
import se.lexicon.datajparest.entity.UserProfile;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
public class UserProfileRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;


    @Test
    @DisplayName("save() should persist profile linked to a user (One-to-One owner side)")
    void save_shouldPersistProfileWithUser() {

        // Arrange
        User userEntity = new User();
        userEntity.setEmail("eva@example.com");
        userEntity.setFullName("Eva Eriksson");
        User user = userRepository.save(userEntity);

        UserProfile profile = new UserProfile();
        profile.setNickname("eva123");
        profile.setAddress("Stockholm");
        profile.setBio("Hello!");
        profile.setUser(user);

        // Act
        UserProfile savedProfile = userProfileRepository.save(profile);

        // Assert
        assertThat(savedProfile.getId()).isNotNull();
        assertThat(savedProfile.getUser()).isNotNull();
        assertThat(savedProfile.getUser().getId()).isEqualTo(user.getId());
    }

    // implement more tests if needed...

}

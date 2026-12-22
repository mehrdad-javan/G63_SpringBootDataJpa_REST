package se.lexicon.datajparest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import se.lexicon.datajparest.entity.User;
import se.lexicon.datajparest.entity.UserProfile;
import se.lexicon.datajparest.repository.UserProfileRepository;
import se.lexicon.datajparest.repository.UserRepository;

import java.util.Optional;


@Component
public class CascadeDemoRunner implements CommandLineRunner {

    private UserRepository userRepository;
    private UserProfileRepository userProfileRepository;


    @Autowired
    public CascadeDemoRunner(UserRepository userRepository, UserProfileRepository userProfileRepository) {
        this.userRepository = userRepository;
        this.userProfileRepository = userProfileRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        //saveUserAndProfileWithoutCascade();

        //saveUserAndProfileWithCascade();
        //deleteUserWithCascade();

        //removeUserProfile();
    }


    private void saveUserAndProfileWithoutCascade() {
        IO.println("################### Saving user and profile without cascade... ###################");
        User anna = new User();
        anna.setEmail("anna@example.com");
        anna.setFullName("Anna");
        User createdUser = userRepository.save(anna);
        IO.println("User created: " + createdUser);

        UserProfile annaProfile = new UserProfile();
        annaProfile.setAddress("123 Main St");
        annaProfile.setPhoneNumber("555-1234");
        annaProfile.setUser(createdUser);
        UserProfile createdUserProfile = userProfileRepository.save(annaProfile);
        IO.println("User profile created: " + createdUserProfile);

    }

    private void saveUserAndProfileWithCascade() {
        IO.println("################### Saving user and profile with cascade... ###################");
        User anna = new User();
        anna.setEmail("anna@example.com");
        anna.setFullName("Anna");

        UserProfile annaProfile = new UserProfile();
        annaProfile.setAddress("123 Main St");
        annaProfile.setPhoneNumber("555-1234");
        annaProfile.setUser(anna);
        anna.setUserProfile(annaProfile);

       User createdUser = userRepository.save(anna);
       IO.println("User: " + createdUser);
       IO.println("User Profile: " + createdUser.getUserProfile());
    }

    private void deleteUserWithCascade() {
        IO.println("################### Deleting user with cascade... ###################");
        Optional<User> userOptional = userRepository.findByEmail("anna@example.com");
        User anna = userOptional.get();
        userRepository.delete(anna);
        IO.println("User deleted: " + anna);
    }

    private void removeUserProfile() {
        IO.println("################### Removing user profile... ###################");
        Optional<User> userOptional = userRepository.findByEmail("anna@example.com");
        User anna = userOptional.get();
        anna.setUserProfile(null);
        User user = userRepository.save(anna);
        IO.println("User: " + user);
        IO.println("User Profile: " + user.getUserProfile());
    }
}

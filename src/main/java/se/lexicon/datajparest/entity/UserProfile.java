package se.lexicon.datajparest.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(exclude = "user")
@ToString(exclude = "user")

@Entity
//@Table(name = "user_profiles")
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    private String nickname;

    @Column(length = 20)
    private String phoneNumber;

    @Column(length = 500)
    private String bio;

    private String address;

    @Lob
    @Column(length = 1000000, name = "profile_image")
    private byte[] profileImage;

    @OneToOne()
    @JoinColumn(name = "user_id")
    private User user;
}

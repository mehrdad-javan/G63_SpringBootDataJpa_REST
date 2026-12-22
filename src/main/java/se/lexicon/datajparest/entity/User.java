package se.lexicon.datajparest.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = "userProfile")
@EqualsAndHashCode(exclude = "userProfile")

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,nullable = false, length = 100)
    private String email;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, updatable = false)
    //@Setter(AccessLevel.NONE)
    private Instant createDate;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    //@ToString.Exclude
    private UserProfile userProfile;

    @PrePersist
    void prePersist() {
        this.createDate = Instant.now();
    }

    @PreUpdate
    void preUpdate() {
    }

    @PreRemove
    void preRemove() {
    }
}

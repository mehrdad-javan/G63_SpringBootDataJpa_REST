package se.lexicon.datajparest.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@ToString(exclude = {"createdBy", "participants"})
@EqualsAndHashCode(exclude = {"createdBy", "participants"})
@AllArgsConstructor
@NoArgsConstructor
// @Data // it combines five annotations: @Getter, @Setter, @RequiredArgsConstructor, @ToString, and @EqualsAndHashCode


@Entity
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@UUID
    //@UuidGenerator(style = UuidGenerator.Style.RANDOM)
    //private UUID id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(nullable = false)
    private LocalDateTime dateTime;

    private String location;

    @Enumerated(EnumType.STRING)
    private EventStatus status;

    @ManyToOne
    @JoinColumn(name = "created_by_user_id")
    private User createdBy;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "event_participants",
            joinColumns = @JoinColumn(name = "event_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> participants = new HashSet<>();


    public void addParticipant(User participant) {
        if (participant == null) throw new IllegalArgumentException("Participant cannot be null");
        participants.add(participant);
    }

    public void removeParticipant(User participant) {
        if (participant == null) throw new IllegalArgumentException("Participant cannot be null");
        participants.remove(participant);
    }
}



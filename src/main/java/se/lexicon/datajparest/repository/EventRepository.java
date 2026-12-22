package se.lexicon.datajparest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.lexicon.datajparest.entity.Event;
import se.lexicon.datajparest.entity.EventStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByTitleContaining(String title);

    List<Event> findByDateTimeBetween(LocalDateTime start, LocalDateTime end);

    List<Event> findByLocation(String location);

    List<Event> findByStatus(EventStatus status);
}

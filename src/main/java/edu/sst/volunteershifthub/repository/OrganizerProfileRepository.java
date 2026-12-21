package edu.sst.volunteershifthub.repository;
import edu.sst.volunteershifthub.entity.OrganizerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OrganizerProfileRepository extends JpaRepository<OrganizerProfile, Long> {
    List<OrganizerProfile> findDistinctByCausesIgnoreCase(String cause);
}

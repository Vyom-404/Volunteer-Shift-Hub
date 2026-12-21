package edu.sst.volunteershifthub.repository;
import edu.sst.volunteershifthub.entity.VolunteerShift;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface VolunteerShiftRepository extends JpaRepository<VolunteerShift, Long> {
    List<VolunteerShift> findDistinctByCauseTagsIgnoreCase(String tag);
    List<VolunteerShift> findByOrganizerId(Long organizerId);
    Optional<VolunteerShift> findByIdAndOrganizerId(Long id, Long organizerId);
}

package edu.sst.volunteershifthub.repository;
import edu.sst.volunteershifthub.entity.VolunteerShift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
public interface VolunteerShiftRepository extends JpaRepository<VolunteerShift, Long> {
    @Query("select distinct s from VolunteerShift s join s.causeTags tag where lower(tag) = lower(:tag)")
    List<VolunteerShift> findDistinctByTag(@Param("tag") String tag);

    @Query("select s from VolunteerShift s where s.organizer.id = :ownerId")
    List<VolunteerShift> findByOwner_Id(@Param("ownerId") Long ownerId);
}

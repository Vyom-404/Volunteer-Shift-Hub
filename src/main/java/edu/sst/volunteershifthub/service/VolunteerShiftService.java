package edu.sst.volunteershifthub.service;
import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.entity.*;
import edu.sst.volunteershifthub.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class VolunteerShiftService {
    private final VolunteerShiftRepository shifts;
    private final OrganizerProfileRepository organizers;
    public VolunteerShiftService(VolunteerShiftRepository shifts, OrganizerProfileRepository organizers) { this.shifts = shifts; this.organizers = organizers; }
    @Transactional
    public VolunteerShiftResponse create(VolunteerShiftCreateRequest r) { return VolunteerShiftResponse.from(shifts.save(new VolunteerShift(r.title(), r.description(), r.causeTags(), owner(r.organizerId())))); }
    public VolunteerShiftResponse findById(Long id) { return shifts.findById(id).map(VolunteerShiftResponse::from).orElseThrow(() -> new ResourceNotFoundException("Volunteer shift", id)); }
    public List<VolunteerShiftResponse> findAll() { return shifts.findAll().stream().map(VolunteerShiftResponse::from).toList(); }
    public List<VolunteerShiftResponse> searchByTag(String tag) { return shifts.findDistinctByTag(tag.trim()).stream().map(VolunteerShiftResponse::from).toList(); }
    public List<VolunteerShiftResponse> findByOwnerId(Long ownerId) { owner(ownerId); return shifts.findByOwner_Id(ownerId).stream().map(VolunteerShiftResponse::from).toList(); }
    @Transactional
    public VolunteerShiftResponse replace(Long id, VolunteerShiftReplaceRequest r) {
        VolunteerShift s = shifts.findById(id).orElseThrow(() -> new ResourceNotFoundException("Volunteer shift", id));
        s.setTitle(r.title()); s.setDescription(r.description()); s.setCauseTags(r.causeTags()); s.setOrganizer(owner(r.organizerId()));
        return VolunteerShiftResponse.from(shifts.save(s));
    }
    @Transactional
    public VolunteerShiftResponse patch(Long id, VolunteerShiftPatchRequest r) {
        VolunteerShift s = shifts.findById(id).orElseThrow(() -> new ResourceNotFoundException("Volunteer shift", id));
        if (r.title() != null) s.setTitle(r.title());
        if (r.description() != null) s.setDescription(r.description());
        if (r.causeTags() != null) s.setCauseTags(r.causeTags());
        if (r.organizerId() != null) s.setOrganizer(owner(r.organizerId()));
        return VolunteerShiftResponse.from(shifts.save(s));
    }
    private OrganizerProfile owner(Long id) { return organizers.findById(id).orElseThrow(() -> new ResourceNotFoundException("Organizer profile", id)); }
}

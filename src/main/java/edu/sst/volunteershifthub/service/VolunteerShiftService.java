package edu.sst.volunteershifthub.service;
import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.entity.*;
import edu.sst.volunteershifthub.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VolunteerShiftService {
    private final VolunteerShiftRepository shifts;
    private final OrganizerProfileRepository organizers;
    public VolunteerShiftService(VolunteerShiftRepository shifts, OrganizerProfileRepository organizers) { this.shifts = shifts; this.organizers = organizers; }
    public VolunteerShiftResponse create(VolunteerShiftRequest r) { return VolunteerShiftResponse.from(shifts.save(new VolunteerShift(r.title(), r.description(), r.causeTags(), owner(r.organizerId())))); }
    public VolunteerShiftResponse get(Long id) { return shifts.findById(id).map(VolunteerShiftResponse::from).orElseThrow(() -> new ResourceNotFoundException("Volunteer shift", id)); }
    public List<VolunteerShiftResponse> all() { return shifts.findAll().stream().map(VolunteerShiftResponse::from).toList(); }
    public List<VolunteerShiftResponse> byTag(String tag) { return shifts.findDistinctByCauseTagsIgnoreCase(tag).stream().map(VolunteerShiftResponse::from).toList(); }
    public List<VolunteerShiftResponse> byOrganizer(Long organizerId) { owner(organizerId); return shifts.findByOrganizerId(organizerId).stream().map(VolunteerShiftResponse::from).toList(); }
    public VolunteerShiftResponse getByOrganizer(Long organizerId, Long shiftId) { return shifts.findByIdAndOrganizerId(shiftId, organizerId).map(VolunteerShiftResponse::from).orElseThrow(() -> new ResourceNotFoundException("Volunteer shift", shiftId)); }
    public VolunteerShiftResponse update(Long id, VolunteerShiftRequest r) {
        VolunteerShift s = shifts.findById(id).orElseThrow(() -> new ResourceNotFoundException("Volunteer shift", id));
        s.setTitle(r.title()); s.setDescription(r.description()); s.setCauseTags(r.causeTags()); s.setOrganizer(owner(r.organizerId()));
        return VolunteerShiftResponse.from(shifts.save(s));
    }
    public void delete(Long id) { if (!shifts.existsById(id)) throw new ResourceNotFoundException("Volunteer shift", id); shifts.deleteById(id); }
    private OrganizerProfile owner(Long id) { return organizers.findById(id).orElseThrow(() -> new ResourceNotFoundException("Organizer profile", id)); }
}

package edu.sst.volunteershifthub.service;
import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.entity.OrganizerProfile;
import edu.sst.volunteershifthub.repository.OrganizerProfileRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrganizerProfileService {
    private final OrganizerProfileRepository repository;
    public OrganizerProfileService(OrganizerProfileRepository repository) { this.repository = repository; }
    public OrganizerProfileResponse create(OrganizerProfileRequest r) { return OrganizerProfileResponse.from(repository.save(new OrganizerProfile(r.organizationName(), r.contactEmail(), r.mission(), r.causes()))); }
    public OrganizerProfileResponse get(Long id) { return repository.findById(id).map(OrganizerProfileResponse::from).orElseThrow(() -> new ResourceNotFoundException("Organizer profile", id)); }
    public List<OrganizerProfileResponse> all() { return repository.findAll().stream().map(OrganizerProfileResponse::from).toList(); }
    public List<OrganizerProfileResponse> byCause(String cause) { return repository.findDistinctByCausesIgnoreCase(cause).stream().map(OrganizerProfileResponse::from).toList(); }
    public OrganizerProfileResponse update(Long id, OrganizerProfileRequest r) {
        OrganizerProfile p = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Organizer profile", id));
        p.setOrganizationName(r.organizationName()); p.setContactEmail(r.contactEmail()); p.setMission(r.mission()); p.setCauses(r.causes());
        return OrganizerProfileResponse.from(repository.save(p));
    }
    public void delete(Long id) { if (!repository.existsById(id)) throw new ResourceNotFoundException("Organizer profile", id); repository.deleteById(id); }
}

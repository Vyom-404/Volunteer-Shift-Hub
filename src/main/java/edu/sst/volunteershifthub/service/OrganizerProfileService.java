package edu.sst.volunteershifthub.service;
import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.entity.OrganizerProfile;
import edu.sst.volunteershifthub.repository.OrganizerProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class OrganizerProfileService {
    private final OrganizerProfileRepository repository;
    public OrganizerProfileService(OrganizerProfileRepository repository) { this.repository = repository; }
    @Transactional
    public OrganizerProfileResponse create(OrganizerProfileCreateRequest r) {
        ensureEmailAvailable(r.contactEmail(), null);
        return OrganizerProfileResponse.from(repository.save(new OrganizerProfile(r.organizationName(), r.contactEmail(), r.mission(), r.causes())));
    }
    public OrganizerProfileResponse findById(Long id) { return repository.findById(id).map(OrganizerProfileResponse::from).orElseThrow(() -> new ResourceNotFoundException("Organizer profile", id)); }
    public List<OrganizerProfileResponse> findAll() { return repository.findAll().stream().map(OrganizerProfileResponse::from).toList(); }
    public List<OrganizerProfileResponse> searchByTag(String tag) { return repository.findDistinctByTag(tag.trim()).stream().map(OrganizerProfileResponse::from).toList(); }
    @Transactional
    public OrganizerProfileResponse replace(Long id, OrganizerProfileReplaceRequest r) {
        OrganizerProfile p = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Organizer profile", id));
        ensureEmailAvailable(r.contactEmail(), id);
        p.setOrganizationName(r.organizationName()); p.setContactEmail(r.contactEmail()); p.setMission(r.mission()); p.setCauses(r.causes());
        return OrganizerProfileResponse.from(repository.save(p));
    }
    @Transactional
    public OrganizerProfileResponse patch(Long id, OrganizerProfilePatchRequest r) {
        OrganizerProfile p = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Organizer profile", id));
        if (r.organizationName() != null) p.setOrganizationName(r.organizationName());
        if (r.contactEmail() != null) { ensureEmailAvailable(r.contactEmail(), id); p.setContactEmail(r.contactEmail()); }
        if (r.mission() != null) p.setMission(r.mission());
        if (r.causes() != null) p.setCauses(r.causes());
        return OrganizerProfileResponse.from(repository.save(p));
    }
    private void ensureEmailAvailable(String email, Long currentId) {
        repository.findByEmailIgnoreCase(email).filter(existing -> !existing.getId().equals(currentId))
            .ifPresent(existing -> { throw new EmailConflictException(email); });
    }
}

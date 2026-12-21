package edu.sst.volunteershifthub.dto;
import edu.sst.volunteershifthub.entity.OrganizerProfile;
import java.util.List;
public record OrganizerProfileResponse(Long id, String organizationName, String contactEmail, String mission, List<String> causes) {
    public static OrganizerProfileResponse from(OrganizerProfile p) { return new OrganizerProfileResponse(p.getId(), p.getOrganizationName(), p.getContactEmail(), p.getMission(), List.copyOf(p.getCauses())); }
}

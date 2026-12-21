package edu.sst.volunteershifthub.dto;
import edu.sst.volunteershifthub.entity.VolunteerShift;
import java.util.List;
public record VolunteerShiftResponse(Long id, String title, String description, List<String> causeTags, Long organizerId) {
    public static VolunteerShiftResponse from(VolunteerShift s) { return new VolunteerShiftResponse(s.getId(), s.getTitle(), s.getDescription(), List.copyOf(s.getCauseTags()), s.getOrganizer().getId()); }
}

package edu.sst.volunteershifthub.controller;
import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.service.VolunteerShiftService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/shifts")
public class VolunteerShiftController {
    private final VolunteerShiftService service;
    public VolunteerShiftController(VolunteerShiftService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public VolunteerShiftResponse createVolunteerShift(@Valid @RequestBody VolunteerShiftRequest request) { return service.create(request); }
    @GetMapping public List<VolunteerShiftResponse> getVolunteerShifts(@RequestParam(required = false) String tag) { return tag == null ? service.all() : service.byTag(tag); }
    @GetMapping("/{shiftId}") public VolunteerShiftResponse getVolunteerShift(@PathVariable Long shiftId) { return service.get(shiftId); }
    @PutMapping("/{shiftId}") public VolunteerShiftResponse updateVolunteerShift(@PathVariable Long shiftId, @Valid @RequestBody VolunteerShiftRequest request) { return service.update(shiftId, request); }
    @DeleteMapping("/{shiftId}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteVolunteerShift(@PathVariable Long shiftId) { service.delete(shiftId); }
    @GetMapping("/organizer/{organizerId}") public List<VolunteerShiftResponse> getOrganizerVolunteerShifts(@PathVariable Long organizerId) { return service.byOrganizer(organizerId); }
    @GetMapping("/organizer/{organizerId}/{shiftId}") public VolunteerShiftResponse getOrganizerVolunteerShift(@PathVariable Long organizerId, @PathVariable Long shiftId) { return service.getByOrganizer(organizerId, shiftId); }
}

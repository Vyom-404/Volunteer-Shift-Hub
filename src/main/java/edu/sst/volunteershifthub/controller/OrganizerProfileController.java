package edu.sst.volunteershifthub.controller;
import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.service.OrganizerProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/organizers")
public class OrganizerProfileController {
    private final OrganizerProfileService service;
    public OrganizerProfileController(OrganizerProfileService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public OrganizerProfileResponse createOrganizerProfile(@Valid @RequestBody OrganizerProfileRequest request) { return service.create(request); }
    @GetMapping public List<OrganizerProfileResponse> getOrganizerProfiles(@RequestParam(required = false) String cause) { return cause == null ? service.all() : service.byCause(cause); }
    @GetMapping("/{organizerId}") public OrganizerProfileResponse getOrganizerProfile(@PathVariable Long organizerId) { return service.get(organizerId); }
    @PutMapping("/{organizerId}") public OrganizerProfileResponse updateOrganizerProfile(@PathVariable Long organizerId, @Valid @RequestBody OrganizerProfileRequest request) { return service.update(organizerId, request); }
    @DeleteMapping("/{organizerId}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteOrganizerProfile(@PathVariable Long organizerId) { service.delete(organizerId); }
}

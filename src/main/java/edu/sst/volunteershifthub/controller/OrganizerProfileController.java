package edu.sst.volunteershifthub.controller;
import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.service.OrganizerProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;
import java.util.List;

@RestController
@Validated
@RequestMapping("/api/profiles")
public class OrganizerProfileController {
    private final OrganizerProfileService service;
    public OrganizerProfileController(OrganizerProfileService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public OrganizerProfileResponse create(@Valid @RequestBody OrganizerProfileCreateRequest request) { return service.create(request); }
    @GetMapping public List<OrganizerProfileResponse> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public OrganizerProfileResponse findById(@PathVariable @Positive Long id) { return service.findById(id); }
    @PutMapping("/{id}") public OrganizerProfileResponse replace(@PathVariable @Positive Long id, @Valid @RequestBody OrganizerProfileReplaceRequest request) { return service.replace(id, request); }
    @PatchMapping("/{id}") public OrganizerProfileResponse patch(@PathVariable @Positive Long id, @Valid @RequestBody OrganizerProfilePatchRequest request) { return service.patch(id, request); }
    @GetMapping("/search") public List<OrganizerProfileResponse> searchByTag(@RequestParam @NotBlank @Size(max = 40) String tag) { return service.searchByTag(tag); }
}

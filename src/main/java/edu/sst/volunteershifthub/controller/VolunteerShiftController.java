package edu.sst.volunteershifthub.controller;
import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.service.VolunteerShiftService;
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
@RequestMapping("/api/listings")
public class VolunteerShiftController {
    private final VolunteerShiftService service;
    public VolunteerShiftController(VolunteerShiftService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public VolunteerShiftResponse create(@Valid @RequestBody VolunteerShiftCreateRequest request) { return service.create(request); }
    @GetMapping public List<VolunteerShiftResponse> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public VolunteerShiftResponse findById(@PathVariable @Positive Long id) { return service.findById(id); }
    @PutMapping("/{id}") public VolunteerShiftResponse replace(@PathVariable @Positive Long id, @Valid @RequestBody VolunteerShiftReplaceRequest request) { return service.replace(id, request); }
    @PatchMapping("/{id}") public VolunteerShiftResponse patch(@PathVariable @Positive Long id, @Valid @RequestBody VolunteerShiftPatchRequest request) { return service.patch(id, request); }
    @GetMapping("/search") public List<VolunteerShiftResponse> searchByTag(@RequestParam @NotBlank @Size(max = 40) String tag) { return service.searchByTag(tag); }
    @GetMapping("/by-owner/{ownerId}") public List<VolunteerShiftResponse> findByOwnerId(@PathVariable @Positive Long ownerId) { return service.findByOwnerId(ownerId); }
}

package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.List;

public record VolunteerShiftPatchRequest(
    @NotBlank @Size(max = 255) String title,
    @NotBlank @Size(max = 4000) String description,
    List<@NotBlank @Size(max = 100) String> causeTags,
    @Positive Long organizerId
) {}

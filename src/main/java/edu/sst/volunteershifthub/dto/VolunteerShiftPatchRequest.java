package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import java.util.List;

public record VolunteerShiftPatchRequest(
    @Pattern(regexp = ".*\\S.*") @Size(max = 255) String title,
    @Pattern(regexp = ".*\\S.*") @Size(max = 4000) String description,
    List<@NotBlank @Size(max = 100) String> causeTags,
    @Positive Long organizerId
) {}

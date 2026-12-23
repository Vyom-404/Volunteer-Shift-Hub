package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.List;

public record VolunteerShiftReplaceRequest(
    @NotBlank @TrimmedLength(min = 2, max = 100) String title,
    @NotBlank @TrimmedLength(min = 5, max = 1000) String description,
    @NotNull @Size(max = 10) List<@NotBlank @TrimmedLength(min = 1, max = 40) String> causeTags,
    @NotNull @Positive Long organizerId
) {}

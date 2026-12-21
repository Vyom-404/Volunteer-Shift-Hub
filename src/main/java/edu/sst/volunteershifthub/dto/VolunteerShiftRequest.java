package edu.sst.volunteershifthub.dto;
import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
public record VolunteerShiftRequest(
    @NotBlank @Size(max = 255) String title,
    @NotBlank @Size(max = 4000) String description,
    @NotNull List<@NotBlank @Size(max = 100) String> causeTags,
    @NotNull @Positive Long organizerId
) {}

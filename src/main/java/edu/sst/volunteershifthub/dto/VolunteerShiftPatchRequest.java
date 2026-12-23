package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;

public record VolunteerShiftPatchRequest(
    @JsonSetter(nulls = Nulls.FAIL) @Pattern(regexp = ".*\\S.*") @TrimmedLength(min = 2, max = 100) String title,
    @JsonSetter(nulls = Nulls.FAIL) @Pattern(regexp = ".*\\S.*") @TrimmedLength(min = 5, max = 1000) String description,
    @JsonSetter(nulls = Nulls.FAIL) @Size(max = 10) List<@NotBlank @TrimmedLength(min = 1, max = 40) String> causeTags,
    @JsonSetter(nulls = Nulls.FAIL) @Positive Long organizerId
) {}

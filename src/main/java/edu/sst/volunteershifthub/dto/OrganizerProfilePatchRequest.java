package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;

public record OrganizerProfilePatchRequest(
    @JsonSetter(nulls = Nulls.FAIL) @Pattern(regexp = ".*\\S.*") @TrimmedLength(min = 2, max = 100) String organizationName,
    @JsonSetter(nulls = Nulls.FAIL) @Email @Size(max = 254) String contactEmail,
    @JsonSetter(nulls = Nulls.FAIL) @Pattern(regexp = ".*\\S.*") @TrimmedLength(min = 5, max = 1000) String mission,
    @JsonSetter(nulls = Nulls.FAIL) @Size(max = 10) List<@NotBlank @TrimmedLength(min = 1, max = 40) String> causes
) {}

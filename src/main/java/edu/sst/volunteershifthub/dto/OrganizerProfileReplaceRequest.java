package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record OrganizerProfileReplaceRequest(
    @NotBlank @TrimmedLength(min = 2, max = 100) String organizationName,
    @NotBlank @Email @Size(max = 254) String contactEmail,
    @NotBlank @TrimmedLength(min = 5, max = 1000) String mission,
    @NotNull @Size(max = 10) List<@NotBlank @TrimmedLength(min = 1, max = 40) String> causes
) {}

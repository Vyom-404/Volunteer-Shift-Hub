package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record OrganizerProfileReplaceRequest(
    @NotBlank @Size(max = 255) String organizationName,
    @NotBlank @Email @Size(max = 320) String contactEmail,
    @NotBlank @Size(max = 4000) String mission,
    @NotNull List<@NotBlank @Size(max = 100) String> causes
) {}

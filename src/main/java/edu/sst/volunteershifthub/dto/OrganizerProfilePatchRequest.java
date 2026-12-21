package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

public record OrganizerProfilePatchRequest(
    @NotBlank @Size(max = 255) String organizationName,
    @NotBlank @Email @Size(max = 320) String contactEmail,
    @NotBlank @Size(max = 4000) String mission,
    List<@NotBlank @Size(max = 100) String> causes
) {}

package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import java.util.List;

public record OrganizerProfilePatchRequest(
    @Pattern(regexp = ".*\\S.*") @Size(max = 255) String organizationName,
    @Email @Size(max = 320) String contactEmail,
    @Pattern(regexp = ".*\\S.*") @Size(max = 4000) String mission,
    List<@NotBlank @Size(max = 100) String> causes
) {}

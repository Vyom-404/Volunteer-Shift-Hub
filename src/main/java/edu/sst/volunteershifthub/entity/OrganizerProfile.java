package edu.sst.volunteershifthub.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class OrganizerProfile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 255)
    private String organizationName;
    @Column(nullable = false, unique = true, length = 320)
    private String contactEmail;
    @Column(length = 4000)
    private String mission;
    @ElementCollection
    @CollectionTable(name = "organizer_cause_tags", joinColumns = @JoinColumn(name = "organizer_id"), indexes = @Index(name = "idx_organizer_cause_tag", columnList = "cause_tag"))
    @Column(name = "cause_tag", nullable = false)
    private List<String> causes = new ArrayList<>();
    @OneToMany(mappedBy = "organizer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VolunteerShift> shifts = new ArrayList<>();

    protected OrganizerProfile() {}
    public OrganizerProfile(String organizationName, String contactEmail, String mission, List<String> causes) {
        this.organizationName = organizationName; this.contactEmail = contactEmail; this.mission = mission;
        if (causes != null) this.causes = new ArrayList<>(causes);
    }
    public Long getId() { return id; }
    public String getOrganizationName() { return organizationName; }
    public void setOrganizationName(String organizationName) { this.organizationName = organizationName; }
    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public String getMission() { return mission; }
    public void setMission(String mission) { this.mission = mission; }
    public List<String> getCauses() { return causes; }
    public void setCauses(List<String> causes) { this.causes = causes == null ? new ArrayList<>() : new ArrayList<>(causes); }
    public List<VolunteerShift> getShifts() { return shifts; }
}

package edu.sst.volunteershifthub.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class VolunteerShift {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 255)
    private String title;
    @Column(nullable = false, length = 4000)
    private String description;
    @ElementCollection
    @CollectionTable(name = "volunteer_shift_cause_tags", joinColumns = @JoinColumn(name = "shift_id"), indexes = @Index(name = "idx_volunteer_shift_cause_tag", columnList = "cause_tag"))
    @Column(name = "cause_tag", nullable = false)
    private List<String> causeTags = new ArrayList<>();
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organizer_id", nullable = false)
    private OrganizerProfile organizer;

    protected VolunteerShift() {}
    public VolunteerShift(String title, String description, List<String> causeTags, OrganizerProfile organizer) {
        this.title = title; this.description = description; this.organizer = organizer;
        if (causeTags != null) this.causeTags = new ArrayList<>(causeTags);
    }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<String> getCauseTags() { return causeTags; }
    public void setCauseTags(List<String> causeTags) { this.causeTags = causeTags == null ? new ArrayList<>() : new ArrayList<>(causeTags); }
    public OrganizerProfile getOrganizer() { return organizer; }
    public void setOrganizer(OrganizerProfile organizer) { this.organizer = organizer; }
}

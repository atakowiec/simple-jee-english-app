package pl.atakowiec.englishapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "word")
@Getter
@Setter
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String wordEn;

    @Column(nullable = false)
    private String wordPl;

    @Column
    private String baseWordEn;

    @Column(length = 1023)
    private String definitionEn;

    @Column
    private String type;

    @ElementCollection
    @CollectionTable(name = "word_tags", joinColumns = @JoinColumn(name = "word_id"))
    @Column(name = "tag")
    private List<String> tags = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "word_examples", joinColumns = @JoinColumn(name = "word_id"))
    @Column(name = "example")
    private List<String> examples = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "word_other_forms", joinColumns = @JoinColumn(name = "word_id"))
    @Column(name = "other_form")
    private List<String> otherForms = new ArrayList<>();

    @Column(nullable = false)
    private Boolean banned = false;

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WordLearnEntry> learnStatuses = new ArrayList<>();
}

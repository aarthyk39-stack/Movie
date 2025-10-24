package com.tekpyramid.Movie.Entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@Builder
@Entity
public class Language {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "language_id")
    private int languageId;
    @Column(name = "language_name")
    private String languageName;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "languages")
    @JsonIgnore
    private List<Movie>movies;

}

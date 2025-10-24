package com.tekpyramid.Movie.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Fetch;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@Builder
@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "movie_Id")
    private int movieId;
    @Column(name ="title")
    private String title;
    @Column(name = "industry")
    private String industry;
    @Column(name = "release_year")
    private int releaseYear;
    @Column(name = "imdb_rating")
    private double imdbRating;
    @Column(name = "studio")
    private String studio;

    @JoinTable(name = "movie_actor" , joinColumns = @JoinColumn(name = "movie_id"),inverseJoinColumns = @JoinColumn(name = "actor_id"))
    @ManyToMany(cascade = CascadeType.ALL)
    private List<Actor> actors;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "language_id")
    private Language languages;

    @OneToOne(cascade = CascadeType.ALL , mappedBy = "movies")
    private Financial financials;


}

package com.tekpyramid.Movie.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@Builder
@Entity
public class Financial {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "financial_id")
    private int financialId;
    @Column(name = "budjet")
    private double budjet;
    @Column(name = "revenue")
    private double revenue;
    @Column(name = "unit")
    private String unit;
    @Column(name = "currency")
    private String currency;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "movies_id")
    @JsonIgnore
    private Movie movies;
}

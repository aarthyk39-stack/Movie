package com.tekpyramid.Movie.Repository;

import com.tekpyramid.Movie.Entity.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ActorRepository extends JpaRepository<Actor,Integer> {
    void delete(Actor actor);

    Optional<Actor> findByactorName(String actorName);
}

package com.tekpyramid.Movie.Repository;

import com.tekpyramid.Movie.Entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LanguageRepository extends JpaRepository<Language,Integer>{
    void delete(Language language);




    Optional<Language> findByLanguageName(String languageName);
}



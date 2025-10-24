package com.tekpyramid.Movie.Service;

import com.tekpyramid.Movie.DTO.MovieInfoDTO;
import com.tekpyramid.Movie.Entity.Actor;
import com.tekpyramid.Movie.Entity.Financial;
import com.tekpyramid.Movie.Entity.Language;
import com.tekpyramid.Movie.Entity.Movie;
import com.tekpyramid.Movie.Exception.DuplicateRecordException;
import com.tekpyramid.Movie.Repository.ActorRepository;
import com.tekpyramid.Movie.Repository.FinancialRepository;
import com.tekpyramid.Movie.Repository.LanguageRepository;
import com.tekpyramid.Movie.Repository.MovieRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    public MovieRepository movieRepository;

    @Autowired
    public ActorRepository actorRepository;

    @Autowired
    public FinancialRepository financialRepository;

    @Autowired
    public LanguageRepository languageRepository;



    @Override
    public String save(Movie movie) {

        Language inputLanguage = movie.getLanguages();
        Optional<Language> existingLang = languageRepository.findByLanguageName(inputLanguage.getLanguageName());
        existingLang.ifPresent(movie::setLanguages);


        Financial financial = movie.getFinancials();
        financial.setMovies(movie);


        List<Actor> inputActors = movie.getActors();
        List<Actor> finalActors = new ArrayList<>();

        for (Actor actor : inputActors) {
            Optional<Actor> existingActor = actorRepository.findByactorName(actor.getActorName());

            if (existingActor.isPresent()) {

                Actor dbActor = existingActor.get();
                List<Movie> moviesList = dbActor.getMovies();
                if (moviesList == null) {
                    moviesList = new ArrayList<>();
                }


                if (!moviesList.contains(movie)) {
                    moviesList.add(movie);
                }
                dbActor.setMovies(moviesList);
                finalActors.add(dbActor);
            } else {

                actor.setMovies(new ArrayList<>(List.of(movie)));
                finalActors.add(actor);
            }
        }

        movie.setActors(finalActors);

        int movieId = movieRepository.save(movie).getMovieId();

        return "Movie saved successfully! ID: " + movieId;
    }


    @Override
    public String update(Movie movie, int id) {
        Optional<Movie> existingMovieOpt = movieRepository.findById(id);
        if (existingMovieOpt.isEmpty()) {
            return "Movie with ID " + id + " not found!";
        }

        Movie existingMovie = existingMovieOpt.get();


        existingMovie.setTitle(movie.getTitle());
        existingMovie.setIndustry(movie.getIndustry());
        existingMovie.setReleaseYear(movie.getReleaseYear());
        existingMovie.setImdbRating(movie.getImdbRating());
        existingMovie.setStudio(movie.getStudio());


        Language inputLang = movie.getLanguages();
        if (inputLang != null) {
            Optional<Language> existingLang = languageRepository.findByLanguageName(inputLang.getLanguageName());
            if (existingLang.isPresent()) {
                existingMovie.setLanguages(existingLang.get());
            } else {
                existingMovie.setLanguages(inputLang);
            }
        }


        Financial inputFinancial = movie.getFinancials();
        if (inputFinancial != null) {
            Financial existingFinancial = existingMovie.getFinancials();

            if (existingFinancial == null) {


                inputFinancial.setMovies(existingMovie);
                existingMovie.setFinancials(inputFinancial);
            } else {

                existingFinancial.setBudjet(inputFinancial.getBudjet());
                existingFinancial.setRevenue(inputFinancial.getRevenue());
                existingFinancial.setUnit(inputFinancial.getUnit());
                existingFinancial.setCurrency(inputFinancial.getCurrency());
            }
        }


        List<Actor> updatedActors = new ArrayList<>();
        for (Actor inputActor : movie.getActors()) {

            Optional<Actor> existingActorOpt = actorRepository.findByactorName(inputActor.getActorName());
            Actor actorToUse;

            if (existingActorOpt.isPresent()) {
                actorToUse = existingActorOpt.get();
            } else {
                actorToUse = inputActor;
            }


            List<Movie> actorMovies = actorToUse.getMovies();
            if (actorMovies == null) {
                actorMovies = new ArrayList<>();
            }

            if (!actorMovies.contains(existingMovie)) {
                actorMovies.add(existingMovie);
            }

            actorToUse.setMovies(actorMovies);
            updatedActors.add(actorToUse);
        }

        existingMovie.setActors(updatedActors);


        movieRepository.save(existingMovie);

        return "Movie (ID: " + id + ") updated successfully!";
    }



    @Override
    public List<MovieInfoDTO> findBytitleContainingIgnoreCase(String title) {


        List<Movie> movies = movieRepository.findBytitleContainingIgnoreCase(title);

        if (movies.isEmpty()) {
            throw new RuntimeException("No movies found with this match");
        }

        return movies.stream().map(movie -> {
            MovieInfoDTO movieInfo = new MovieInfoDTO();
            BeanUtils.copyProperties(movie, movieInfo);
            return movieInfo;
        }).collect(Collectors.toList());
    }

    @Override
    public String deleteMovieById(int movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + movieId));


        Language language = movie.getLanguages();
        if (language != null) {
            movie.setLanguages(null);


            List<Movie> moviesWithLang = movieRepository.findAll()
                    .stream()
                    .filter(m -> m.getLanguages() != null && m.getLanguages().getLanguageId() == language.getLanguageId())
                    .toList();

            if (moviesWithLang.isEmpty()) {
                languageRepository.delete(language);
            }
        }


        if (movie.getActors() != null) {
            for (Actor actor : movie.getActors()) {
                List<Movie> actorMovies = actor.getMovies();
                actorMovies.remove(movie);


                if (actorMovies.isEmpty()) {
                    actorRepository.delete(actor);
                }
            }
            movie.getActors().clear();
        }


        Financial financial = movie.getFinancials();
        if (financial != null) {
            financial.setMovies(null);
            movie.setFinancials(null);
            financialRepository.delete(financial);
        }


        movieRepository.delete(movie);

        return "Movie deleted successfully with id: " + movieId;

    }




}

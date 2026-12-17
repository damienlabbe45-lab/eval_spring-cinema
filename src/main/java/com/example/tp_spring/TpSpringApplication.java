package com.example.tp_spring;

import dao.AdressRepository;
import dao.CinemaRepository;
import dao.MovieRepository;
import dao.MovieScheduleRepository;
import dao.MovieTheaterRepository;
import entities.Cinema;
import entities.Movie;
import entities.MovieTheater;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Classe principale de l'application Spring Boot **Distopia**.
 * Configure le scan des packages ({@code controller}, {@code service}, {@code entities}, {@code dao}),
 * charge les variables d'environnement depuis un fichier {@code .env} si présent et initialise
 * un jeu de données de démonstration au démarrage via {@link CommandLineRunner}.
 */
@SpringBootApplication(scanBasePackages = {"com.example.tp_spring", "controller", "service"})
@EntityScan(basePackages = "entities")
@EnableJpaRepositories(basePackages = "dao")
public class TpSpringApplication implements CommandLineRunner {

    private final AdressRepository adressRepository;
    private final CinemaRepository cinemaRepository;
    private final MovieRepository movieRepository;
    private final MovieTheaterRepository movieTheaterRepository;
    private final MovieScheduleRepository movieScheduleRepository;

    /**
     * Injecte les dépôts nécessaires à l'initialisation des données au démarrage.
     *
     * @param adressRepository       dépôt des adresses
     * @param cinemaRepository       dépôt des cinémas
     * @param movieRepository        dépôt des films
     * @param movieTheaterRepository dépôt des salles de cinéma
     * @param movieScheduleRepository dépôt des séances
     */
    public TpSpringApplication(AdressRepository adressRepository,
                               CinemaRepository cinemaRepository,
                               MovieRepository movieRepository,
                               MovieTheaterRepository movieTheaterRepository,
                               MovieScheduleRepository movieScheduleRepository) {
        this.adressRepository = adressRepository;
        this.cinemaRepository = cinemaRepository;
        this.movieRepository = movieRepository;
        this.movieTheaterRepository = movieTheaterRepository;
        this.movieScheduleRepository = movieScheduleRepository;
    }

    /**
     * Point d'entrée de l'application : charge le fichier {@code .env} puis démarre le contexte Spring Boot.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {
        loadDotEnv();
        SpringApplication.run(TpSpringApplication.class, args);
    }

    /**
     * Charge les paires clé/valeur d'un fichier {@code .env} dans les propriétés système
     * si elles ne sont pas déjà définies dans l'environnement ou les propriétés système.
     */
    private static void loadDotEnv() {
        List<Path> candidates = List.of(
                Path.of(".env"),
                Path.of("tp_Spring/.env"),
                Path.of("tp_spring/.env")
        );

        for (Path path : candidates) {
            if (Files.isRegularFile(path)) {
                try {
                    for (String line : Files.readAllLines(path)) {
                        String trimmed = line.trim();
                        if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                            continue;
                        }
                        int idx = trimmed.indexOf('=');
                        if (idx > 0) {
                            String key = trimmed.substring(0, idx).trim();
                            String value = trimmed.substring(idx + 1).trim();
                            if ((value.startsWith("\"") && value.endsWith("\""))
                                    || (value.startsWith("'") && value.endsWith("'"))) {
                                value = value.substring(1, value.length() - 1);
                            }
                            if (System.getProperty(key) == null && System.getenv(key) == null) {
                                System.setProperty(key, value);
                            }
                        }
                    }
                    break;
                } catch (Exception ignored) {
                }
            }
        }
    }

    /**
     * Insère des données initiales (adresses, cinémas, films, salles et séances futures)
     * au démarrage de l'application si elles ne sont pas déjà présentes.
     *
     * @param strings arguments passés à l'exécution de {@link CommandLineRunner}
     */
    @Override
    public void run(String... strings) {
        adressRepository.insertAdress("Paris", "25 rue des ulcères", "75100");
        adressRepository.insertAdress("Toulouse", "25 rue Jean Moulin", "31500");
        adressRepository.insertAdress("Brest", "25 rue des Martyrs", "98765");
        adressRepository.insertAdress("Bagnac", "25 rue Général De Gaulle", "75456");
        adressRepository.insertAdress("Lyon", "12 rue de la République", "69002");
        adressRepository.insertAdress("Marseille", "48 avenue du Prado", "13008");
        adressRepository.insertAdress("Nantes", "9 place Royale", "44000");
        adressRepository.insertAdress("Strasbourg", "17 rue du Vieux-Marché-aux-Poissons", "67000");
        adressRepository.insertAdress("Lille", "31 rue Faidherbe", "59800");
        adressRepository.insertAdress("Bordeaux", "64 cours de l'Intendance", "33000");
        adressRepository.insertAdress("Rennes", "14 rue Saint-Michel", "35000");
        adressRepository.insertAdress("Montpellier", "22 place de la Comédie", "34000");

        cinemaRepository.insertCinema("Cinéma Toulouse", 1L);
        cinemaRepository.insertCinema("Cinéma Paris", 2L);
        cinemaRepository.insertCinema("Cinéma Bagnac", 4L);
        cinemaRepository.insertCinema("Cinéma Brest", 3L);

        movieRepository.insertMovie("Inception", 148);
        movieRepository.insertMovie("Interstellar", 169);
        movieRepository.insertMovie("Dune", 155);
        movieRepository.insertMovie("Parasite", 132);
        movieRepository.insertMovie("Akira", 124);
        movieRepository.insertMovie("Blade Runner 2049", 164);

        List<Cinema> cinemas = cinemaRepository.findAll();
        if (!cinemas.isEmpty()) {
            for (Cinema cinema : cinemas) {
                movieTheaterRepository.insertMovie("Salle 1", 120, cinema.getCinemaID());
                movieTheaterRepository.insertMovie("Salle 2", 85, cinema.getCinemaID());
            }
        }

        List<Movie> movies = movieRepository.findAll();
        List<MovieTheater> theaters = movieTheaterRepository.findAll();

        if (!movies.isEmpty() && !theaters.isEmpty()) {
            LocalDateTime baseSchedule = LocalDateTime.now().plusDays(20).withHour(22).withMinute(27).withSecond(0).withNano(0);

            for (int i = 0; i < movies.size(); i++) {
                Movie movie = movies.get(i);
                MovieTheater theater1 = theaters.get(i % theaters.size());
                MovieTheater theater2 = theaters.get((i + 1) % theaters.size());

                movieScheduleRepository.insertMovieSchedule(
                        movie.getMovieId(),
                        theater1.getMovieTheaterId(),
                        baseSchedule.plusHours(i * 2L)
                );
                movieScheduleRepository.insertMovieSchedule(
                        movie.getMovieId(),
                        theater2.getMovieTheaterId(),
                        baseSchedule.plusDays(1).plusHours(i)
                );
            }
        }
    }
}
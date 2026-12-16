package com.example.tp_spring;

import dao.AdressRepository;
import dao.CinemaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;



@SpringBootApplication(scanBasePackages = {"com.example.tp_spring", "controller", "service"})
@EntityScan(basePackages = "entities")
@EnableJpaRepositories(basePackages = "dao")
public class TpSpringApplication implements CommandLineRunner {

    private final AdressRepository adressRepository;
    private final CinemaRepository cinemaRepository;

    public TpSpringApplication(AdressRepository adressRepository, CinemaRepository cinemaRepository) {
        this.adressRepository = adressRepository;
        this.cinemaRepository = cinemaRepository;
    }

    public static void main(String[] args) {
        loadDotEnv();

        SpringApplication.run(TpSpringApplication.class, args);
    }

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
    }

}

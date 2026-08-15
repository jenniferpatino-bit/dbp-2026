package com.example.week1lab2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class Week1Lab2Application {
    public static final List<MarvelCharacter> characters = new ArrayList<>();

    static {
        characters.add(new MarvelCharacter(
                1L,
                "Spider-Man",
                "Peter Parker",
                "Avengers",
                "Amazing Fantasy #15 (1962)",
                "Wall-crawling, web-shooting, spider-sense",
                "Bitten by radioactive spider"
        ));
        characters.add(new MarvelCharacter(
                2L,
                "Iron Man",
                "Tony Stark",
                "Avengers",
                "Tales of Suspense #39 (1963)",
                "Powered armor suit, genius intellect",
                "Built suit to escape captivity"
        ));
        characters.add(new MarvelCharacter(
                3L,
                "Captain America",
                "Steve Rogers",
                "Avengers",
                "Captain America Comics #1 (1941)",
                "Super soldier serum, shield",
                "Enhanced by super soldier serum"
        ));
        characters.add(new MarvelCharacter(
                4L,
                "Thor",
                "Thor Odinson",
                "Avengers",
                "Journey into Mystery #83 (1962)",
                "Lightning, super strength, Mjolnir",
                "Asgardian god of thunder"
        ));

        characters.add(new MarvelCharacter(
                5L,
                "Black Widow",
                "Natasha Romanoff",
                "Avengers",
                "Tales of Suspense #52 (1964)",
                "Master spy, martial arts",
                "Trained assassin and spy"
        ));

        characters.add(new MarvelCharacter(
                6L,
                "Hulk",
                "Bruce Banner",
                "Avengers",
                "The Incredible Hulk #1 (1962)",
                "Super strength, invulnerability",
                "Gamma radiation accident"
        ));

        characters.add(new MarvelCharacter(
                7L,
                "Doctor Strange",
                "Stephen Strange",
                "Defenders",
                "Strange Tales #110 (1963)",
                "Magic, mystical arts",
                "Former surgeon turned Sorcerer Supreme"
        ));

        characters.add(new MarvelCharacter(
                8L,
                "Wolverine",
                "James Logan Howlett",
                "X-Men",
                "The Incredible Hulk #180 (1974)",
                "Healing factor, adamantium claws",
                "Mutant with enhanced senses"
        ));

        characters.add(new MarvelCharacter(
                9L,
                "Storm",
                "Ororo Munroe",
                "X-Men",
                "Giant-Size X-Men #1 (1975)",
                "Weather control",
                "Mutant with weather manipulation"
        ));

        characters.add(new MarvelCharacter(
                10L,
                "Deadpool",
                "Wade Wilson",
                "X-Force",
                "The New Mutants #98 (1991)",
                "Healing factor, skilled marksman",
                "Former mercenary with accelerated healing"
        ));
    }
    public static void main(String[] args) {
        SpringApplication.run(Week1Lab2Application.class, args);
    }

}

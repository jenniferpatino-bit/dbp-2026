package com.example.week1lab2;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/characters")
public class MarvelCharacterController {

    @GetMapping
    public List<MarvelCharacter> getAllCharacters(
            @RequestParam(required = false) String team,
            @RequestParam(required = false) String name) {

        return Week1Lab2Application.characters.stream()
                .filter(c -> team == null || c.getTeam().equalsIgnoreCase(team))
                .filter(c -> name == null || c.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }


    @GetMapping("/{id}")
    public MarvelCharacter getCharacterById(@PathVariable Long id) {
        return Week1Lab2Application.characters.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    @PostMapping
    public MarvelCharacter createCharacter(@RequestBody MarvelCharacter character) {
        character.setId((long) (Week1Lab2Application.characters.size() + 1));
        Week1Lab2Application.characters.add(character);
        return character;
    }
    @PutMapping("/{id}")
    public MarvelCharacter updateCharacter(
            @PathVariable Long id,
            @RequestBody MarvelCharacter updatedCharacter) {

        for (int i = 0; i < Week1Lab2Application.characters.size(); i++) {
            if (Week1Lab2Application.characters.get(i).getId().equals(id)) {
                updatedCharacter.setId(id);
                Week1Lab2Application.characters.set(i, updatedCharacter);
                return updatedCharacter;
            }
        }

        return null;
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCharacter(@PathVariable Long id) {
        boolean deleted = Week1Lab2Application.characters
                .removeIf(c -> c.getId().equals(id));

        if (deleted) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
    @GetMapping("/team/{team}")
    public List<MarvelCharacter> getCharactersByTeam(@PathVariable String team) {
        return Week1Lab2Application.characters.stream()
                .filter(c -> c.getTeam().equalsIgnoreCase(team))
                .toList();
    }
}
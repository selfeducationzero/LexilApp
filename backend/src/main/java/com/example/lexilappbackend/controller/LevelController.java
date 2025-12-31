package com.example.lexilappbackend.controller;

import com.example.lexilappbackend.entity.Level;
import com.example.lexilappbackend.service.LevelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/levels")
@Tag(name = "Levels", description = "Level management APIs")
public class LevelController {

    @Autowired
    private LevelService levelService;

    @GetMapping
    @Operation(summary = "Get all levels")
    public List<Level> getAllLevels() {
        return levelService.getAllLevels();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get level by ID")
    public ResponseEntity<Level> getLevelById(@PathVariable Long id) {
        return levelService.getLevelById(id)
                .map(level -> ResponseEntity.ok(level))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create a new level")
    public Level createLevel(@RequestBody CreateLevelRequest request) {
        return levelService.createLevel(request.getName(), request.getDescription());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update level")
    public ResponseEntity<Level> updateLevel(@PathVariable Long id, @RequestBody UpdateLevelRequest request) {
        return levelService.getLevelById(id)
                .map(level -> {
                    level.setName(request.getName());
                    level.setDescription(request.getDescription());
                    return ResponseEntity.ok(levelService.saveLevel(level));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete level")
    public ResponseEntity<Void> deleteLevel(@PathVariable Long id) {
        if (levelService.getLevelById(id).isPresent()) {
            levelService.deleteLevel(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    public static class CreateLevelRequest {
        private String name;
        private String description;

        // getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    public static class UpdateLevelRequest {
        private String name;
        private String description;

        // getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }
}

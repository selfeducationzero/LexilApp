package com.example.lexilappbackend.controller;

import com.example.lexilappbackend.entity.Word;
import com.example.lexilappbackend.service.LevelService;
import com.example.lexilappbackend.service.WordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/words")
@Tag(name = "Words", description = "Word management APIs")
public class WordController {

    @Autowired
    private WordService wordService;

    @Autowired
    private LevelService levelService;

    @GetMapping
    @Operation(summary = "Get all words")
    public List<Word> getAllWords() {
        return wordService.getAllWords();
    }

    @GetMapping("/level/{levelId}")
    @Operation(summary = "Get words by level ID")
    public List<Word> getWordsByLevelId(@PathVariable Long levelId) {
        return wordService.getWordsByLevelId(levelId);
    }

    @GetMapping("/due")
    @Operation(summary = "Get words due for review")
    public List<Word> getWordsDueForReview() {
        return wordService.getWordsDueForReview();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get word by ID")
    public ResponseEntity<Word> getWordById(@PathVariable Long id) {
        return wordService.getWordById(id)
                .map(word -> ResponseEntity.ok(word))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create a new word")
    public ResponseEntity<Word> createWord(@RequestBody CreateWordRequest request) {
        return levelService.getLevelById(request.getLevelId())
                .map(level -> {
                    Word word = new Word(request.getRussian(), request.getEnglish(),
                            request.getTranscription(), request.getExampleRussian(),
                            request.getExampleEnglish(), level);
                    return ResponseEntity.ok(wordService.saveWord(word));
                })
                .orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update word")
    public ResponseEntity<Word> updateWord(@PathVariable Long id, @RequestBody UpdateWordRequest request) {
        return wordService.getWordById(id)
                .map(word -> {
                    word.setRussian(request.getRussian());
                    word.setEnglish(request.getEnglish());
                    word.setTranscription(request.getTranscription());
                    word.setExampleRussian(request.getExampleRussian());
                    word.setExampleEnglish(request.getExampleEnglish());
                    return ResponseEntity.ok(wordService.saveWord(word));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/review")
    @Operation(summary = "Update word after review")
    public ResponseEntity<Void> reviewWord(@PathVariable Long id, @RequestParam int quality) {
        return wordService.getWordById(id)
                .map(word -> {
                    wordService.updateWordAfterReview(word, quality);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete word")
    public ResponseEntity<Void> deleteWord(@PathVariable Long id) {
        if (wordService.getWordById(id).isPresent()) {
            wordService.deleteWord(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    public static class CreateWordRequest {
        private String russian;
        private String english;
        private String transcription;
        private String exampleRussian;
        private String exampleEnglish;
        private Long levelId;

        // getters and setters
        public String getRussian() { return russian; }
        public void setRussian(String russian) { this.russian = russian; }
        public String getEnglish() { return english; }
        public void setEnglish(String english) { this.english = english; }
        public String getTranscription() { return transcription; }
        public void setTranscription(String transcription) { this.transcription = transcription; }
        public String getExampleRussian() { return exampleRussian; }
        public void setExampleRussian(String exampleRussian) { this.exampleRussian = exampleRussian; }
        public String getExampleEnglish() { return exampleEnglish; }
        public void setExampleEnglish(String exampleEnglish) { this.exampleEnglish = exampleEnglish; }
        public Long getLevelId() { return levelId; }
        public void setLevelId(Long levelId) { this.levelId = levelId; }
    }

    public static class UpdateWordRequest {
        private String russian;
        private String english;
        private String transcription;
        private String exampleRussian;
        private String exampleEnglish;

        // getters and setters
        public String getRussian() { return russian; }
        public void setRussian(String russian) { this.russian = russian; }
        public String getEnglish() { return english; }
        public void setEnglish(String english) { this.english = english; }
        public String getTranscription() { return transcription; }
        public void setTranscription(String transcription) { this.transcription = transcription; }
        public String getExampleRussian() { return exampleRussian; }
        public void setExampleRussian(String exampleRussian) { this.exampleRussian = exampleRussian; }
        public String getExampleEnglish() { return exampleEnglish; }
        public void setExampleEnglish(String exampleEnglish) { this.exampleEnglish = exampleEnglish; }
    }
}

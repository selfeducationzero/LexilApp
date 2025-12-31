package com.example.lexilappbackend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "words")
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String russian;

    @Column(nullable = false)
    private String english;

    @Column
    private String transcription;

    @Column
    private String exampleRussian;

    @Column
    private String exampleEnglish;

    @ManyToOne
    @JoinColumn(name = "level_id", nullable = false)
    private Level level;

    @Column
    private LocalDateTime nextReviewDate;

    @Column
    private Integer reviewInterval; // in days

    @Column
    private Integer easeFactor;

    // Constructors, getters, setters

    public Word() {}

    public Word(String russian, String english, String transcription, String exampleRussian, String exampleEnglish, Level level) {
        this.russian = russian;
        this.english = english;
        this.transcription = transcription;
        this.exampleRussian = exampleRussian;
        this.exampleEnglish = exampleEnglish;
        this.level = level;
        this.nextReviewDate = LocalDateTime.now();
        this.reviewInterval = 1;
        this.easeFactor = 250; // default ease factor in Anki-like systems
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRussian() {
        return russian;
    }

    public void setRussian(String russian) {
        this.russian = russian;
    }

    public String getEnglish() {
        return english;
    }

    public void setEnglish(String english) {
        this.english = english;
    }

    public String getTranscription() {
        return transcription;
    }

    public void setTranscription(String transcription) {
        this.transcription = transcription;
    }

    public String getExampleRussian() {
        return exampleRussian;
    }

    public void setExampleRussian(String exampleRussian) {
        this.exampleRussian = exampleRussian;
    }

    public String getExampleEnglish() {
        return exampleEnglish;
    }

    public void setExampleEnglish(String exampleEnglish) {
        this.exampleEnglish = exampleEnglish;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public LocalDateTime getNextReviewDate() {
        return nextReviewDate;
    }

    public void setNextReviewDate(LocalDateTime nextReviewDate) {
        this.nextReviewDate = nextReviewDate;
    }

    public Integer getReviewInterval() {
        return reviewInterval;
    }

    public void setReviewInterval(Integer reviewInterval) {
        this.reviewInterval = reviewInterval;
    }

    public Integer getEaseFactor() {
        return easeFactor;
    }

    public void setEaseFactor(Integer easeFactor) {
        this.easeFactor = easeFactor;
    }
}

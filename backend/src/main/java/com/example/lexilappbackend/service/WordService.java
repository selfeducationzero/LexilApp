package com.example.lexilappbackend.service;

import com.example.lexilappbackend.entity.Word;
import com.example.lexilappbackend.repository.WordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class WordService {

    @Autowired
    private WordRepository wordRepository;

    public List<Word> getAllWords() {
        return wordRepository.findAll();
    }

    public List<Word> getWordsByLevelId(Long levelId) {
        return wordRepository.findByLevelId(levelId);
    }

    public Optional<Word> getWordById(Long id) {
        return wordRepository.findById(id);
    }

    public Word saveWord(Word word) {
        return wordRepository.save(word);
    }

    public void deleteWord(Long id) {
        wordRepository.deleteById(id);
    }

    public List<Word> getWordsDueForReview() {
        return wordRepository.findWordsDueForReview(LocalDateTime.now());
    }

    // Spaced repetition logic
    public void updateWordAfterReview(Word word, int quality) {
        // quality: 0-5, 0=complete blackout, 5=perfect response
        int easeFactor = word.getEaseFactor();
        int interval = word.getReviewInterval();

        if (quality >= 3) {
            if (interval == 1) {
                interval = 6;
            } else {
                interval = (int) Math.round(interval * (easeFactor / 100.0));
            }
        } else {
            interval = 1;
        }

        easeFactor = Math.max(130, easeFactor + (5 - quality) * 20);

        word.setReviewInterval(interval);
        word.setEaseFactor(easeFactor);
        word.setNextReviewDate(LocalDateTime.now().plusDays(interval));
        wordRepository.save(word);
    }
}

package com.example.lexilappbackend.service;

import com.example.lexilappbackend.entity.Level;
import com.example.lexilappbackend.repository.LevelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LevelService {

    @Autowired
    private LevelRepository levelRepository;

    public List<Level> getAllLevels() {
        return levelRepository.findAll();
    }

    public Optional<Level> getLevelById(Long id) {
        return levelRepository.findById(id);
    }

    public Level saveLevel(Level level) {
        level.setUpdatedAt(LocalDateTime.now());
        return levelRepository.save(level);
    }

    public Level createLevel(String name, String description) {
        Level level = new Level(name, description);
        return levelRepository.save(level);
    }

    public void deleteLevel(Long id) {
        levelRepository.deleteById(id);
    }
}

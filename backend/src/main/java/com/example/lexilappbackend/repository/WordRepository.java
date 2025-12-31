package com.example.lexilappbackend.repository;

import com.example.lexilappbackend.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WordRepository extends JpaRepository<Word, Long> {
    List<Word> findByLevelId(Long levelId);

    @Query("SELECT w FROM Word w WHERE w.nextReviewDate <= :now ORDER BY w.nextReviewDate ASC")
    List<Word> findWordsDueForReview(@Param("now") LocalDateTime now);
}

package com.flashcards.backend.flashcard;


import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface FlashcardRepository extends JpaRepository<Flashcard, Long> {
    List<Flashcard> findByDeckId(Long id);
    void deleteByDeckId(Long id);
    List<Flashcard> findByDeckIdAndDueDateLessThanEqualOrderByDueDate(Long deckId, LocalDate date);
}

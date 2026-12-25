package com.flashcards.backend.flashcard.dto;

import com.flashcards.backend.flashcard.Flashcard;

import java.time.LocalDate;

public record FlashcardResponse(
        Long id,
        String question,
        String answer,
        Long deckId,
        LocalDate dueDate,
        int intervalDays
) {
}
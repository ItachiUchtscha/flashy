package com.flashcards.backend.flashcard.dto;

public record FlashcardResponse(
        Long id,
        String question,
        String answer
) {
}
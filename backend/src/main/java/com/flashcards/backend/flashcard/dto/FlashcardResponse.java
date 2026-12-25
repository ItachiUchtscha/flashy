package com.flashcards.backend.flashcard.dto;

import com.flashcards.backend.flashcard.Flashcard;

public record FlashcardResponse(
        Long id,
        String question,
        String answer,
        Long deckId
) {
}
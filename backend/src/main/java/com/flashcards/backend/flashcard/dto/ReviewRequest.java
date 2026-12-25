package com.flashcards.backend.flashcard.dto;

import com.flashcards.backend.flashcard.Rating;
import jakarta.validation.constraints.NotNull;

public record ReviewRequest(
        @NotNull Rating rating
) {
}

package com.flashcards.backend.flashcard.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FlashcardRequest (
    @NotBlank String question,
    @NotBlank String answer
){}

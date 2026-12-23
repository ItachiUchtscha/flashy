package com.flashcards.backend.deck.dto;

import jakarta.validation.constraints.NotBlank;

public record DeckRequest(
        @NotBlank String name
) {}

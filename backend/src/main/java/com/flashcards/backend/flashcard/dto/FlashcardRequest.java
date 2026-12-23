package com.flashcards.backend.flashcard.dto;

public record FlashcardRequest (
    String question,
    String answer
){}

package com.flashcards.backend.flashcard;

import com.flashcards.backend.deck.Deck;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FlashcardTest {
    private final LocalDate today = LocalDate.of(2026, 1, 1);
    private final Flashcard card = new Flashcard("Q", "A", new Deck("test"));

    @Test
    void good(){
        card.review(Rating.GOOD, today);
        assertEquals(1, card.getIntervalDays());
        card.review(Rating.GOOD, today);
        assertEquals(3, card.getIntervalDays());
        card.review(Rating.GOOD, today);
        assertEquals(8, card.getIntervalDays());
        assertEquals(today.plusDays(8), card.getDueDate());
    }

    @Test
    void hard() {
        card.review(Rating.HARD, today);
        assertEquals(1, card.getIntervalDays());
        card.review(Rating.HARD, today);
        assertEquals(2, card.getIntervalDays());
        assertEquals(2.2, card.getEaseFactor(), 0.001);
    }

    @Test
    void easy() {
        card.review(Rating.EASY, today);
        assertEquals(2, card.getIntervalDays());
    }

    @Test
    void again() {
        card.review(Rating.EASY, today);
        for (int i = 0; i < 10; i++) {
            card.review(Rating.AGAIN, today);
        }
        assertEquals(0, card.getIntervalDays());
        assertEquals(today, card.getDueDate());
        assertEquals(1.3, card.getEaseFactor(), 0.001);
    }
}

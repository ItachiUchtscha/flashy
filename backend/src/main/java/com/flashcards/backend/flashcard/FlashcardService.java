package com.flashcards.backend.flashcard;

import com.flashcards.backend.deck.Deck;
import com.flashcards.backend.deck.DeckRepository;
import com.flashcards.backend.flashcard.dto.FlashcardRequest;
import com.flashcards.backend.flashcard.dto.FlashcardResponse;
import com.flashcards.backend.exception.ResourceNotFoundException;
import com.flashcards.backend.flashcard.dto.ReviewRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FlashcardService {

    private final FlashcardRepository flashcardRepository;
    private final DeckRepository deckRepository;

    public FlashcardService(FlashcardRepository flashcardRepository, DeckRepository deckRepository) {
        this.flashcardRepository = flashcardRepository;
        this.deckRepository = deckRepository;
    }

    public List<FlashcardResponse> getAllFlashcards() {
        return flashcardRepository.findAll()
                .stream()
                .map(flashcard -> toResponse(flashcard))
                .toList();
    }

    public List<FlashcardResponse> getAllFlashcardsByDeckId(Long deckId) {
        findDeck(deckId);
        return flashcardRepository.findByDeckId(deckId).stream().map(card -> toResponse(card)).toList();
    }


    public FlashcardResponse createFlashcard(Long deckId, FlashcardRequest request) {
        Deck deck = findDeck(deckId);

        Flashcard flashcard = new Flashcard(
                request.question(),
                request.answer(),
                deck
        );
        Flashcard savedFlashcard = flashcardRepository.save(flashcard);
        return toResponse(savedFlashcard);
    }

    public FlashcardResponse getFlashcardById(Long id) {
        Flashcard flashcard = findCard(id);

        return toResponse(flashcard);
    }

    public FlashcardResponse updateFlashcard(Long id, FlashcardRequest request) {
        Flashcard flashcard = findCard(id);

        flashcard.update(request.question(), request.answer());

        Flashcard updatedFlashcard = flashcardRepository.save(flashcard);

        return toResponse(updatedFlashcard);
    }

    public void deleteFlashcard(Long id) {
        findCard(id);
        flashcardRepository.deleteById(id);
    }

    public FlashcardResponse reviewFlashcard(Long id, ReviewRequest request) {
        Flashcard card = findCard(id);
        card.review(request.rating(), LocalDate.now());
        return toResponse(flashcardRepository.save(card));
    }

    public List<FlashcardResponse> getDueFlashcards(long deckId) {
        findDeck(deckId);
        return flashcardRepository.findByDeckIdAndDueDateLessThanEqualOrderByDueDate(deckId, LocalDate.now()).stream().map(card -> toResponse(card)).toList();
    }

    private FlashcardResponse toResponse(Flashcard flashcard) {
        return new FlashcardResponse(
                flashcard.getId(),
                flashcard.getQuestion(),
                flashcard.getAnswer(),
                flashcard.getDeck().getId(),
                flashcard.getDueDate(),
                flashcard.getIntervalDays()
        );
    }

    private Flashcard findCard(Long id) {
        return flashcardRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Card not found with id: " + id));
    }

    private Deck findDeck(Long deckId) {
        return deckRepository.findById(deckId).orElseThrow(() -> new ResourceNotFoundException("Deck not found with id: " + deckId));
    }
}

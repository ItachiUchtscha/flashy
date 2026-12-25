package com.flashcards.backend.deck;

import com.flashcards.backend.deck.dto.DeckRequest;
import com.flashcards.backend.deck.dto.DeckResponse;
import com.flashcards.backend.flashcard.FlashcardService;
import com.flashcards.backend.flashcard.dto.FlashcardRequest;
import com.flashcards.backend.flashcard.dto.FlashcardResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/decks")
public class DeckController {
    private final DeckService deckService;
    private final FlashcardService flashcardService;

    public DeckController(DeckService deckService, FlashcardService flashcardService) {
        this.deckService = deckService;
        this.flashcardService = flashcardService;
    }

    @GetMapping
    public List<DeckResponse> getAllDecks() {
        return deckService.getAllDecks();
    }

    @GetMapping("/{id}")
    public DeckResponse getDeck(@PathVariable Long id) {
        return deckService.getDeck(id);
    }

    @GetMapping("/{id}/flashcards")
    public List<FlashcardResponse> getAllFlashcards(@PathVariable Long id) {
        return flashcardService.getAllFlashcardsByDeckId(id);
    }

    @GetMapping("/{id}/due")
    public List<FlashcardResponse> getDueFlashcards(@PathVariable Long id) {
        return flashcardService.getDueFlashcards(id);
    }

    @PutMapping("/{id}")
    public DeckResponse updateDeck(@PathVariable Long id, @Valid @RequestBody DeckRequest request) {
        return deckService.updateDeck(id, request);
    }

    @PostMapping
    public ResponseEntity<DeckResponse> createDeck(@Valid @RequestBody DeckRequest request) {
        DeckResponse newDeck = deckService.createDeck(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(newDeck);
    }

    @PostMapping("/{id}/flashcards")
    public ResponseEntity<FlashcardResponse> createCard(@PathVariable Long id, @Valid @RequestBody FlashcardRequest request) {
        FlashcardResponse response = flashcardService.createFlashcard(id, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDeck(@PathVariable Long id) {
        deckService.deleteDeck(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}

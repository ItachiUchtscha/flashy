package com.flashcards.backend.deck;

import com.flashcards.backend.deck.dto.DeckRequest;
import com.flashcards.backend.deck.dto.DeckResponse;
import com.flashcards.backend.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeckService {

    private final DeckRepository deckRepository;

    public DeckService(DeckRepository deckRepository) {
        this.deckRepository = deckRepository;
    }

    public List<DeckResponse> getAllDecks() {
        return deckRepository.findAll().stream().map(deck -> toResponse(deck)).toList();
    }

    public DeckResponse getDeck(Long id) {
        Deck deck = deckRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Deck not found with id: " + id));

        return toResponse(deck);
    }

    public DeckResponse createDeck(DeckRequest request) {
        Deck deck = new Deck(request.name());


        return toResponse(deckRepository.save(deck));
    }

    public void deleteDeck(Long id) {
        if (!deckRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Deck not found with id: " + id
            );
        }
        deckRepository.deleteById(id);
    }

    public DeckResponse updateDeck(Long id, DeckRequest request) {
        Deck deck = deckRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Deck not found with id: " + id));

        deck.update(request.name());

        return toResponse(deckRepository.save(deck));
    }

    private DeckResponse toResponse(Deck deck) {
        return new DeckResponse(deck.getId(), deck.getName());
    }
}

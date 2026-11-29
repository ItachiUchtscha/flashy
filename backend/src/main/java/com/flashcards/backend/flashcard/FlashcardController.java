package com.flashcards.backend.flashcard;

import com.flashcards.backend.flashcard.dto.FlashcardRequest;
import com.flashcards.backend.flashcard.dto.FlashcardResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flashcards")
public class FlashcardController {
    private final FlashcardService flashcardService;

    public FlashcardController(FlashcardService flashcardService){
        this.flashcardService = flashcardService;
    }

    @GetMapping
    public List<FlashcardResponse> getAllFlashcards() {
        return flashcardService.getAllFlashcards();
    }

    @PostMapping
    public ResponseEntity<FlashcardResponse> create(@Valid @RequestBody FlashcardRequest request) {
        FlashcardResponse response = flashcardService.createFlashcard(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public FlashcardResponse getFlashcardById(@PathVariable Long id){
        return flashcardService.getFlashcardById(id);
    }

    @PutMapping("/{id}")
    public FlashcardResponse update(@PathVariable Long id, @Valid @RequestBody FlashcardRequest request){
        return flashcardService.updateFlashcard(id, request);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        flashcardService.deleteFlashcard(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

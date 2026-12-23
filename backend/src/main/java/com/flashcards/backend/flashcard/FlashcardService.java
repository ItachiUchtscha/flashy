package com.flashcards.backend.flashcard;

import com.flashcards.backend.flashcard.dto.FlashcardRequest;
import com.flashcards.backend.flashcard.dto.FlashcardResponse;
import com.flashcards.backend.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlashcardService {

    public final FlashcardRepository flashcardRepository;

    public FlashcardService(FlashcardRepository flashcardRepository) {
        this.flashcardRepository = flashcardRepository;
    }

    public List<FlashcardResponse> getAllFlashcards() {
        return flashcardRepository.findAll()
                .stream()
                .map(flashcard -> new FlashcardResponse(
                        flashcard.getId(),
                        flashcard.getQuestion(),
                        flashcard.getAnswer()
                ))
                .toList();
    }

    public FlashcardResponse createFlashcard(FlashcardRequest request) {
        Flashcard flashcard = new Flashcard(
                request.question(),
                request.answer()
        );
        Flashcard savedFlashcard = flashcardRepository.save(flashcard);
        return new FlashcardResponse(
                savedFlashcard.getId(),
                savedFlashcard.getQuestion(),
                savedFlashcard.getAnswer()
        );
    }

    public FlashcardResponse getFlashcardById(Long id) {
        Flashcard flashcard = flashcardRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException(
                        "Flashcard not found with id:" + id
                ));

        return new FlashcardResponse(
                flashcard.getId(),
                flashcard.getQuestion(),
                flashcard.getAnswer()
        );
    }

    public FlashcardResponse updateFlashcard(Long id, FlashcardRequest request) {
        Flashcard flashcard = flashcardRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(
                "Flashcard not found with id:" + id
        ));

        flashcard.update(request.question(), request.answer());

        Flashcard updatedFlashcard = flashcardRepository.save(flashcard);

        return new FlashcardResponse(
                updatedFlashcard.getId(),
                updatedFlashcard.getQuestion(),
                updatedFlashcard.getAnswer()
        );
    }

    public void deleteFlashcard(Long id) {
        if (!flashcardRepository.existsById(id)){
            throw new ResourceNotFoundException(
                    "Flashcard not found with id: " + id
            );
        }
        flashcardRepository.deleteById(id);
    }
}

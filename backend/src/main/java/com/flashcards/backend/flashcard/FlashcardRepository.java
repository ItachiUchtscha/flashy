package com.flashcards.backend.flashcard;


import org.springframework.data.jpa.repository.JpaRepository;

interface FlashcardRepository extends JpaRepository<Flashcard, Long> {

}

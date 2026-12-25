package com.flashcards.backend.flashcard;

import com.flashcards.backend.deck.Deck;
import jakarta.persistence.*;

@Entity
@Table(name= "flashcards")
public class Flashcard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String question;

    @Column(nullable = false)
    private String answer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "deck_id", nullable = false)
    private Deck deck;

    protected Flashcard(){

    }

    public Flashcard(String question, String answer, Deck deck){
        this.question = question;
        this.answer = answer;
        this.deck = deck;
    }

    public String getAnswer() {
        return answer;
    }

    public String getQuestion() {
        return question;
    }

    public Long getId() {
        return id;
    }

    public void update(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public Deck getDeck() {
        return deck;
    }
}


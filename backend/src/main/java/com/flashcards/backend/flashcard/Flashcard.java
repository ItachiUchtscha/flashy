package com.flashcards.backend.flashcard;

import com.flashcards.backend.deck.Deck;
import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

import static java.lang.Math.ceil;

@Entity
@Table(name= "flashcards")
public class Flashcard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "text")
    private String question;

    @Column(nullable = false, columnDefinition = "text")
    private String answer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "deck_id", nullable = false)
    private Deck deck;

    @Column(nullable = false)
    @ColumnDefault("Current_Date")
    private LocalDate dueDate = LocalDate.now();

    @Column(nullable = false)
    @ColumnDefault("0")
    private int intervalDays = 0;

    @Column(nullable = false)
    @ColumnDefault("2.5")
    private double easeFactor = 2.5;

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

    public LocalDate getDueDate() {
        return dueDate;
    }

    public int getIntervalDays() {
        return intervalDays;
    }

    public double getEaseFactor() {
        return easeFactor;
    }



    public void review(Rating rating, LocalDate today) {
        boolean first = intervalDays == 0;

        switch (rating) {
            case AGAIN -> {
                intervalDays = 0;
                easeFactor = Math.max(1.3, easeFactor - 0.2);
            }
            case HARD -> {
                intervalDays = first? 1 : (int)ceil(intervalDays * 1.2);
                easeFactor = Math.max(1.3, easeFactor - 0.15);
            }
            case GOOD -> intervalDays = first? 1: (int) Math.ceil(intervalDays*easeFactor);
            case EASY -> {
                intervalDays = first? 2 : (int) Math.ceil(intervalDays * easeFactor * 1.3);
                easeFactor += 0.15;
            }
        }

        dueDate = today.plusDays(intervalDays);
    }
}


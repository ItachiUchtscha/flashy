package com.flashcards.backend.flashcard;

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



    protected Flashcard(){

    }

    public Flashcard(String question, String answer){
        this.question = question;
        this.answer = answer;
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
}


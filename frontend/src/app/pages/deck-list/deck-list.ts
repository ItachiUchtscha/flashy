import { Component, inject, signal } from '@angular/core';
import { DeckApi, Deck } from '../../services/deck-api';

@Component({
  selector: 'app-deck-list',
  imports: [],
  templateUrl: './deck-list.html',
  styleUrl: './deck-list.css',
})
export class DeckList {
  private readonly deckApi = inject(DeckApi);
  protected readonly decks = signal<Deck[]>([]);

  constructor() {
    this.deckApi.getDecks().subscribe((decks) => this.decks.set(decks));
  }
}

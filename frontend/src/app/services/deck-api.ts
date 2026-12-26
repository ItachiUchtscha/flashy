import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

export interface Deck {
  id: number;
  name: string;
}

@Injectable({
  providedIn: 'root',
})
export class DeckApi {
  private readonly http = inject(HttpClient);

  getDecks() {
    return this.http.get<Deck[]>('/api/decks');
  }
}

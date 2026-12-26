import { TestBed } from '@angular/core/testing';

import { DeckApi } from './deck-api';

describe('DeckApi', () => {
  let service: DeckApi;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DeckApi);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});

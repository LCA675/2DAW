import { TestBed } from '@angular/core/testing';
import { Caseta } from './caseta';

describe('Caseta', () => {
  let service: Caseta;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Caseta);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});

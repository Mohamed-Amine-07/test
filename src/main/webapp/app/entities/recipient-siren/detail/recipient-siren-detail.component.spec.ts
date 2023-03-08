import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';
import { of } from 'rxjs';

import { RecipientSirenDetailComponent } from './recipient-siren-detail.component';

describe('RecipientSiren Management Detail Component', () => {
  let comp: RecipientSirenDetailComponent;
  let fixture: ComponentFixture<RecipientSirenDetailComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [RecipientSirenDetailComponent],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: { data: of({ recipientSiren: { id: 123 } }) },
        },
      ],
    })
      .overrideTemplate(RecipientSirenDetailComponent, '')
      .compileComponents();
    fixture = TestBed.createComponent(RecipientSirenDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('Should load recipientSiren on init', () => {
      // WHEN
      comp.ngOnInit();

      // THEN
      expect(comp.recipientSiren).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});

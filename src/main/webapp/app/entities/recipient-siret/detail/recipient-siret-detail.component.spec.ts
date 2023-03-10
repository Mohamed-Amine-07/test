import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';
import { of } from 'rxjs';

import { RecipientSiretDetailComponent } from './recipient-siret-detail.component';

describe('RecipientSiret Management Detail Component', () => {
  let comp: RecipientSiretDetailComponent;
  let fixture: ComponentFixture<RecipientSiretDetailComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [RecipientSiretDetailComponent],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: { data: of({ recipientSiret: { id: 123 } }) },
        },
      ],
    })
      .overrideTemplate(RecipientSiretDetailComponent, '')
      .compileComponents();
    fixture = TestBed.createComponent(RecipientSiretDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('Should load recipientSiret on init', () => {
      // WHEN
      comp.ngOnInit();

      // THEN
      expect(comp.recipientSiret).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});

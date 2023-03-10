import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';
import { of } from 'rxjs';

import { ReferenceDetailsDetailComponent } from './reference-details-detail.component';

describe('ReferenceDetails Management Detail Component', () => {
  let comp: ReferenceDetailsDetailComponent;
  let fixture: ComponentFixture<ReferenceDetailsDetailComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [ReferenceDetailsDetailComponent],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: { data: of({ referenceDetails: { id: 123 } }) },
        },
      ],
    })
      .overrideTemplate(ReferenceDetailsDetailComponent, '')
      .compileComponents();
    fixture = TestBed.createComponent(ReferenceDetailsDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('Should load referenceDetails on init', () => {
      // WHEN
      comp.ngOnInit();

      // THEN
      expect(comp.referenceDetails).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});

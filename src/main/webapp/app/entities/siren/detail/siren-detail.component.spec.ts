import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';
import { of } from 'rxjs';

import { SirenDetailComponent } from './siren-detail.component';

describe('Siren Management Detail Component', () => {
  let comp: SirenDetailComponent;
  let fixture: ComponentFixture<SirenDetailComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [SirenDetailComponent],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: { data: of({ siren: { id: 123 } }) },
        },
      ],
    })
      .overrideTemplate(SirenDetailComponent, '')
      .compileComponents();
    fixture = TestBed.createComponent(SirenDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('Should load siren on init', () => {
      // WHEN
      comp.ngOnInit();

      // THEN
      expect(comp.siren).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});

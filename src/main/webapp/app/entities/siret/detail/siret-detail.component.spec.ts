import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';
import { of } from 'rxjs';

import { SiretDetailComponent } from './siret-detail.component';

describe('Siret Management Detail Component', () => {
  let comp: SiretDetailComponent;
  let fixture: ComponentFixture<SiretDetailComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [SiretDetailComponent],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: { data: of({ siret: { id: 123 } }) },
        },
      ],
    })
      .overrideTemplate(SiretDetailComponent, '')
      .compileComponents();
    fixture = TestBed.createComponent(SiretDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('Should load siret on init', () => {
      // WHEN
      comp.ngOnInit();

      // THEN
      expect(comp.siret).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});

import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';
import { of } from 'rxjs';

import { AddressLineDetailComponent } from './address-line-detail.component';

describe('AddressLine Management Detail Component', () => {
  let comp: AddressLineDetailComponent;
  let fixture: ComponentFixture<AddressLineDetailComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [AddressLineDetailComponent],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: { data: of({ addressLine: { id: 123 } }) },
        },
      ],
    })
      .overrideTemplate(AddressLineDetailComponent, '')
      .compileComponents();
    fixture = TestBed.createComponent(AddressLineDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('Should load addressLine on init', () => {
      // WHEN
      comp.ngOnInit();

      // THEN
      expect(comp.addressLine).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});

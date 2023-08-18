import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';
import { of } from 'rxjs';

import { RoutingCodeDetailComponent } from './routing-code-detail.component';

describe('RoutingCode Management Detail Component', () => {
  let comp: RoutingCodeDetailComponent;
  let fixture: ComponentFixture<RoutingCodeDetailComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [RoutingCodeDetailComponent],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: { data: of({ routingCode: { id: 123 } }) },
        },
      ],
    })
      .overrideTemplate(RoutingCodeDetailComponent, '')
      .compileComponents();
    fixture = TestBed.createComponent(RoutingCodeDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('Should load routingCode on init', () => {
      // WHEN
      comp.ngOnInit();

      // THEN
      expect(comp.routingCode).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});

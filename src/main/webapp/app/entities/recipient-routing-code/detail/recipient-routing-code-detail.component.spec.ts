import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ActivatedRoute } from '@angular/router';
import { of } from 'rxjs';

import { RecipientRoutingCodeDetailComponent } from './recipient-routing-code-detail.component';

describe('RecipientRoutingCode Management Detail Component', () => {
  let comp: RecipientRoutingCodeDetailComponent;
  let fixture: ComponentFixture<RecipientRoutingCodeDetailComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [RecipientRoutingCodeDetailComponent],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: { data: of({ recipientRoutingCode: { id: 123 } }) },
        },
      ],
    })
      .overrideTemplate(RecipientRoutingCodeDetailComponent, '')
      .compileComponents();
    fixture = TestBed.createComponent(RecipientRoutingCodeDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('Should load recipientRoutingCode on init', () => {
      // WHEN
      comp.ngOnInit();

      // THEN
      expect(comp.recipientRoutingCode).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});

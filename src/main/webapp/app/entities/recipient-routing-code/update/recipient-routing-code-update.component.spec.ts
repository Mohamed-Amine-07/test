import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { RecipientRoutingCodeFormService } from './recipient-routing-code-form.service';
import { RecipientRoutingCodeService } from '../service/recipient-routing-code.service';
import { IRecipientRoutingCode } from '../recipient-routing-code.model';
import { IRecipientSiret } from 'app/entities/recipient-siret/recipient-siret.model';
import { RecipientSiretService } from 'app/entities/recipient-siret/service/recipient-siret.service';

import { RecipientRoutingCodeUpdateComponent } from './recipient-routing-code-update.component';

describe('RecipientRoutingCode Management Update Component', () => {
  let comp: RecipientRoutingCodeUpdateComponent;
  let fixture: ComponentFixture<RecipientRoutingCodeUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let recipientRoutingCodeFormService: RecipientRoutingCodeFormService;
  let recipientRoutingCodeService: RecipientRoutingCodeService;
  let recipientSiretService: RecipientSiretService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([])],
      declarations: [RecipientRoutingCodeUpdateComponent],
      providers: [
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(RecipientRoutingCodeUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(RecipientRoutingCodeUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    recipientRoutingCodeFormService = TestBed.inject(RecipientRoutingCodeFormService);
    recipientRoutingCodeService = TestBed.inject(RecipientRoutingCodeService);
    recipientSiretService = TestBed.inject(RecipientSiretService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should call RecipientSiret query and add missing value', () => {
      const recipientRoutingCode: IRecipientRoutingCode = { id: 456 };
      const recipientSiret: IRecipientSiret = { id: 46710 };
      recipientRoutingCode.recipientSiret = recipientSiret;

      const recipientSiretCollection: IRecipientSiret[] = [{ id: 17928 }];
      jest.spyOn(recipientSiretService, 'query').mockReturnValue(of(new HttpResponse({ body: recipientSiretCollection })));
      const additionalRecipientSirets = [recipientSiret];
      const expectedCollection: IRecipientSiret[] = [...additionalRecipientSirets, ...recipientSiretCollection];
      jest.spyOn(recipientSiretService, 'addRecipientSiretToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ recipientRoutingCode });
      comp.ngOnInit();

      expect(recipientSiretService.query).toHaveBeenCalled();
      expect(recipientSiretService.addRecipientSiretToCollectionIfMissing).toHaveBeenCalledWith(
        recipientSiretCollection,
        ...additionalRecipientSirets.map(expect.objectContaining)
      );
      expect(comp.recipientSiretsSharedCollection).toEqual(expectedCollection);
    });

    it('Should update editForm', () => {
      const recipientRoutingCode: IRecipientRoutingCode = { id: 456 };
      const recipientSiret: IRecipientSiret = { id: 29159 };
      recipientRoutingCode.recipientSiret = recipientSiret;

      activatedRoute.data = of({ recipientRoutingCode });
      comp.ngOnInit();

      expect(comp.recipientSiretsSharedCollection).toContain(recipientSiret);
      expect(comp.recipientRoutingCode).toEqual(recipientRoutingCode);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRecipientRoutingCode>>();
      const recipientRoutingCode = { id: 123 };
      jest.spyOn(recipientRoutingCodeFormService, 'getRecipientRoutingCode').mockReturnValue(recipientRoutingCode);
      jest.spyOn(recipientRoutingCodeService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recipientRoutingCode });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: recipientRoutingCode }));
      saveSubject.complete();

      // THEN
      expect(recipientRoutingCodeFormService.getRecipientRoutingCode).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(recipientRoutingCodeService.update).toHaveBeenCalledWith(expect.objectContaining(recipientRoutingCode));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRecipientRoutingCode>>();
      const recipientRoutingCode = { id: 123 };
      jest.spyOn(recipientRoutingCodeFormService, 'getRecipientRoutingCode').mockReturnValue({ id: null });
      jest.spyOn(recipientRoutingCodeService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recipientRoutingCode: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: recipientRoutingCode }));
      saveSubject.complete();

      // THEN
      expect(recipientRoutingCodeFormService.getRecipientRoutingCode).toHaveBeenCalled();
      expect(recipientRoutingCodeService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRecipientRoutingCode>>();
      const recipientRoutingCode = { id: 123 };
      jest.spyOn(recipientRoutingCodeService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recipientRoutingCode });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(recipientRoutingCodeService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareRecipientSiret', () => {
      it('Should forward to recipientSiretService', () => {
        const entity = { id: 123 };
        const entity2 = { id: 456 };
        jest.spyOn(recipientSiretService, 'compareRecipientSiret');
        comp.compareRecipientSiret(entity, entity2);
        expect(recipientSiretService.compareRecipientSiret).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});

import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { ReferenceDetailsFormService } from './reference-details-form.service';
import { ReferenceDetailsService } from '../service/reference-details.service';
import { IReferenceDetails } from '../reference-details.model';
import { IRecipientSiren } from 'app/entities/recipient-siren/recipient-siren.model';
import { RecipientSirenService } from 'app/entities/recipient-siren/service/recipient-siren.service';
import { IRecipientSiret } from 'app/entities/recipient-siret/recipient-siret.model';
import { RecipientSiretService } from 'app/entities/recipient-siret/service/recipient-siret.service';
import { IRecipientRoutingCode } from 'app/entities/recipient-routing-code/recipient-routing-code.model';
import { RecipientRoutingCodeService } from 'app/entities/recipient-routing-code/service/recipient-routing-code.service';

import { ReferenceDetailsUpdateComponent } from './reference-details-update.component';

describe('ReferenceDetails Management Update Component', () => {
  let comp: ReferenceDetailsUpdateComponent;
  let fixture: ComponentFixture<ReferenceDetailsUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let referenceDetailsFormService: ReferenceDetailsFormService;
  let referenceDetailsService: ReferenceDetailsService;
  let recipientSirenService: RecipientSirenService;
  let recipientSiretService: RecipientSiretService;
  let recipientRoutingCodeService: RecipientRoutingCodeService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([])],
      declarations: [ReferenceDetailsUpdateComponent],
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
      .overrideTemplate(ReferenceDetailsUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ReferenceDetailsUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    referenceDetailsFormService = TestBed.inject(ReferenceDetailsFormService);
    referenceDetailsService = TestBed.inject(ReferenceDetailsService);
    recipientSirenService = TestBed.inject(RecipientSirenService);
    recipientSiretService = TestBed.inject(RecipientSiretService);
    recipientRoutingCodeService = TestBed.inject(RecipientRoutingCodeService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should call RecipientSiren query and add missing value', () => {
      const referenceDetails: IReferenceDetails = { id: 456 };
      const recipientSiren: IRecipientSiren = { id: 65770 };
      referenceDetails.recipientSiren = recipientSiren;

      const recipientSirenCollection: IRecipientSiren[] = [{ id: 64620 }];
      jest.spyOn(recipientSirenService, 'query').mockReturnValue(of(new HttpResponse({ body: recipientSirenCollection })));
      const additionalRecipientSirens = [recipientSiren];
      const expectedCollection: IRecipientSiren[] = [...additionalRecipientSirens, ...recipientSirenCollection];
      jest.spyOn(recipientSirenService, 'addRecipientSirenToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ referenceDetails });
      comp.ngOnInit();

      expect(recipientSirenService.query).toHaveBeenCalled();
      expect(recipientSirenService.addRecipientSirenToCollectionIfMissing).toHaveBeenCalledWith(
        recipientSirenCollection,
        ...additionalRecipientSirens.map(expect.objectContaining)
      );
      expect(comp.recipientSirensSharedCollection).toEqual(expectedCollection);
    });

    it('Should call RecipientSiret query and add missing value', () => {
      const referenceDetails: IReferenceDetails = { id: 456 };
      const recipientSiret: IRecipientSiret = { id: 71398 };
      referenceDetails.recipientSiret = recipientSiret;

      const recipientSiretCollection: IRecipientSiret[] = [{ id: 95775 }];
      jest.spyOn(recipientSiretService, 'query').mockReturnValue(of(new HttpResponse({ body: recipientSiretCollection })));
      const additionalRecipientSirets = [recipientSiret];
      const expectedCollection: IRecipientSiret[] = [...additionalRecipientSirets, ...recipientSiretCollection];
      jest.spyOn(recipientSiretService, 'addRecipientSiretToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ referenceDetails });
      comp.ngOnInit();

      expect(recipientSiretService.query).toHaveBeenCalled();
      expect(recipientSiretService.addRecipientSiretToCollectionIfMissing).toHaveBeenCalledWith(
        recipientSiretCollection,
        ...additionalRecipientSirets.map(expect.objectContaining)
      );
      expect(comp.recipientSiretsSharedCollection).toEqual(expectedCollection);
    });

    it('Should call RecipientRoutingCode query and add missing value', () => {
      const referenceDetails: IReferenceDetails = { id: 456 };
      const recipientRoutingCode: IRecipientRoutingCode = { id: 80209 };
      referenceDetails.recipientRoutingCode = recipientRoutingCode;

      const recipientRoutingCodeCollection: IRecipientRoutingCode[] = [{ id: 92406 }];
      jest.spyOn(recipientRoutingCodeService, 'query').mockReturnValue(of(new HttpResponse({ body: recipientRoutingCodeCollection })));
      const additionalRecipientRoutingCodes = [recipientRoutingCode];
      const expectedCollection: IRecipientRoutingCode[] = [...additionalRecipientRoutingCodes, ...recipientRoutingCodeCollection];
      jest.spyOn(recipientRoutingCodeService, 'addRecipientRoutingCodeToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ referenceDetails });
      comp.ngOnInit();

      expect(recipientRoutingCodeService.query).toHaveBeenCalled();
      expect(recipientRoutingCodeService.addRecipientRoutingCodeToCollectionIfMissing).toHaveBeenCalledWith(
        recipientRoutingCodeCollection,
        ...additionalRecipientRoutingCodes.map(expect.objectContaining)
      );
      expect(comp.recipientRoutingCodesSharedCollection).toEqual(expectedCollection);
    });

    it('Should update editForm', () => {
      const referenceDetails: IReferenceDetails = { id: 456 };
      const recipientSiren: IRecipientSiren = { id: 81472 };
      referenceDetails.recipientSiren = recipientSiren;
      const recipientSiret: IRecipientSiret = { id: 59738 };
      referenceDetails.recipientSiret = recipientSiret;
      const recipientRoutingCode: IRecipientRoutingCode = { id: 88286 };
      referenceDetails.recipientRoutingCode = recipientRoutingCode;

      activatedRoute.data = of({ referenceDetails });
      comp.ngOnInit();

      expect(comp.recipientSirensSharedCollection).toContain(recipientSiren);
      expect(comp.recipientSiretsSharedCollection).toContain(recipientSiret);
      expect(comp.recipientRoutingCodesSharedCollection).toContain(recipientRoutingCode);
      expect(comp.referenceDetails).toEqual(referenceDetails);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IReferenceDetails>>();
      const referenceDetails = { id: 123 };
      jest.spyOn(referenceDetailsFormService, 'getReferenceDetails').mockReturnValue(referenceDetails);
      jest.spyOn(referenceDetailsService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ referenceDetails });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: referenceDetails }));
      saveSubject.complete();

      // THEN
      expect(referenceDetailsFormService.getReferenceDetails).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(referenceDetailsService.update).toHaveBeenCalledWith(expect.objectContaining(referenceDetails));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IReferenceDetails>>();
      const referenceDetails = { id: 123 };
      jest.spyOn(referenceDetailsFormService, 'getReferenceDetails').mockReturnValue({ id: null });
      jest.spyOn(referenceDetailsService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ referenceDetails: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: referenceDetails }));
      saveSubject.complete();

      // THEN
      expect(referenceDetailsFormService.getReferenceDetails).toHaveBeenCalled();
      expect(referenceDetailsService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IReferenceDetails>>();
      const referenceDetails = { id: 123 };
      jest.spyOn(referenceDetailsService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ referenceDetails });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(referenceDetailsService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareRecipientSiren', () => {
      it('Should forward to recipientSirenService', () => {
        const entity = { id: 123 };
        const entity2 = { id: 456 };
        jest.spyOn(recipientSirenService, 'compareRecipientSiren');
        comp.compareRecipientSiren(entity, entity2);
        expect(recipientSirenService.compareRecipientSiren).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareRecipientSiret', () => {
      it('Should forward to recipientSiretService', () => {
        const entity = { id: 123 };
        const entity2 = { id: 456 };
        jest.spyOn(recipientSiretService, 'compareRecipientSiret');
        comp.compareRecipientSiret(entity, entity2);
        expect(recipientSiretService.compareRecipientSiret).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareRecipientRoutingCode', () => {
      it('Should forward to recipientRoutingCodeService', () => {
        const entity = { id: 123 };
        const entity2 = { id: 456 };
        jest.spyOn(recipientRoutingCodeService, 'compareRecipientRoutingCode');
        comp.compareRecipientRoutingCode(entity, entity2);
        expect(recipientRoutingCodeService.compareRecipientRoutingCode).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});

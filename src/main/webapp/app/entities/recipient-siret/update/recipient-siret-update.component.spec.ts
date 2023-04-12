import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { RecipientSiretFormService } from './recipient-siret-form.service';
import { RecipientSiretService } from '../service/recipient-siret.service';
import { IRecipientSiret } from '../recipient-siret.model';
import { IRecipientSiren } from 'app/entities/recipient-siren/recipient-siren.model';
import { RecipientSirenService } from 'app/entities/recipient-siren/service/recipient-siren.service';

import { RecipientSiretUpdateComponent } from './recipient-siret-update.component';

describe('RecipientSiret Management Update Component', () => {
  let comp: RecipientSiretUpdateComponent;
  let fixture: ComponentFixture<RecipientSiretUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let recipientSiretFormService: RecipientSiretFormService;
  let recipientSiretService: RecipientSiretService;
  let recipientSirenService: RecipientSirenService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([])],
      declarations: [RecipientSiretUpdateComponent],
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
      .overrideTemplate(RecipientSiretUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(RecipientSiretUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    recipientSiretFormService = TestBed.inject(RecipientSiretFormService);
    recipientSiretService = TestBed.inject(RecipientSiretService);
    recipientSirenService = TestBed.inject(RecipientSirenService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should call RecipientSiren query and add missing value', () => {
      const recipientSiret: IRecipientSiret = { id: 456 };
      const recipientSiren: IRecipientSiren = { id: 43325 };
      recipientSiret.recipientSiren = recipientSiren;

      const recipientSirenCollection: IRecipientSiren[] = [{ id: 65567 }];
      jest.spyOn(recipientSirenService, 'query').mockReturnValue(of(new HttpResponse({ body: recipientSirenCollection })));
      const additionalRecipientSirens = [recipientSiren];
      const expectedCollection: IRecipientSiren[] = [...additionalRecipientSirens, ...recipientSirenCollection];
      jest.spyOn(recipientSirenService, 'addRecipientSirenToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ recipientSiret });
      comp.ngOnInit();

      expect(recipientSirenService.query).toHaveBeenCalled();
      expect(recipientSirenService.addRecipientSirenToCollectionIfMissing).toHaveBeenCalledWith(
        recipientSirenCollection,
        ...additionalRecipientSirens.map(expect.objectContaining)
      );
      expect(comp.recipientSirensSharedCollection).toEqual(expectedCollection);
    });

    it('Should update editForm', () => {
      const recipientSiret: IRecipientSiret = { id: 456 };
      const recipientSiren: IRecipientSiren = { id: 18029 };
      recipientSiret.recipientSiren = recipientSiren;

      activatedRoute.data = of({ recipientSiret });
      comp.ngOnInit();

      expect(comp.recipientSirensSharedCollection).toContain(recipientSiren);
      expect(comp.recipientSiret).toEqual(recipientSiret);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRecipientSiret>>();
      const recipientSiret = { id: 123 };
      jest.spyOn(recipientSiretFormService, 'getRecipientSiret').mockReturnValue(recipientSiret);
      jest.spyOn(recipientSiretService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recipientSiret });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: recipientSiret }));
      saveSubject.complete();

      // THEN
      expect(recipientSiretFormService.getRecipientSiret).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(recipientSiretService.update).toHaveBeenCalledWith(expect.objectContaining(recipientSiret));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRecipientSiret>>();
      const recipientSiret = { id: 123 };
      jest.spyOn(recipientSiretFormService, 'getRecipientSiret').mockReturnValue({ id: null });
      jest.spyOn(recipientSiretService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recipientSiret: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: recipientSiret }));
      saveSubject.complete();

      // THEN
      expect(recipientSiretFormService.getRecipientSiret).toHaveBeenCalled();
      expect(recipientSiretService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRecipientSiret>>();
      const recipientSiret = { id: 123 };
      jest.spyOn(recipientSiretService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recipientSiret });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(recipientSiretService.update).toHaveBeenCalled();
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
  });
});

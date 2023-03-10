import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { RecipientSirenFormService } from './recipient-siren-form.service';
import { RecipientSirenService } from '../service/recipient-siren.service';
import { IRecipientSiren } from '../recipient-siren.model';

import { RecipientSirenUpdateComponent } from './recipient-siren-update.component';

describe('RecipientSiren Management Update Component', () => {
  let comp: RecipientSirenUpdateComponent;
  let fixture: ComponentFixture<RecipientSirenUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let recipientSirenFormService: RecipientSirenFormService;
  let recipientSirenService: RecipientSirenService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([])],
      declarations: [RecipientSirenUpdateComponent],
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
      .overrideTemplate(RecipientSirenUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(RecipientSirenUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    recipientSirenFormService = TestBed.inject(RecipientSirenFormService);
    recipientSirenService = TestBed.inject(RecipientSirenService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should update editForm', () => {
      const recipientSiren: IRecipientSiren = { id: 456 };

      activatedRoute.data = of({ recipientSiren });
      comp.ngOnInit();

      expect(comp.recipientSiren).toEqual(recipientSiren);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRecipientSiren>>();
      const recipientSiren = { id: 123 };
      jest.spyOn(recipientSirenFormService, 'getRecipientSiren').mockReturnValue(recipientSiren);
      jest.spyOn(recipientSirenService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recipientSiren });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: recipientSiren }));
      saveSubject.complete();

      // THEN
      expect(recipientSirenFormService.getRecipientSiren).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(recipientSirenService.update).toHaveBeenCalledWith(expect.objectContaining(recipientSiren));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRecipientSiren>>();
      const recipientSiren = { id: 123 };
      jest.spyOn(recipientSirenFormService, 'getRecipientSiren').mockReturnValue({ id: null });
      jest.spyOn(recipientSirenService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recipientSiren: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: recipientSiren }));
      saveSubject.complete();

      // THEN
      expect(recipientSirenFormService.getRecipientSiren).toHaveBeenCalled();
      expect(recipientSirenService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRecipientSiren>>();
      const recipientSiren = { id: 123 };
      jest.spyOn(recipientSirenService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ recipientSiren });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(recipientSirenService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});

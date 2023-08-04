import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { RoutingCodeFormService } from './routing-code-form.service';
import { RoutingCodeService } from '../service/routing-code.service';
import { IRoutingCode } from '../routing-code.model';
import { ISiret } from 'app/entities/siret/siret.model';
import { SiretService } from 'app/entities/siret/service/siret.service';

import { RoutingCodeUpdateComponent } from './routing-code-update.component';

describe('RoutingCode Management Update Component', () => {
  let comp: RoutingCodeUpdateComponent;
  let fixture: ComponentFixture<RoutingCodeUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let routingCodeFormService: RoutingCodeFormService;
  let routingCodeService: RoutingCodeService;
  let siretService: SiretService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([])],
      declarations: [RoutingCodeUpdateComponent],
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
      .overrideTemplate(RoutingCodeUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(RoutingCodeUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    routingCodeFormService = TestBed.inject(RoutingCodeFormService);
    routingCodeService = TestBed.inject(RoutingCodeService);
    siretService = TestBed.inject(SiretService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should call Siret query and add missing value', () => {
      const routingCode: IRoutingCode = { id: 456 };
      const fkRoutingCodeSiret: ISiret = { id: 90384 };
      routingCode.fkRoutingCodeSiret = fkRoutingCodeSiret;

      const siretCollection: ISiret[] = [{ id: 44698 }];
      jest.spyOn(siretService, 'query').mockReturnValue(of(new HttpResponse({ body: siretCollection })));
      const additionalSirets = [fkRoutingCodeSiret];
      const expectedCollection: ISiret[] = [...additionalSirets, ...siretCollection];
      jest.spyOn(siretService, 'addSiretToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ routingCode });
      comp.ngOnInit();

      expect(siretService.query).toHaveBeenCalled();
      expect(siretService.addSiretToCollectionIfMissing).toHaveBeenCalledWith(
        siretCollection,
        ...additionalSirets.map(expect.objectContaining)
      );
      expect(comp.siretsSharedCollection).toEqual(expectedCollection);
    });

    it('Should update editForm', () => {
      const routingCode: IRoutingCode = { id: 456 };
      const fkRoutingCodeSiret: ISiret = { id: 62506 };
      routingCode.fkRoutingCodeSiret = fkRoutingCodeSiret;

      activatedRoute.data = of({ routingCode });
      comp.ngOnInit();

      expect(comp.siretsSharedCollection).toContain(fkRoutingCodeSiret);
      expect(comp.routingCode).toEqual(routingCode);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRoutingCode>>();
      const routingCode = { id: 123 };
      jest.spyOn(routingCodeFormService, 'getRoutingCode').mockReturnValue(routingCode);
      jest.spyOn(routingCodeService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ routingCode });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: routingCode }));
      saveSubject.complete();

      // THEN
      expect(routingCodeFormService.getRoutingCode).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(routingCodeService.update).toHaveBeenCalledWith(expect.objectContaining(routingCode));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRoutingCode>>();
      const routingCode = { id: 123 };
      jest.spyOn(routingCodeFormService, 'getRoutingCode').mockReturnValue({ id: null });
      jest.spyOn(routingCodeService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ routingCode: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: routingCode }));
      saveSubject.complete();

      // THEN
      expect(routingCodeFormService.getRoutingCode).toHaveBeenCalled();
      expect(routingCodeService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IRoutingCode>>();
      const routingCode = { id: 123 };
      jest.spyOn(routingCodeService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ routingCode });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(routingCodeService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareSiret', () => {
      it('Should forward to siretService', () => {
        const entity = { id: 123 };
        const entity2 = { id: 456 };
        jest.spyOn(siretService, 'compareSiret');
        comp.compareSiret(entity, entity2);
        expect(siretService.compareSiret).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});

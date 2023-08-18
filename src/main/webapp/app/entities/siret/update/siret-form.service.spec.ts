import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../siret.test-samples';

import { SiretFormService } from './siret-form.service';

describe('Siret Form Service', () => {
  let service: SiretFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(SiretFormService);
  });

  describe('Service methods', () => {
    describe('createSiretFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createSiretFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            siretNum: expect.any(Object),
            principalEstablishment: expect.any(Object),
            label: expect.any(Object),
            addressLigne1: expect.any(Object),
            addressLigne2: expect.any(Object),
            addressLigne3: expect.any(Object),
            town: expect.any(Object),
            postalCode: expect.any(Object),
            country: expect.any(Object),
            modificationDate: expect.any(Object),
            fkSiretSiren: expect.any(Object),
          })
        );
      });

      it('passing ISiret should create a new form with FormGroup', () => {
        const formGroup = service.createSiretFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            siretNum: expect.any(Object),
            principalEstablishment: expect.any(Object),
            label: expect.any(Object),
            addressLigne1: expect.any(Object),
            addressLigne2: expect.any(Object),
            addressLigne3: expect.any(Object),
            town: expect.any(Object),
            postalCode: expect.any(Object),
            country: expect.any(Object),
            modificationDate: expect.any(Object),
            fkSiretSiren: expect.any(Object),
          })
        );
      });
    });

    describe('getSiret', () => {
      it('should return NewSiret for default Siret initial value', () => {
        // eslint-disable-next-line @typescript-eslint/no-unused-vars
        const formGroup = service.createSiretFormGroup(sampleWithNewData);

        const siret = service.getSiret(formGroup) as any;

        expect(siret).toMatchObject(sampleWithNewData);
      });

      it('should return NewSiret for empty Siret initial value', () => {
        const formGroup = service.createSiretFormGroup();

        const siret = service.getSiret(formGroup) as any;

        expect(siret).toMatchObject({});
      });

      it('should return ISiret', () => {
        const formGroup = service.createSiretFormGroup(sampleWithRequiredData);

        const siret = service.getSiret(formGroup) as any;

        expect(siret).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ISiret should not enable id FormControl', () => {
        const formGroup = service.createSiretFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewSiret should disable id FormControl', () => {
        const formGroup = service.createSiretFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

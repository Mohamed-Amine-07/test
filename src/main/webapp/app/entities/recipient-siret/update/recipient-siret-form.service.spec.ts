import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../recipient-siret.test-samples';

import { RecipientSiretFormService } from './recipient-siret-form.service';

describe('RecipientSiret Form Service', () => {
  let service: RecipientSiretFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(RecipientSiretFormService);
  });

  describe('Service methods', () => {
    describe('createRecipientSiretFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createRecipientSiretFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            siretDestinataire: expect.any(Object),
            type: expect.any(Object),
            recipientSiren: expect.any(Object),
          })
        );
      });

      it('passing IRecipientSiret should create a new form with FormGroup', () => {
        const formGroup = service.createRecipientSiretFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            siretDestinataire: expect.any(Object),
            type: expect.any(Object),
            recipientSiren: expect.any(Object),
          })
        );
      });
    });

    describe('getRecipientSiret', () => {
      it('should return NewRecipientSiret for default RecipientSiret initial value', () => {
        // eslint-disable-next-line @typescript-eslint/no-unused-vars
        const formGroup = service.createRecipientSiretFormGroup(sampleWithNewData);

        const recipientSiret = service.getRecipientSiret(formGroup) as any;

        expect(recipientSiret).toMatchObject(sampleWithNewData);
      });

      it('should return NewRecipientSiret for empty RecipientSiret initial value', () => {
        const formGroup = service.createRecipientSiretFormGroup();

        const recipientSiret = service.getRecipientSiret(formGroup) as any;

        expect(recipientSiret).toMatchObject({});
      });

      it('should return IRecipientSiret', () => {
        const formGroup = service.createRecipientSiretFormGroup(sampleWithRequiredData);

        const recipientSiret = service.getRecipientSiret(formGroup) as any;

        expect(recipientSiret).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IRecipientSiret should not enable id FormControl', () => {
        const formGroup = service.createRecipientSiretFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewRecipientSiret should disable id FormControl', () => {
        const formGroup = service.createRecipientSiretFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

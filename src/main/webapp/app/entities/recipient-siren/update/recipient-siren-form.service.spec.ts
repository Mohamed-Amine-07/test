import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../recipient-siren.test-samples';

import { RecipientSirenFormService } from './recipient-siren-form.service';

describe('RecipientSiren Form Service', () => {
  let service: RecipientSirenFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(RecipientSirenFormService);
  });

  describe('Service methods', () => {
    describe('createRecipientSirenFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createRecipientSirenFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            identifiantLigneAdressage: expect.any(Object),
            sirenDestinataire: expect.any(Object),
            raisonSocialeDestinataire: expect.any(Object),
            typeEntiteDestinataire: expect.any(Object),
            modificationDate: expect.any(Object),
          })
        );
      });

      it('passing IRecipientSiren should create a new form with FormGroup', () => {
        const formGroup = service.createRecipientSirenFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            identifiantLigneAdressage: expect.any(Object),
            sirenDestinataire: expect.any(Object),
            raisonSocialeDestinataire: expect.any(Object),
            typeEntiteDestinataire: expect.any(Object),
            modificationDate: expect.any(Object),
          })
        );
      });
    });

    describe('getRecipientSiren', () => {
      it('should return NewRecipientSiren for default RecipientSiren initial value', () => {
        // eslint-disable-next-line @typescript-eslint/no-unused-vars
        const formGroup = service.createRecipientSirenFormGroup(sampleWithNewData);

        const recipientSiren = service.getRecipientSiren(formGroup) as any;

        expect(recipientSiren).toMatchObject(sampleWithNewData);
      });

      it('should return NewRecipientSiren for empty RecipientSiren initial value', () => {
        const formGroup = service.createRecipientSirenFormGroup();

        const recipientSiren = service.getRecipientSiren(formGroup) as any;

        expect(recipientSiren).toMatchObject({});
      });

      it('should return IRecipientSiren', () => {
        const formGroup = service.createRecipientSirenFormGroup(sampleWithRequiredData);

        const recipientSiren = service.getRecipientSiren(formGroup) as any;

        expect(recipientSiren).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IRecipientSiren should not enable id FormControl', () => {
        const formGroup = service.createRecipientSirenFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewRecipientSiren should disable id FormControl', () => {
        const formGroup = service.createRecipientSirenFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

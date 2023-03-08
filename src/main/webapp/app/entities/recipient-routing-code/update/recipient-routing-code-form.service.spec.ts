import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../recipient-routing-code.test-samples';

import { RecipientRoutingCodeFormService } from './recipient-routing-code-form.service';

describe('RecipientRoutingCode Form Service', () => {
  let service: RecipientRoutingCodeFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(RecipientRoutingCodeFormService);
  });

  describe('Service methods', () => {
    describe('createRecipientRoutingCodeFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createRecipientRoutingCodeFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codeRoutageDestinataire: expect.any(Object),
            libelleCodeRoutageDestinataire: expect.any(Object),
            typeCodeRoutageDestinataire: expect.any(Object),
            modificationDate: expect.any(Object),
            recipientSiret: expect.any(Object),
          })
        );
      });

      it('passing IRecipientRoutingCode should create a new form with FormGroup', () => {
        const formGroup = service.createRecipientRoutingCodeFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codeRoutageDestinataire: expect.any(Object),
            libelleCodeRoutageDestinataire: expect.any(Object),
            typeCodeRoutageDestinataire: expect.any(Object),
            modificationDate: expect.any(Object),
            recipientSiret: expect.any(Object),
          })
        );
      });
    });

    describe('getRecipientRoutingCode', () => {
      it('should return NewRecipientRoutingCode for default RecipientRoutingCode initial value', () => {
        // eslint-disable-next-line @typescript-eslint/no-unused-vars
        const formGroup = service.createRecipientRoutingCodeFormGroup(sampleWithNewData);

        const recipientRoutingCode = service.getRecipientRoutingCode(formGroup) as any;

        expect(recipientRoutingCode).toMatchObject(sampleWithNewData);
      });

      it('should return NewRecipientRoutingCode for empty RecipientRoutingCode initial value', () => {
        const formGroup = service.createRecipientRoutingCodeFormGroup();

        const recipientRoutingCode = service.getRecipientRoutingCode(formGroup) as any;

        expect(recipientRoutingCode).toMatchObject({});
      });

      it('should return IRecipientRoutingCode', () => {
        const formGroup = service.createRecipientRoutingCodeFormGroup(sampleWithRequiredData);

        const recipientRoutingCode = service.getRecipientRoutingCode(formGroup) as any;

        expect(recipientRoutingCode).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IRecipientRoutingCode should not enable id FormControl', () => {
        const formGroup = service.createRecipientRoutingCodeFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewRecipientRoutingCode should disable id FormControl', () => {
        const formGroup = service.createRecipientRoutingCodeFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

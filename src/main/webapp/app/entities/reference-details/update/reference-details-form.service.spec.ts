import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../reference-details.test-samples';

import { ReferenceDetailsFormService } from './reference-details-form.service';

describe('ReferenceDetails Form Service', () => {
  let service: ReferenceDetailsFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ReferenceDetailsFormService);
  });

  describe('Service methods', () => {
    describe('createReferenceDetailsFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createReferenceDetailsFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            statutLigneFacturation: expect.any(Object),
            flagDestinationPdp: expect.any(Object),
            identifiantDestinatairePdp: expect.any(Object),
            designationLibellePdp: expect.any(Object),
            contactDestinatairePdp: expect.any(Object),
            dateDebutUtilisation: expect.any(Object),
            dateFinUtilisation: expect.any(Object),
            statutPdp: expect.any(Object),
            statutEngagement: expect.any(Object),
            statutService: expect.any(Object),
            gestionEngagementService: expect.any(Object),
            statutMoa: expect.any(Object),
            statutMoaUnique: expect.any(Object),
            getsionStatutMisePaiement: expect.any(Object),
            modificationDate: expect.any(Object),
            recipientRoutingCode: expect.any(Object),
            recipientSirenDetails: expect.any(Object),
            recipientSiretDetails: expect.any(Object),
          })
        );
      });

      it('passing IReferenceDetails should create a new form with FormGroup', () => {
        const formGroup = service.createReferenceDetailsFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            statutLigneFacturation: expect.any(Object),
            flagDestinationPdp: expect.any(Object),
            identifiantDestinatairePdp: expect.any(Object),
            designationLibellePdp: expect.any(Object),
            contactDestinatairePdp: expect.any(Object),
            dateDebutUtilisation: expect.any(Object),
            dateFinUtilisation: expect.any(Object),
            statutPdp: expect.any(Object),
            statutEngagement: expect.any(Object),
            statutService: expect.any(Object),
            gestionEngagementService: expect.any(Object),
            statutMoa: expect.any(Object),
            statutMoaUnique: expect.any(Object),
            getsionStatutMisePaiement: expect.any(Object),
            modificationDate: expect.any(Object),
            recipientRoutingCode: expect.any(Object),
            recipientSirenDetails: expect.any(Object),
            recipientSiretDetails: expect.any(Object),
          })
        );
      });
    });

    describe('getReferenceDetails', () => {
      it('should return NewReferenceDetails for default ReferenceDetails initial value', () => {
        // eslint-disable-next-line @typescript-eslint/no-unused-vars
        const formGroup = service.createReferenceDetailsFormGroup(sampleWithNewData);

        const referenceDetails = service.getReferenceDetails(formGroup) as any;

        expect(referenceDetails).toMatchObject(sampleWithNewData);
      });

      it('should return NewReferenceDetails for empty ReferenceDetails initial value', () => {
        const formGroup = service.createReferenceDetailsFormGroup();

        const referenceDetails = service.getReferenceDetails(formGroup) as any;

        expect(referenceDetails).toMatchObject({});
      });

      it('should return IReferenceDetails', () => {
        const formGroup = service.createReferenceDetailsFormGroup(sampleWithRequiredData);

        const referenceDetails = service.getReferenceDetails(formGroup) as any;

        expect(referenceDetails).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IReferenceDetails should not enable id FormControl', () => {
        const formGroup = service.createReferenceDetailsFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewReferenceDetails should disable id FormControl', () => {
        const formGroup = service.createReferenceDetailsFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../address-line.test-samples';

import { AddressLineFormService } from './address-line-form.service';

describe('AddressLine Form Service', () => {
  let service: AddressLineFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AddressLineFormService);
  });

  describe('Service methods', () => {
    describe('createAddressLineFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAddressLineFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            addressLineCode: expect.any(Object),
            applicationDate: expect.any(Object),
            codeTypeModification: expect.any(Object),
            modificationId: expect.any(Object),
            entityType: expect.any(Object),
            invoicingLineStatus: expect.any(Object),
            platformType: expect.any(Object),
            platformReceptionRegNumber: expect.any(Object),
            pdpSocialRaison: expect.any(Object),
            pdpCommercialName: expect.any(Object),
            platformReceptionDataContact: expect.any(Object),
            platformPeriodStart: expect.any(Object),
            platformPeriodEnd: expect.any(Object),
            platformReceptionState: expect.any(Object),
            managementLegalEngagement: expect.any(Object),
            managementService: expect.any(Object),
            managementServiceOrLegal: expect.any(Object),
            moa: expect.any(Object),
            moaOnly: expect.any(Object),
            managementStatePayment: expect.any(Object),
            modificationDate: expect.any(Object),
            pkRoutingCode: expect.any(Object),
            fkAddressLineSiren: expect.any(Object),
            fkAddressLineSiret: expect.any(Object),
          })
        );
      });

      it('passing IAddressLine should create a new form with FormGroup', () => {
        const formGroup = service.createAddressLineFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            addressLineCode: expect.any(Object),
            applicationDate: expect.any(Object),
            codeTypeModification: expect.any(Object),
            modificationId: expect.any(Object),
            entityType: expect.any(Object),
            invoicingLineStatus: expect.any(Object),
            platformType: expect.any(Object),
            platformReceptionRegNumber: expect.any(Object),
            pdpSocialRaison: expect.any(Object),
            pdpCommercialName: expect.any(Object),
            platformReceptionDataContact: expect.any(Object),
            platformPeriodStart: expect.any(Object),
            platformPeriodEnd: expect.any(Object),
            platformReceptionState: expect.any(Object),
            managementLegalEngagement: expect.any(Object),
            managementService: expect.any(Object),
            managementServiceOrLegal: expect.any(Object),
            moa: expect.any(Object),
            moaOnly: expect.any(Object),
            managementStatePayment: expect.any(Object),
            modificationDate: expect.any(Object),
            pkRoutingCode: expect.any(Object),
            fkAddressLineSiren: expect.any(Object),
            fkAddressLineSiret: expect.any(Object),
          })
        );
      });
    });

    describe('getAddressLine', () => {
      it('should return NewAddressLine for default AddressLine initial value', () => {
        // eslint-disable-next-line @typescript-eslint/no-unused-vars
        const formGroup = service.createAddressLineFormGroup(sampleWithNewData);

        const addressLine = service.getAddressLine(formGroup) as any;

        expect(addressLine).toMatchObject(sampleWithNewData);
      });

      it('should return NewAddressLine for empty AddressLine initial value', () => {
        const formGroup = service.createAddressLineFormGroup();

        const addressLine = service.getAddressLine(formGroup) as any;

        expect(addressLine).toMatchObject({});
      });

      it('should return IAddressLine', () => {
        const formGroup = service.createAddressLineFormGroup(sampleWithRequiredData);

        const addressLine = service.getAddressLine(formGroup) as any;

        expect(addressLine).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAddressLine should not enable id FormControl', () => {
        const formGroup = service.createAddressLineFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAddressLine should disable id FormControl', () => {
        const formGroup = service.createAddressLineFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

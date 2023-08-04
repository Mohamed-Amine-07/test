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
            addressLineId: expect.any(Object),
            invoicingLineStatus: expect.any(Object),
            pdpDestinationFlag: expect.any(Object),
            pdpDestinationIdentifier: expect.any(Object),
            pdpLabelDesignation: expect.any(Object),
            pdpRecipientContact: expect.any(Object),
            dateOfUseStart: expect.any(Object),
            dateOfUseEnd: expect.any(Object),
            pdpStatus: expect.any(Object),
            engagementStatus: expect.any(Object),
            serviceStatus: expect.any(Object),
            engagementServiceManagement: expect.any(Object),
            moaStatus: expect.any(Object),
            uniqueMoaStatus: expect.any(Object),
            paymentStatusManagement: expect.any(Object),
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
            addressLineId: expect.any(Object),
            invoicingLineStatus: expect.any(Object),
            pdpDestinationFlag: expect.any(Object),
            pdpDestinationIdentifier: expect.any(Object),
            pdpLabelDesignation: expect.any(Object),
            pdpRecipientContact: expect.any(Object),
            dateOfUseStart: expect.any(Object),
            dateOfUseEnd: expect.any(Object),
            pdpStatus: expect.any(Object),
            engagementStatus: expect.any(Object),
            serviceStatus: expect.any(Object),
            engagementServiceManagement: expect.any(Object),
            moaStatus: expect.any(Object),
            uniqueMoaStatus: expect.any(Object),
            paymentStatusManagement: expect.any(Object),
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

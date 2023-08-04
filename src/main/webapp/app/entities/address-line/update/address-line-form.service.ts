import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IAddressLine, NewAddressLine } from '../address-line.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAddressLine for edit and NewAddressLineFormGroupInput for create.
 */
type AddressLineFormGroupInput = IAddressLine | PartialWithRequiredKeyOf<NewAddressLine>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IAddressLine | NewAddressLine> = Omit<T, 'dateOfUseStart' | 'dateOfUseEnd' | 'modificationDate'> & {
  dateOfUseStart?: string | null;
  dateOfUseEnd?: string | null;
  modificationDate?: string | null;
};

type AddressLineFormRawValue = FormValueOf<IAddressLine>;

type NewAddressLineFormRawValue = FormValueOf<NewAddressLine>;

type AddressLineFormDefaults = Pick<
  NewAddressLine,
  | 'id'
  | 'pdpDestinationFlag'
  | 'dateOfUseStart'
  | 'dateOfUseEnd'
  | 'engagementStatus'
  | 'serviceStatus'
  | 'engagementServiceManagement'
  | 'uniqueMoaStatus'
  | 'paymentStatusManagement'
  | 'modificationDate'
>;

type AddressLineFormGroupContent = {
  id: FormControl<AddressLineFormRawValue['id'] | NewAddressLine['id']>;
  addressLineId: FormControl<AddressLineFormRawValue['addressLineId']>;
  invoicingLineStatus: FormControl<AddressLineFormRawValue['invoicingLineStatus']>;
  pdpDestinationFlag: FormControl<AddressLineFormRawValue['pdpDestinationFlag']>;
  pdpDestinationIdentifier: FormControl<AddressLineFormRawValue['pdpDestinationIdentifier']>;
  pdpLabelDesignation: FormControl<AddressLineFormRawValue['pdpLabelDesignation']>;
  pdpRecipientContact: FormControl<AddressLineFormRawValue['pdpRecipientContact']>;
  dateOfUseStart: FormControl<AddressLineFormRawValue['dateOfUseStart']>;
  dateOfUseEnd: FormControl<AddressLineFormRawValue['dateOfUseEnd']>;
  pdpStatus: FormControl<AddressLineFormRawValue['pdpStatus']>;
  engagementStatus: FormControl<AddressLineFormRawValue['engagementStatus']>;
  serviceStatus: FormControl<AddressLineFormRawValue['serviceStatus']>;
  engagementServiceManagement: FormControl<AddressLineFormRawValue['engagementServiceManagement']>;
  moaStatus: FormControl<AddressLineFormRawValue['moaStatus']>;
  uniqueMoaStatus: FormControl<AddressLineFormRawValue['uniqueMoaStatus']>;
  paymentStatusManagement: FormControl<AddressLineFormRawValue['paymentStatusManagement']>;
  modificationDate: FormControl<AddressLineFormRawValue['modificationDate']>;
  pkRoutingCode: FormControl<AddressLineFormRawValue['pkRoutingCode']>;
  fkAddressLineSiren: FormControl<AddressLineFormRawValue['fkAddressLineSiren']>;
  fkAddressLineSiret: FormControl<AddressLineFormRawValue['fkAddressLineSiret']>;
};

export type AddressLineFormGroup = FormGroup<AddressLineFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AddressLineFormService {
  createAddressLineFormGroup(addressLine: AddressLineFormGroupInput = { id: null }): AddressLineFormGroup {
    const addressLineRawValue = this.convertAddressLineToAddressLineRawValue({
      ...this.getFormDefaults(),
      ...addressLine,
    });
    return new FormGroup<AddressLineFormGroupContent>({
      id: new FormControl(
        { value: addressLineRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        }
      ),
      addressLineId: new FormControl(addressLineRawValue.addressLineId, {
        validators: [Validators.required, Validators.maxLength(50)],
      }),
      invoicingLineStatus: new FormControl(addressLineRawValue.invoicingLineStatus, {
        validators: [Validators.maxLength(50)],
      }),
      pdpDestinationFlag: new FormControl(addressLineRawValue.pdpDestinationFlag),
      pdpDestinationIdentifier: new FormControl(addressLineRawValue.pdpDestinationIdentifier, {
        validators: [Validators.maxLength(50)],
      }),
      pdpLabelDesignation: new FormControl(addressLineRawValue.pdpLabelDesignation, {
        validators: [Validators.maxLength(50)],
      }),
      pdpRecipientContact: new FormControl(addressLineRawValue.pdpRecipientContact, {
        validators: [Validators.maxLength(50)],
      }),
      dateOfUseStart: new FormControl(addressLineRawValue.dateOfUseStart),
      dateOfUseEnd: new FormControl(addressLineRawValue.dateOfUseEnd),
      pdpStatus: new FormControl(addressLineRawValue.pdpStatus, {
        validators: [Validators.maxLength(50)],
      }),
      engagementStatus: new FormControl(addressLineRawValue.engagementStatus),
      serviceStatus: new FormControl(addressLineRawValue.serviceStatus),
      engagementServiceManagement: new FormControl(addressLineRawValue.engagementServiceManagement),
      moaStatus: new FormControl(addressLineRawValue.moaStatus),
      uniqueMoaStatus: new FormControl(addressLineRawValue.uniqueMoaStatus),
      paymentStatusManagement: new FormControl(addressLineRawValue.paymentStatusManagement),
      modificationDate: new FormControl(addressLineRawValue.modificationDate),
      pkRoutingCode: new FormControl(addressLineRawValue.pkRoutingCode),
      fkAddressLineSiren: new FormControl(addressLineRawValue.fkAddressLineSiren),
      fkAddressLineSiret: new FormControl(addressLineRawValue.fkAddressLineSiret),
    });
  }

  getAddressLine(form: AddressLineFormGroup): IAddressLine | NewAddressLine {
    return this.convertAddressLineRawValueToAddressLine(form.getRawValue() as AddressLineFormRawValue | NewAddressLineFormRawValue);
  }

  resetForm(form: AddressLineFormGroup, addressLine: AddressLineFormGroupInput): void {
    const addressLineRawValue = this.convertAddressLineToAddressLineRawValue({ ...this.getFormDefaults(), ...addressLine });
    form.reset(
      {
        ...addressLineRawValue,
        id: { value: addressLineRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): AddressLineFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      pdpDestinationFlag: false,
      dateOfUseStart: currentTime,
      dateOfUseEnd: currentTime,
      engagementStatus: false,
      serviceStatus: false,
      engagementServiceManagement: false,
      uniqueMoaStatus: false,
      paymentStatusManagement: false,
      modificationDate: currentTime,
    };
  }

  private convertAddressLineRawValueToAddressLine(
    rawAddressLine: AddressLineFormRawValue | NewAddressLineFormRawValue
  ): IAddressLine | NewAddressLine {
    return {
      ...rawAddressLine,
      dateOfUseStart: dayjs(rawAddressLine.dateOfUseStart, DATE_TIME_FORMAT),
      dateOfUseEnd: dayjs(rawAddressLine.dateOfUseEnd, DATE_TIME_FORMAT),
      modificationDate: dayjs(rawAddressLine.modificationDate, DATE_TIME_FORMAT),
    };
  }

  private convertAddressLineToAddressLineRawValue(
    addressLine: IAddressLine | (Partial<NewAddressLine> & AddressLineFormDefaults)
  ): AddressLineFormRawValue | PartialWithRequiredKeyOf<NewAddressLineFormRawValue> {
    return {
      ...addressLine,
      dateOfUseStart: addressLine.dateOfUseStart ? addressLine.dateOfUseStart.format(DATE_TIME_FORMAT) : undefined,
      dateOfUseEnd: addressLine.dateOfUseEnd ? addressLine.dateOfUseEnd.format(DATE_TIME_FORMAT) : undefined,
      modificationDate: addressLine.modificationDate ? addressLine.modificationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

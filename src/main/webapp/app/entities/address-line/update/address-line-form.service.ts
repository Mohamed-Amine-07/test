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
type FormValueOf<T extends IAddressLine | NewAddressLine> = Omit<
  T,
  'applicationDate' | 'platformPeriodStart' | 'platformPeriodEnd' | 'modificationDate'
> & {
  applicationDate?: string | null;
  platformPeriodStart?: string | null;
  platformPeriodEnd?: string | null;
  modificationDate?: string | null;
};

type AddressLineFormRawValue = FormValueOf<IAddressLine>;

type NewAddressLineFormRawValue = FormValueOf<NewAddressLine>;

type AddressLineFormDefaults = Pick<
  NewAddressLine,
  | 'id'
  | 'applicationDate'
  | 'platformPeriodStart'
  | 'platformPeriodEnd'
  | 'managementLegalEngagement'
  | 'managementService'
  | 'managementServiceOrLegal'
  | 'moa'
  | 'moaOnly'
  | 'managementStatePayment'
  | 'modificationDate'
>;

type AddressLineFormGroupContent = {
  id: FormControl<AddressLineFormRawValue['id'] | NewAddressLine['id']>;
  addressLineCode: FormControl<AddressLineFormRawValue['addressLineCode']>;
  applicationDate: FormControl<AddressLineFormRawValue['applicationDate']>;
  codeTypeModification: FormControl<AddressLineFormRawValue['codeTypeModification']>;
  modificationId: FormControl<AddressLineFormRawValue['modificationId']>;
  entityType: FormControl<AddressLineFormRawValue['entityType']>;
  invoicingLineStatus: FormControl<AddressLineFormRawValue['invoicingLineStatus']>;
  platformType: FormControl<AddressLineFormRawValue['platformType']>;
  platformReceptionRegNumber: FormControl<AddressLineFormRawValue['platformReceptionRegNumber']>;
  pdpSocialRaison: FormControl<AddressLineFormRawValue['pdpSocialRaison']>;
  pdpCommercialName: FormControl<AddressLineFormRawValue['pdpCommercialName']>;
  platformReceptionDataContact: FormControl<AddressLineFormRawValue['platformReceptionDataContact']>;
  platformPeriodStart: FormControl<AddressLineFormRawValue['platformPeriodStart']>;
  platformPeriodEnd: FormControl<AddressLineFormRawValue['platformPeriodEnd']>;
  platformReceptionState: FormControl<AddressLineFormRawValue['platformReceptionState']>;
  managementLegalEngagement: FormControl<AddressLineFormRawValue['managementLegalEngagement']>;
  managementService: FormControl<AddressLineFormRawValue['managementService']>;
  managementServiceOrLegal: FormControl<AddressLineFormRawValue['managementServiceOrLegal']>;
  moa: FormControl<AddressLineFormRawValue['moa']>;
  moaOnly: FormControl<AddressLineFormRawValue['moaOnly']>;
  managementStatePayment: FormControl<AddressLineFormRawValue['managementStatePayment']>;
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
      addressLineCode: new FormControl(addressLineRawValue.addressLineCode, {
        validators: [Validators.required, Validators.maxLength(125)],
      }),
      applicationDate: new FormControl(addressLineRawValue.applicationDate),
      codeTypeModification: new FormControl(addressLineRawValue.codeTypeModification, {
        validators: [Validators.required],
      }),
      modificationId: new FormControl(addressLineRawValue.modificationId, {
        validators: [Validators.required, Validators.maxLength(50)],
      }),
      entityType: new FormControl(addressLineRawValue.entityType, {
        validators: [Validators.required],
      }),
      invoicingLineStatus: new FormControl(addressLineRawValue.invoicingLineStatus, {
        validators: [Validators.required],
      }),
      platformType: new FormControl(addressLineRawValue.platformType, {
        validators: [Validators.required],
      }),
      platformReceptionRegNumber: new FormControl(addressLineRawValue.platformReceptionRegNumber, {
        validators: [Validators.required],
      }),
      pdpSocialRaison: new FormControl(addressLineRawValue.pdpSocialRaison, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      pdpCommercialName: new FormControl(addressLineRawValue.pdpCommercialName, {
        validators: [Validators.maxLength(100)],
      }),
      platformReceptionDataContact: new FormControl(addressLineRawValue.platformReceptionDataContact, {
        validators: [Validators.maxLength(100)],
      }),
      platformPeriodStart: new FormControl(addressLineRawValue.platformPeriodStart),
      platformPeriodEnd: new FormControl(addressLineRawValue.platformPeriodEnd),
      platformReceptionState: new FormControl(addressLineRawValue.platformReceptionState, {
        validators: [Validators.required],
      }),
      managementLegalEngagement: new FormControl(addressLineRawValue.managementLegalEngagement),
      managementService: new FormControl(addressLineRawValue.managementService),
      managementServiceOrLegal: new FormControl(addressLineRawValue.managementServiceOrLegal),
      moa: new FormControl(addressLineRawValue.moa),
      moaOnly: new FormControl(addressLineRawValue.moaOnly),
      managementStatePayment: new FormControl(addressLineRawValue.managementStatePayment),
      modificationDate: new FormControl(addressLineRawValue.modificationDate, {
        validators: [Validators.required],
      }),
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
      applicationDate: currentTime,
      platformPeriodStart: currentTime,
      platformPeriodEnd: currentTime,
      managementLegalEngagement: false,
      managementService: false,
      managementServiceOrLegal: false,
      moa: false,
      moaOnly: false,
      managementStatePayment: false,
      modificationDate: currentTime,
    };
  }

  private convertAddressLineRawValueToAddressLine(
    rawAddressLine: AddressLineFormRawValue | NewAddressLineFormRawValue
  ): IAddressLine | NewAddressLine {
    return {
      ...rawAddressLine,
      applicationDate: dayjs(rawAddressLine.applicationDate, DATE_TIME_FORMAT),
      platformPeriodStart: dayjs(rawAddressLine.platformPeriodStart, DATE_TIME_FORMAT),
      platformPeriodEnd: dayjs(rawAddressLine.platformPeriodEnd, DATE_TIME_FORMAT),
      modificationDate: dayjs(rawAddressLine.modificationDate, DATE_TIME_FORMAT),
    };
  }

  private convertAddressLineToAddressLineRawValue(
    addressLine: IAddressLine | (Partial<NewAddressLine> & AddressLineFormDefaults)
  ): AddressLineFormRawValue | PartialWithRequiredKeyOf<NewAddressLineFormRawValue> {
    return {
      ...addressLine,
      applicationDate: addressLine.applicationDate ? addressLine.applicationDate.format(DATE_TIME_FORMAT) : undefined,
      platformPeriodStart: addressLine.platformPeriodStart ? addressLine.platformPeriodStart.format(DATE_TIME_FORMAT) : undefined,
      platformPeriodEnd: addressLine.platformPeriodEnd ? addressLine.platformPeriodEnd.format(DATE_TIME_FORMAT) : undefined,
      modificationDate: addressLine.modificationDate ? addressLine.modificationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators, AbstractControl, ValidationErrors } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IReferenceDetails, NewReferenceDetails } from '../reference-details.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IReferenceDetails for edit and NewReferenceDetailsFormGroupInput for create.
 */
type ReferenceDetailsFormGroupInput = IReferenceDetails | PartialWithRequiredKeyOf<NewReferenceDetails>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IReferenceDetails | NewReferenceDetails> = Omit<
  T,
  'dateDebutUtilisation' | 'dateFinUtilisation' | 'modificationDate'
> & {
  dateDebutUtilisation?: string | null;
  dateFinUtilisation?: string | null;
  modificationDate?: string | null;
};

type ReferenceDetailsFormRawValue = FormValueOf<IReferenceDetails>;

type NewReferenceDetailsFormRawValue = FormValueOf<NewReferenceDetails>;

type ReferenceDetailsFormDefaults = Pick<
  NewReferenceDetails,
  | 'id'
  | 'dateDebutUtilisation'
  | 'dateFinUtilisation'
  | 'statutEngagement'
  | 'statutService'
  | 'gestionEngagementService'
  | 'statutMoa'
  | 'statutMoaUnique'
  | 'getsionStatutMisePaiement'
  | 'modificationDate'
>;

type ReferenceDetailsFormGroupContent = {
  id: FormControl<ReferenceDetailsFormRawValue['id'] | NewReferenceDetails['id']>;
  statutLigneFacturation: FormControl<ReferenceDetailsFormRawValue['statutLigneFacturation']>;
  flagDestinationPdp: FormControl<ReferenceDetailsFormRawValue['flagDestinationPdp']>;
  identifiantDestinatairePdp: FormControl<ReferenceDetailsFormRawValue['identifiantDestinatairePdp']>;
  designationLibellePdp: FormControl<ReferenceDetailsFormRawValue['designationLibellePdp']>;
  contactDestinatairePdp: FormControl<ReferenceDetailsFormRawValue['contactDestinatairePdp']>;
  dateDebutUtilisation: FormControl<ReferenceDetailsFormRawValue['dateDebutUtilisation']>;
  dateFinUtilisation: FormControl<ReferenceDetailsFormRawValue['dateFinUtilisation']>;
  statutPdp: FormControl<ReferenceDetailsFormRawValue['statutPdp']>;
  statutEngagement: FormControl<ReferenceDetailsFormRawValue['statutEngagement']>;
  statutService: FormControl<ReferenceDetailsFormRawValue['statutService']>;
  gestionEngagementService: FormControl<ReferenceDetailsFormRawValue['gestionEngagementService']>;
  statutMoa: FormControl<ReferenceDetailsFormRawValue['statutMoa']>;
  statutMoaUnique: FormControl<ReferenceDetailsFormRawValue['statutMoaUnique']>;
  getsionStatutMisePaiement: FormControl<ReferenceDetailsFormRawValue['getsionStatutMisePaiement']>;
  modificationDate: FormControl<ReferenceDetailsFormRawValue['modificationDate']>;
  recipientRoutingCode: FormControl<ReferenceDetailsFormRawValue['recipientRoutingCode']>;
  recipientSirenDetails: FormControl<ReferenceDetailsFormRawValue['recipientSirenDetails']>;
  recipientSiretDetails: FormControl<ReferenceDetailsFormRawValue['recipientSiretDetails']>;
};

export type ReferenceDetailsFormGroup = FormGroup<ReferenceDetailsFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ReferenceDetailsFormService {
  createReferenceDetailsFormGroup(referenceDetails: ReferenceDetailsFormGroupInput = { id: null }): ReferenceDetailsFormGroup {
    const referenceDetailsRawValue = this.convertReferenceDetailsToReferenceDetailsRawValue({
      ...this.getFormDefaults(),
      ...referenceDetails,
    });
    const atLeastOneFieldIsRequired = (control: AbstractControl): ValidationErrors | null => {
      const recipientRoutingCode = control.get('recipientRoutingCode')?.value;

      const recipientSirenDetails = control.get('recipientSirenDetails')?.value;
      const recipientSiretDetails = control.get('recipientSiretDetails')?.value;

      if (!recipientRoutingCode && !recipientSirenDetails && !recipientSiretDetails) {
        return { atLeastOneFieldIsRequired: true };
      }

      return null;
    };

    return new FormGroup<ReferenceDetailsFormGroupContent>(
      {
        id: new FormControl(
          { value: referenceDetailsRawValue.id, disabled: true },
          {
            nonNullable: true,
            validators: [Validators.required],
          }
        ),
        statutLigneFacturation: new FormControl(referenceDetailsRawValue.statutLigneFacturation, {
          validators: [Validators.required, Validators.maxLength(7)],
        }),
        flagDestinationPdp: new FormControl(referenceDetailsRawValue.flagDestinationPdp),
        identifiantDestinatairePdp: new FormControl(referenceDetailsRawValue.identifiantDestinatairePdp, {
          validators: [Validators.maxLength(30)],
        }),
        designationLibellePdp: new FormControl(referenceDetailsRawValue.designationLibellePdp, {
          validators: [Validators.maxLength(100)],
        }),
        contactDestinatairePdp: new FormControl(referenceDetailsRawValue.contactDestinatairePdp, {
          validators: [Validators.maxLength(100)],
        }),
        dateDebutUtilisation: new FormControl(referenceDetailsRawValue.dateDebutUtilisation),
        dateFinUtilisation: new FormControl(referenceDetailsRawValue.dateFinUtilisation),
        statutPdp: new FormControl(referenceDetailsRawValue.statutPdp),
        statutEngagement: new FormControl(referenceDetailsRawValue.statutEngagement),
        statutService: new FormControl(referenceDetailsRawValue.statutService),
        gestionEngagementService: new FormControl(referenceDetailsRawValue.gestionEngagementService),
        statutMoa: new FormControl(referenceDetailsRawValue.statutMoa),
        statutMoaUnique: new FormControl(referenceDetailsRawValue.statutMoaUnique),
        getsionStatutMisePaiement: new FormControl(referenceDetailsRawValue.getsionStatutMisePaiement),
        modificationDate: new FormControl(referenceDetailsRawValue.modificationDate),
        recipientRoutingCode: new FormControl(referenceDetailsRawValue.recipientRoutingCode),
        recipientSirenDetails: new FormControl(referenceDetailsRawValue.recipientSirenDetails),
        recipientSiretDetails: new FormControl(referenceDetailsRawValue.recipientSiretDetails),
      },
      { validators: atLeastOneFieldIsRequired }
    );
  }

  getReferenceDetails(form: ReferenceDetailsFormGroup): IReferenceDetails | NewReferenceDetails {
    return this.convertReferenceDetailsRawValueToReferenceDetails(
      form.getRawValue() as ReferenceDetailsFormRawValue | NewReferenceDetailsFormRawValue
    );
  }

  resetForm(form: ReferenceDetailsFormGroup, referenceDetails: ReferenceDetailsFormGroupInput): void {
    const referenceDetailsRawValue = this.convertReferenceDetailsToReferenceDetailsRawValue({
      ...this.getFormDefaults(),
      ...referenceDetails,
    });
    form.reset(
      {
        ...referenceDetailsRawValue,
        id: { value: referenceDetailsRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): ReferenceDetailsFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      dateDebutUtilisation: currentTime,
      dateFinUtilisation: currentTime,
      statutEngagement: false,
      statutService: false,
      gestionEngagementService: false,
      statutMoa: false,
      statutMoaUnique: false,
      getsionStatutMisePaiement: false,
      modificationDate: currentTime,
    };
  }

  private convertReferenceDetailsRawValueToReferenceDetails(
    rawReferenceDetails: ReferenceDetailsFormRawValue | NewReferenceDetailsFormRawValue
  ): IReferenceDetails | NewReferenceDetails {
    return {
      ...rawReferenceDetails,
      dateDebutUtilisation: dayjs(rawReferenceDetails.dateDebutUtilisation, DATE_TIME_FORMAT),
      dateFinUtilisation: dayjs(rawReferenceDetails.dateFinUtilisation, DATE_TIME_FORMAT),
      modificationDate: dayjs(rawReferenceDetails.modificationDate, DATE_TIME_FORMAT),
    };
  }

  private convertReferenceDetailsToReferenceDetailsRawValue(
    referenceDetails: IReferenceDetails | (Partial<NewReferenceDetails> & ReferenceDetailsFormDefaults)
  ): ReferenceDetailsFormRawValue | PartialWithRequiredKeyOf<NewReferenceDetailsFormRawValue> {
    return {
      ...referenceDetails,
      dateDebutUtilisation: referenceDetails.dateDebutUtilisation
        ? referenceDetails.dateDebutUtilisation.format(DATE_TIME_FORMAT)
        : undefined,
      dateFinUtilisation: referenceDetails.dateFinUtilisation ? referenceDetails.dateFinUtilisation.format(DATE_TIME_FORMAT) : undefined,
      modificationDate: referenceDetails.modificationDate ? referenceDetails.modificationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

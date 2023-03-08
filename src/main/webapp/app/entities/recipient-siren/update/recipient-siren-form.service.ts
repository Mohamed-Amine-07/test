import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IRecipientSiren, NewRecipientSiren } from '../recipient-siren.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IRecipientSiren for edit and NewRecipientSirenFormGroupInput for create.
 */
type RecipientSirenFormGroupInput = IRecipientSiren | PartialWithRequiredKeyOf<NewRecipientSiren>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IRecipientSiren | NewRecipientSiren> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

type RecipientSirenFormRawValue = FormValueOf<IRecipientSiren>;

type NewRecipientSirenFormRawValue = FormValueOf<NewRecipientSiren>;

type RecipientSirenFormDefaults = Pick<NewRecipientSiren, 'id' | 'modificationDate'>;

type RecipientSirenFormGroupContent = {
  id: FormControl<RecipientSirenFormRawValue['id'] | NewRecipientSiren['id']>;
  identifiantLigneAdressage: FormControl<RecipientSirenFormRawValue['identifiantLigneAdressage']>;
  sirenDestinataire: FormControl<RecipientSirenFormRawValue['sirenDestinataire']>;
  raisonSocialeDestinataire: FormControl<RecipientSirenFormRawValue['raisonSocialeDestinataire']>;
  typeEntiteDestinataire: FormControl<RecipientSirenFormRawValue['typeEntiteDestinataire']>;
  modificationDate: FormControl<RecipientSirenFormRawValue['modificationDate']>;
};

export type RecipientSirenFormGroup = FormGroup<RecipientSirenFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class RecipientSirenFormService {
  createRecipientSirenFormGroup(recipientSiren: RecipientSirenFormGroupInput = { id: null }): RecipientSirenFormGroup {
    const recipientSirenRawValue = this.convertRecipientSirenToRecipientSirenRawValue({
      ...this.getFormDefaults(),
      ...recipientSiren,
    });
    return new FormGroup<RecipientSirenFormGroupContent>({
      id: new FormControl(
        { value: recipientSirenRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        }
      ),
      identifiantLigneAdressage: new FormControl(recipientSirenRawValue.identifiantLigneAdressage, {
        validators: [Validators.maxLength(73)],
      }),
      sirenDestinataire: new FormControl(recipientSirenRawValue.sirenDestinataire, {
        validators: [Validators.maxLength(9)],
      }),
      raisonSocialeDestinataire: new FormControl(recipientSirenRawValue.raisonSocialeDestinataire, {
        validators: [Validators.maxLength(100)],
      }),
      typeEntiteDestinataire: new FormControl(recipientSirenRawValue.typeEntiteDestinataire),
      modificationDate: new FormControl(recipientSirenRawValue.modificationDate),
    });
  }

  getRecipientSiren(form: RecipientSirenFormGroup): IRecipientSiren | NewRecipientSiren {
    return this.convertRecipientSirenRawValueToRecipientSiren(
      form.getRawValue() as RecipientSirenFormRawValue | NewRecipientSirenFormRawValue
    );
  }

  resetForm(form: RecipientSirenFormGroup, recipientSiren: RecipientSirenFormGroupInput): void {
    const recipientSirenRawValue = this.convertRecipientSirenToRecipientSirenRawValue({ ...this.getFormDefaults(), ...recipientSiren });
    form.reset(
      {
        ...recipientSirenRawValue,
        id: { value: recipientSirenRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): RecipientSirenFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      modificationDate: currentTime,
    };
  }

  private convertRecipientSirenRawValueToRecipientSiren(
    rawRecipientSiren: RecipientSirenFormRawValue | NewRecipientSirenFormRawValue
  ): IRecipientSiren | NewRecipientSiren {
    return {
      ...rawRecipientSiren,
      modificationDate: dayjs(rawRecipientSiren.modificationDate, DATE_TIME_FORMAT),
    };
  }

  private convertRecipientSirenToRecipientSirenRawValue(
    recipientSiren: IRecipientSiren | (Partial<NewRecipientSiren> & RecipientSirenFormDefaults)
  ): RecipientSirenFormRawValue | PartialWithRequiredKeyOf<NewRecipientSirenFormRawValue> {
    return {
      ...recipientSiren,
      modificationDate: recipientSiren.modificationDate ? recipientSiren.modificationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

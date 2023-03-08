import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IRecipientSiret, NewRecipientSiret } from '../recipient-siret.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IRecipientSiret for edit and NewRecipientSiretFormGroupInput for create.
 */
type RecipientSiretFormGroupInput = IRecipientSiret | PartialWithRequiredKeyOf<NewRecipientSiret>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IRecipientSiret | NewRecipientSiret> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

type RecipientSiretFormRawValue = FormValueOf<IRecipientSiret>;

type NewRecipientSiretFormRawValue = FormValueOf<NewRecipientSiret>;

type RecipientSiretFormDefaults = Pick<NewRecipientSiret, 'id' | 'modificationDate'>;

type RecipientSiretFormGroupContent = {
  id: FormControl<RecipientSiretFormRawValue['id'] | NewRecipientSiret['id']>;
  modificationDate: FormControl<RecipientSiretFormRawValue['modificationDate']>;
  recipientSiren: FormControl<RecipientSiretFormRawValue['recipientSiren']>;
};

export type RecipientSiretFormGroup = FormGroup<RecipientSiretFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class RecipientSiretFormService {
  createRecipientSiretFormGroup(recipientSiret: RecipientSiretFormGroupInput = { id: null }): RecipientSiretFormGroup {
    const recipientSiretRawValue = this.convertRecipientSiretToRecipientSiretRawValue({
      ...this.getFormDefaults(),
      ...recipientSiret,
    });
    return new FormGroup<RecipientSiretFormGroupContent>({
      id: new FormControl(
        { value: recipientSiretRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        }
      ),
      modificationDate: new FormControl(recipientSiretRawValue.modificationDate),
      recipientSiren: new FormControl(recipientSiretRawValue.recipientSiren),
    });
  }

  getRecipientSiret(form: RecipientSiretFormGroup): IRecipientSiret | NewRecipientSiret {
    return this.convertRecipientSiretRawValueToRecipientSiret(
      form.getRawValue() as RecipientSiretFormRawValue | NewRecipientSiretFormRawValue
    );
  }

  resetForm(form: RecipientSiretFormGroup, recipientSiret: RecipientSiretFormGroupInput): void {
    const recipientSiretRawValue = this.convertRecipientSiretToRecipientSiretRawValue({ ...this.getFormDefaults(), ...recipientSiret });
    form.reset(
      {
        ...recipientSiretRawValue,
        id: { value: recipientSiretRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): RecipientSiretFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      modificationDate: currentTime,
    };
  }

  private convertRecipientSiretRawValueToRecipientSiret(
    rawRecipientSiret: RecipientSiretFormRawValue | NewRecipientSiretFormRawValue
  ): IRecipientSiret | NewRecipientSiret {
    return {
      ...rawRecipientSiret,
      modificationDate: dayjs(rawRecipientSiret.modificationDate, DATE_TIME_FORMAT),
    };
  }

  private convertRecipientSiretToRecipientSiretRawValue(
    recipientSiret: IRecipientSiret | (Partial<NewRecipientSiret> & RecipientSiretFormDefaults)
  ): RecipientSiretFormRawValue | PartialWithRequiredKeyOf<NewRecipientSiretFormRawValue> {
    return {
      ...recipientSiret,
      modificationDate: recipientSiret.modificationDate ? recipientSiret.modificationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IRecipientRoutingCode, NewRecipientRoutingCode } from '../recipient-routing-code.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IRecipientRoutingCode for edit and NewRecipientRoutingCodeFormGroupInput for create.
 */
type RecipientRoutingCodeFormGroupInput = IRecipientRoutingCode | PartialWithRequiredKeyOf<NewRecipientRoutingCode>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IRecipientRoutingCode | NewRecipientRoutingCode> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

type RecipientRoutingCodeFormRawValue = FormValueOf<IRecipientRoutingCode>;

type NewRecipientRoutingCodeFormRawValue = FormValueOf<NewRecipientRoutingCode>;

type RecipientRoutingCodeFormDefaults = Pick<NewRecipientRoutingCode, 'id' | 'modificationDate'>;

type RecipientRoutingCodeFormGroupContent = {
  id: FormControl<RecipientRoutingCodeFormRawValue['id'] | NewRecipientRoutingCode['id']>;
  codeRoutageDestinataire: FormControl<RecipientRoutingCodeFormRawValue['codeRoutageDestinataire']>;
  libelleCodeRoutageDestinataire: FormControl<RecipientRoutingCodeFormRawValue['libelleCodeRoutageDestinataire']>;
  typeCodeRoutageDestinataire: FormControl<RecipientRoutingCodeFormRawValue['typeCodeRoutageDestinataire']>;
  modificationDate: FormControl<RecipientRoutingCodeFormRawValue['modificationDate']>;
  recipientSiret: FormControl<RecipientRoutingCodeFormRawValue['recipientSiret']>;
};

export type RecipientRoutingCodeFormGroup = FormGroup<RecipientRoutingCodeFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class RecipientRoutingCodeFormService {
  createRecipientRoutingCodeFormGroup(
    recipientRoutingCode: RecipientRoutingCodeFormGroupInput = { id: null }
  ): RecipientRoutingCodeFormGroup {
    const recipientRoutingCodeRawValue = this.convertRecipientRoutingCodeToRecipientRoutingCodeRawValue({
      ...this.getFormDefaults(),
      ...recipientRoutingCode,
    });
    return new FormGroup<RecipientRoutingCodeFormGroupContent>({
      id: new FormControl(
        { value: recipientRoutingCodeRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        }
      ),
      codeRoutageDestinataire: new FormControl(recipientRoutingCodeRawValue.codeRoutageDestinataire, {
        validators: [Validators.maxLength(50)],
      }),
      libelleCodeRoutageDestinataire: new FormControl(recipientRoutingCodeRawValue.libelleCodeRoutageDestinataire, {
        validators: [Validators.maxLength(100)],
      }),
      typeCodeRoutageDestinataire: new FormControl(recipientRoutingCodeRawValue.typeCodeRoutageDestinataire, {
        validators: [Validators.maxLength(10)],
      }),
      modificationDate: new FormControl(recipientRoutingCodeRawValue.modificationDate),
      recipientSiret: new FormControl(recipientRoutingCodeRawValue.recipientSiret),
    });
  }

  getRecipientRoutingCode(form: RecipientRoutingCodeFormGroup): IRecipientRoutingCode | NewRecipientRoutingCode {
    return this.convertRecipientRoutingCodeRawValueToRecipientRoutingCode(
      form.getRawValue() as RecipientRoutingCodeFormRawValue | NewRecipientRoutingCodeFormRawValue
    );
  }

  resetForm(form: RecipientRoutingCodeFormGroup, recipientRoutingCode: RecipientRoutingCodeFormGroupInput): void {
    const recipientRoutingCodeRawValue = this.convertRecipientRoutingCodeToRecipientRoutingCodeRawValue({
      ...this.getFormDefaults(),
      ...recipientRoutingCode,
    });
    form.reset(
      {
        ...recipientRoutingCodeRawValue,
        id: { value: recipientRoutingCodeRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): RecipientRoutingCodeFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      modificationDate: currentTime,
    };
  }

  private convertRecipientRoutingCodeRawValueToRecipientRoutingCode(
    rawRecipientRoutingCode: RecipientRoutingCodeFormRawValue | NewRecipientRoutingCodeFormRawValue
  ): IRecipientRoutingCode | NewRecipientRoutingCode {
    return {
      ...rawRecipientRoutingCode,
      modificationDate: dayjs(rawRecipientRoutingCode.modificationDate, DATE_TIME_FORMAT),
    };
  }

  private convertRecipientRoutingCodeToRecipientRoutingCodeRawValue(
    recipientRoutingCode: IRecipientRoutingCode | (Partial<NewRecipientRoutingCode> & RecipientRoutingCodeFormDefaults)
  ): RecipientRoutingCodeFormRawValue | PartialWithRequiredKeyOf<NewRecipientRoutingCodeFormRawValue> {
    return {
      ...recipientRoutingCode,
      modificationDate: recipientRoutingCode.modificationDate ? recipientRoutingCode.modificationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

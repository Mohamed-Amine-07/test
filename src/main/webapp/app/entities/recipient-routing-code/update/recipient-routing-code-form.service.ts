import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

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

type RecipientRoutingCodeFormDefaults = Pick<NewRecipientRoutingCode, 'id'>;

type RecipientRoutingCodeFormGroupContent = {
  id: FormControl<IRecipientRoutingCode['id'] | NewRecipientRoutingCode['id']>;
  codeRoutageDestinataire: FormControl<IRecipientRoutingCode['codeRoutageDestinataire']>;
  libelleCodeRoutageDestinataire: FormControl<IRecipientRoutingCode['libelleCodeRoutageDestinataire']>;
  typeCodeRoutageDestinataire: FormControl<IRecipientRoutingCode['typeCodeRoutageDestinataire']>;
  recipientSiret: FormControl<IRecipientRoutingCode['recipientSiret']>;
};

export type RecipientRoutingCodeFormGroup = FormGroup<RecipientRoutingCodeFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class RecipientRoutingCodeFormService {
  createRecipientRoutingCodeFormGroup(
    recipientRoutingCode: RecipientRoutingCodeFormGroupInput = { id: null }
  ): RecipientRoutingCodeFormGroup {
    const recipientRoutingCodeRawValue = {
      ...this.getFormDefaults(),
      ...recipientRoutingCode,
    };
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
      recipientSiret: new FormControl(recipientRoutingCodeRawValue.recipientSiret),
    });
  }

  getRecipientRoutingCode(form: RecipientRoutingCodeFormGroup): IRecipientRoutingCode | NewRecipientRoutingCode {
    return form.getRawValue() as IRecipientRoutingCode | NewRecipientRoutingCode;
  }

  resetForm(form: RecipientRoutingCodeFormGroup, recipientRoutingCode: RecipientRoutingCodeFormGroupInput): void {
    const recipientRoutingCodeRawValue = { ...this.getFormDefaults(), ...recipientRoutingCode };
    form.reset(
      {
        ...recipientRoutingCodeRawValue,
        id: { value: recipientRoutingCodeRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): RecipientRoutingCodeFormDefaults {
    return {
      id: null,
    };
  }
}

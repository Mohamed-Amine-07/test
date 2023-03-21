import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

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

type RecipientSiretFormDefaults = Pick<NewRecipientSiret, 'id'>;

type RecipientSiretFormGroupContent = {
  id: FormControl<IRecipientSiret['id'] | NewRecipientSiret['id']>;
  siretDestinataire: FormControl<IRecipientSiret['siretDestinataire']>;
  type: FormControl<IRecipientSiret['type']>;
  recipientSiren: FormControl<IRecipientSiret['recipientSiren']>;
};

export type RecipientSiretFormGroup = FormGroup<RecipientSiretFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class RecipientSiretFormService {
  createRecipientSiretFormGroup(recipientSiret: RecipientSiretFormGroupInput = { id: null }): RecipientSiretFormGroup {
    const recipientSiretRawValue = {
      ...this.getFormDefaults(),
      ...recipientSiret,
    };
    return new FormGroup<RecipientSiretFormGroupContent>({
      id: new FormControl(
        { value: recipientSiretRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        }
      ),
      siretDestinataire: new FormControl(recipientSiretRawValue.siretDestinataire, {
        validators: [Validators.required, Validators.maxLength(14)],
      }),
      type: new FormControl(recipientSiretRawValue.type),
      recipientSiren: new FormControl(recipientSiretRawValue.recipientSiren),
    });
  }

  getRecipientSiret(form: RecipientSiretFormGroup): IRecipientSiret | NewRecipientSiret {
    return form.getRawValue() as IRecipientSiret | NewRecipientSiret;
  }

  resetForm(form: RecipientSiretFormGroup, recipientSiret: RecipientSiretFormGroupInput): void {
    const recipientSiretRawValue = { ...this.getFormDefaults(), ...recipientSiret };
    form.reset(
      {
        ...recipientSiretRawValue,
        id: { value: recipientSiretRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): RecipientSiretFormDefaults {
    return {
      id: null,
    };
  }
}

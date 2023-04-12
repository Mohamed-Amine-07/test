import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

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

type RecipientSirenFormDefaults = Pick<NewRecipientSiren, 'id'>;

type RecipientSirenFormGroupContent = {
  id: FormControl<IRecipientSiren['id'] | NewRecipientSiren['id']>;
  identifiantLigneAdressage: FormControl<IRecipientSiren['identifiantLigneAdressage']>;
  sirenDestinataire: FormControl<IRecipientSiren['sirenDestinataire']>;
  raisonSocialeDestinataire: FormControl<IRecipientSiren['raisonSocialeDestinataire']>;
  typeEntiteDestinataire: FormControl<IRecipientSiren['typeEntiteDestinataire']>;
};

export type RecipientSirenFormGroup = FormGroup<RecipientSirenFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class RecipientSirenFormService {
  createRecipientSirenFormGroup(recipientSiren: RecipientSirenFormGroupInput = { id: null }): RecipientSirenFormGroup {
    const recipientSirenRawValue = {
      ...this.getFormDefaults(),
      ...recipientSiren,
    };
    return new FormGroup<RecipientSirenFormGroupContent>({
      id: new FormControl(
        { value: recipientSirenRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        }
      ),
      identifiantLigneAdressage: new FormControl(recipientSirenRawValue.identifiantLigneAdressage, {
        validators: [Validators.required, Validators.maxLength(73)],
      }),
      sirenDestinataire: new FormControl(recipientSirenRawValue.sirenDestinataire, {
        validators: [Validators.required, Validators.maxLength(9)],
      }),
      raisonSocialeDestinataire: new FormControl(recipientSirenRawValue.raisonSocialeDestinataire, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      typeEntiteDestinataire: new FormControl(recipientSirenRawValue.typeEntiteDestinataire, {
        validators: [Validators.required],
      }),
    });
  }

  getRecipientSiren(form: RecipientSirenFormGroup): IRecipientSiren | NewRecipientSiren {
    return form.getRawValue() as IRecipientSiren | NewRecipientSiren;
  }

  resetForm(form: RecipientSirenFormGroup, recipientSiren: RecipientSirenFormGroupInput): void {
    const recipientSirenRawValue = { ...this.getFormDefaults(), ...recipientSiren };
    form.reset(
      {
        ...recipientSirenRawValue,
        id: { value: recipientSirenRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): RecipientSirenFormDefaults {
    return {
      id: null,
    };
  }
}

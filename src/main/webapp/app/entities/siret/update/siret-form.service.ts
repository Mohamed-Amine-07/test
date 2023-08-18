import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ISiret, NewSiret } from '../siret.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ISiret for edit and NewSiretFormGroupInput for create.
 */
type SiretFormGroupInput = ISiret | PartialWithRequiredKeyOf<NewSiret>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ISiret | NewSiret> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

type SiretFormRawValue = FormValueOf<ISiret>;

type NewSiretFormRawValue = FormValueOf<NewSiret>;

type SiretFormDefaults = Pick<NewSiret, 'id' | 'modificationDate'>;

type SiretFormGroupContent = {
  id: FormControl<SiretFormRawValue['id'] | NewSiret['id']>;
  siretNum: FormControl<SiretFormRawValue['siretNum']>;
  principalEstablishment: FormControl<SiretFormRawValue['principalEstablishment']>;
  label: FormControl<SiretFormRawValue['label']>;
  addressLigne1: FormControl<SiretFormRawValue['addressLigne1']>;
  addressLigne2: FormControl<SiretFormRawValue['addressLigne2']>;
  addressLigne3: FormControl<SiretFormRawValue['addressLigne3']>;
  town: FormControl<SiretFormRawValue['town']>;
  postalCode: FormControl<SiretFormRawValue['postalCode']>;
  country: FormControl<SiretFormRawValue['country']>;
  modificationDate: FormControl<SiretFormRawValue['modificationDate']>;
  fkSiretSiren: FormControl<SiretFormRawValue['fkSiretSiren']>;
};

export type SiretFormGroup = FormGroup<SiretFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class SiretFormService {
  createSiretFormGroup(siret: SiretFormGroupInput = { id: null }): SiretFormGroup {
    const siretRawValue = this.convertSiretToSiretRawValue({
      ...this.getFormDefaults(),
      ...siret,
    });
    return new FormGroup<SiretFormGroupContent>({
      id: new FormControl(
        { value: siretRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        }
      ),
      siretNum: new FormControl(siretRawValue.siretNum, {
        validators: [Validators.required, Validators.maxLength(14)],
      }),
      principalEstablishment: new FormControl(siretRawValue.principalEstablishment, {
        validators: [Validators.required],
      }),
      label: new FormControl(siretRawValue.label, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      addressLigne1: new FormControl(siretRawValue.addressLigne1, {
        validators: [Validators.required, Validators.maxLength(109)],
      }),
      addressLigne2: new FormControl(siretRawValue.addressLigne2, {
        validators: [Validators.required, Validators.maxLength(38)],
      }),
      addressLigne3: new FormControl(siretRawValue.addressLigne3, {
        validators: [Validators.required, Validators.maxLength(26)],
      }),
      town: new FormControl(siretRawValue.town, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      postalCode: new FormControl(siretRawValue.postalCode, {
        validators: [Validators.required],
      }),
      country: new FormControl(siretRawValue.country, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      modificationDate: new FormControl(siretRawValue.modificationDate, {
        validators: [Validators.required],
      }),
      fkSiretSiren: new FormControl(siretRawValue.fkSiretSiren),
    });
  }

  getSiret(form: SiretFormGroup): ISiret | NewSiret {
    return this.convertSiretRawValueToSiret(form.getRawValue() as SiretFormRawValue | NewSiretFormRawValue);
  }

  resetForm(form: SiretFormGroup, siret: SiretFormGroupInput): void {
    const siretRawValue = this.convertSiretToSiretRawValue({ ...this.getFormDefaults(), ...siret });
    form.reset(
      {
        ...siretRawValue,
        id: { value: siretRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): SiretFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      modificationDate: currentTime,
    };
  }

  private convertSiretRawValueToSiret(rawSiret: SiretFormRawValue | NewSiretFormRawValue): ISiret | NewSiret {
    return {
      ...rawSiret,
      modificationDate: dayjs(rawSiret.modificationDate, DATE_TIME_FORMAT),
    };
  }

  private convertSiretToSiretRawValue(
    siret: ISiret | (Partial<NewSiret> & SiretFormDefaults)
  ): SiretFormRawValue | PartialWithRequiredKeyOf<NewSiretFormRawValue> {
    return {
      ...siret,
      modificationDate: siret.modificationDate ? siret.modificationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ISiren, NewSiren } from '../siren.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ISiren for edit and NewSirenFormGroupInput for create.
 */
type SirenFormGroupInput = ISiren | PartialWithRequiredKeyOf<NewSiren>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ISiren | NewSiren> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

type SirenFormRawValue = FormValueOf<ISiren>;

type NewSirenFormRawValue = FormValueOf<NewSiren>;

type SirenFormDefaults = Pick<NewSiren, 'id' | 'modificationDate'>;

type SirenFormGroupContent = {
  id: FormControl<SirenFormRawValue['id'] | NewSiren['id']>;
  sirenNum: FormControl<SirenFormRawValue['sirenNum']>;
  companyName: FormControl<SirenFormRawValue['companyName']>;
  entityType: FormControl<SirenFormRawValue['entityType']>;
  modificationDate: FormControl<SirenFormRawValue['modificationDate']>;
};

export type SirenFormGroup = FormGroup<SirenFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class SirenFormService {
  createSirenFormGroup(siren: SirenFormGroupInput = { id: null }): SirenFormGroup {
    const sirenRawValue = this.convertSirenToSirenRawValue({
      ...this.getFormDefaults(),
      ...siren,
    });
    return new FormGroup<SirenFormGroupContent>({
      id: new FormControl(
        { value: sirenRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        }
      ),
      sirenNum: new FormControl(sirenRawValue.sirenNum, {
        validators: [Validators.required, Validators.maxLength(9)],
      }),
      companyName: new FormControl(sirenRawValue.companyName, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      entityType: new FormControl(sirenRawValue.entityType, {
        validators: [Validators.required],
      }),
      modificationDate: new FormControl(sirenRawValue.modificationDate, {
        validators: [Validators.required],
      }),
    });
  }

  getSiren(form: SirenFormGroup): ISiren | NewSiren {
    return this.convertSirenRawValueToSiren(form.getRawValue() as SirenFormRawValue | NewSirenFormRawValue);
  }

  resetForm(form: SirenFormGroup, siren: SirenFormGroupInput): void {
    const sirenRawValue = this.convertSirenToSirenRawValue({ ...this.getFormDefaults(), ...siren });
    form.reset(
      {
        ...sirenRawValue,
        id: { value: sirenRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): SirenFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      modificationDate: currentTime,
    };
  }

  private convertSirenRawValueToSiren(rawSiren: SirenFormRawValue | NewSirenFormRawValue): ISiren | NewSiren {
    return {
      ...rawSiren,
      modificationDate: dayjs(rawSiren.modificationDate, DATE_TIME_FORMAT),
    };
  }

  private convertSirenToSirenRawValue(
    siren: ISiren | (Partial<NewSiren> & SirenFormDefaults)
  ): SirenFormRawValue | PartialWithRequiredKeyOf<NewSirenFormRawValue> {
    return {
      ...siren,
      modificationDate: siren.modificationDate ? siren.modificationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

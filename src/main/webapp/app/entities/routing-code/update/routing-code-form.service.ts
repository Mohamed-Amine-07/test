import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IRoutingCode, NewRoutingCode } from '../routing-code.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IRoutingCode for edit and NewRoutingCodeFormGroupInput for create.
 */
type RoutingCodeFormGroupInput = IRoutingCode | PartialWithRequiredKeyOf<NewRoutingCode>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IRoutingCode | NewRoutingCode> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

type RoutingCodeFormRawValue = FormValueOf<IRoutingCode>;

type NewRoutingCodeFormRawValue = FormValueOf<NewRoutingCode>;

type RoutingCodeFormDefaults = Pick<NewRoutingCode, 'id' | 'modificationDate'>;

type RoutingCodeFormGroupContent = {
  id: FormControl<RoutingCodeFormRawValue['id'] | NewRoutingCode['id']>;
  routingCode: FormControl<RoutingCodeFormRawValue['routingCode']>;
  label: FormControl<RoutingCodeFormRawValue['label']>;
  type: FormControl<RoutingCodeFormRawValue['type']>;
  modificationDate: FormControl<RoutingCodeFormRawValue['modificationDate']>;
  fkRoutingCodeSiret: FormControl<RoutingCodeFormRawValue['fkRoutingCodeSiret']>;
};

export type RoutingCodeFormGroup = FormGroup<RoutingCodeFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class RoutingCodeFormService {
  createRoutingCodeFormGroup(routingCode: RoutingCodeFormGroupInput = { id: null }): RoutingCodeFormGroup {
    const routingCodeRawValue = this.convertRoutingCodeToRoutingCodeRawValue({
      ...this.getFormDefaults(),
      ...routingCode,
    });
    return new FormGroup<RoutingCodeFormGroupContent>({
      id: new FormControl(
        { value: routingCodeRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        }
      ),
      routingCode: new FormControl(routingCodeRawValue.routingCode, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      label: new FormControl(routingCodeRawValue.label, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      type: new FormControl(routingCodeRawValue.type, {
        validators: [Validators.required],
      }),
      modificationDate: new FormControl(routingCodeRawValue.modificationDate, {
        validators: [Validators.required],
      }),
      fkRoutingCodeSiret: new FormControl(routingCodeRawValue.fkRoutingCodeSiret),
    });
  }

  getRoutingCode(form: RoutingCodeFormGroup): IRoutingCode | NewRoutingCode {
    return this.convertRoutingCodeRawValueToRoutingCode(form.getRawValue() as RoutingCodeFormRawValue | NewRoutingCodeFormRawValue);
  }

  resetForm(form: RoutingCodeFormGroup, routingCode: RoutingCodeFormGroupInput): void {
    const routingCodeRawValue = this.convertRoutingCodeToRoutingCodeRawValue({ ...this.getFormDefaults(), ...routingCode });
    form.reset(
      {
        ...routingCodeRawValue,
        id: { value: routingCodeRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): RoutingCodeFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      modificationDate: currentTime,
    };
  }

  private convertRoutingCodeRawValueToRoutingCode(
    rawRoutingCode: RoutingCodeFormRawValue | NewRoutingCodeFormRawValue
  ): IRoutingCode | NewRoutingCode {
    return {
      ...rawRoutingCode,
      modificationDate: dayjs(rawRoutingCode.modificationDate, DATE_TIME_FORMAT),
    };
  }

  private convertRoutingCodeToRoutingCodeRawValue(
    routingCode: IRoutingCode | (Partial<NewRoutingCode> & RoutingCodeFormDefaults)
  ): RoutingCodeFormRawValue | PartialWithRequiredKeyOf<NewRoutingCodeFormRawValue> {
    return {
      ...routingCode,
      modificationDate: routingCode.modificationDate ? routingCode.modificationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

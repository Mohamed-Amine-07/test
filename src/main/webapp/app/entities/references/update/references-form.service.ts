import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IReferences, NewReferences } from '../references.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IReferences for edit and NewReferencesFormGroupInput for create.
 */
type ReferencesFormGroupInput = IReferences | PartialWithRequiredKeyOf<NewReferences>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IReferences | NewReferences> = Omit<T, 'dateDebutValidite' | 'dateFinValidite'> & {
  dateDebutValidite?: string | null;
  dateFinValidite?: string | null;
};

type ReferencesFormRawValue = FormValueOf<IReferences>;

type NewReferencesFormRawValue = FormValueOf<NewReferences>;

type ReferencesFormDefaults = Pick<
  NewReferences,
  | 'id'
  | 'dateDebutValidite'
  | 'dateFinValidite'
  | 'gestionEngagementJuridique'
  | 'gestionService'
  | 'gestionEngagementJuridiqueOuService'
  | 'mOA'
  | 'mOAUniquement'
  | 'gestionStatutMiseEnPaiement'
>;

type ReferencesFormGroupContent = {
  id: FormControl<ReferencesFormRawValue['id'] | NewReferences['id']>;
  codeLigneAdressage: FormControl<ReferencesFormRawValue['codeLigneAdressage']>;
  numSIREN: FormControl<ReferencesFormRawValue['numSIREN']>;
  raisonSociale: FormControl<ReferencesFormRawValue['raisonSociale']>;
  typeEntit: FormControl<ReferencesFormRawValue['typeEntit']>;
  numSIRET: FormControl<ReferencesFormRawValue['numSIRET']>;
  codeRoutage: FormControl<ReferencesFormRawValue['codeRoutage']>;
  libelleCodeRoutage: FormControl<ReferencesFormRawValue['libelleCodeRoutage']>;
  typeCodeRoutage: FormControl<ReferencesFormRawValue['typeCodeRoutage']>;
  statutLigneDeFacturation: FormControl<ReferencesFormRawValue['statutLigneDeFacturation']>;
  flagPlateformeReception: FormControl<ReferencesFormRawValue['flagPlateformeReception']>;
  matriculePlateformeReception: FormControl<ReferencesFormRawValue['matriculePlateformeReception']>;
  libellePlateformeReception: FormControl<ReferencesFormRawValue['libellePlateformeReception']>;
  donneeContactPlateformeReception: FormControl<ReferencesFormRawValue['donneeContactPlateformeReception']>;
  dateDebutValidite: FormControl<ReferencesFormRawValue['dateDebutValidite']>;
  dateFinValidite: FormControl<ReferencesFormRawValue['dateFinValidite']>;
  statutPlateformeReception: FormControl<ReferencesFormRawValue['statutPlateformeReception']>;
  gestionEngagementJuridique: FormControl<ReferencesFormRawValue['gestionEngagementJuridique']>;
  gestionService: FormControl<ReferencesFormRawValue['gestionService']>;
  gestionEngagementJuridiqueOuService: FormControl<ReferencesFormRawValue['gestionEngagementJuridiqueOuService']>;
  mOA: FormControl<ReferencesFormRawValue['mOA']>;
  mOAUniquement: FormControl<ReferencesFormRawValue['mOAUniquement']>;
  gestionStatutMiseEnPaiement: FormControl<ReferencesFormRawValue['gestionStatutMiseEnPaiement']>;
  numTVA: FormControl<ReferencesFormRawValue['numTVA']>;
  codeGCN: FormControl<ReferencesFormRawValue['codeGCN']>;
};

export type ReferencesFormGroup = FormGroup<ReferencesFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ReferencesFormService {
  createReferencesFormGroup(references: ReferencesFormGroupInput = { id: null }): ReferencesFormGroup {
    const referencesRawValue = this.convertReferencesToReferencesRawValue({
      ...this.getFormDefaults(),
      ...references,
    });
    return new FormGroup<ReferencesFormGroupContent>({
      id: new FormControl(
        { value: referencesRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        }
      ),
      codeLigneAdressage: new FormControl(referencesRawValue.codeLigneAdressage, {
        validators: [Validators.maxLength(73)],
      }),
      numSIREN: new FormControl(referencesRawValue.numSIREN, {
        validators: [Validators.min(0), Validators.max(999999999)],
      }),
      raisonSociale: new FormControl(referencesRawValue.raisonSociale, {
        validators: [Validators.maxLength(100)],
      }),
      typeEntit: new FormControl(referencesRawValue.typeEntit, {
        validators: [Validators.maxLength(20)],
      }),
      numSIRET: new FormControl(referencesRawValue.numSIRET, {
        validators: [Validators.min(0), Validators.max(999999999)],
      }),
      codeRoutage: new FormControl(referencesRawValue.codeRoutage, {
        validators: [Validators.maxLength(50)],
      }),
      libelleCodeRoutage: new FormControl(referencesRawValue.libelleCodeRoutage, {
        validators: [Validators.maxLength(100)],
      }),
      typeCodeRoutage: new FormControl(referencesRawValue.typeCodeRoutage, {
        validators: [Validators.maxLength(10)],
      }),
      statutLigneDeFacturation: new FormControl(referencesRawValue.statutLigneDeFacturation, {
        validators: [Validators.maxLength(7)],
      }),
      flagPlateformeReception: new FormControl(referencesRawValue.flagPlateformeReception, {
        validators: [Validators.maxLength(3)],
      }),
      matriculePlateformeReception: new FormControl(referencesRawValue.matriculePlateformeReception, {
        validators: [Validators.min(0), Validators.max(999999999)],
      }),
      libellePlateformeReception: new FormControl(referencesRawValue.libellePlateformeReception, {
        validators: [Validators.maxLength(100)],
      }),
      donneeContactPlateformeReception: new FormControl(referencesRawValue.donneeContactPlateformeReception, {
        validators: [Validators.maxLength(100)],
      }),
      dateDebutValidite: new FormControl(referencesRawValue.dateDebutValidite),
      dateFinValidite: new FormControl(referencesRawValue.dateFinValidite),
      statutPlateformeReception: new FormControl(referencesRawValue.statutPlateformeReception, {
        validators: [Validators.maxLength(7)],
      }),
      gestionEngagementJuridique: new FormControl(referencesRawValue.gestionEngagementJuridique),
      gestionService: new FormControl(referencesRawValue.gestionService),
      gestionEngagementJuridiqueOuService: new FormControl(referencesRawValue.gestionEngagementJuridiqueOuService),
      mOA: new FormControl(referencesRawValue.mOA),
      mOAUniquement: new FormControl(referencesRawValue.mOAUniquement),
      gestionStatutMiseEnPaiement: new FormControl(referencesRawValue.gestionStatutMiseEnPaiement),
      numTVA: new FormControl(referencesRawValue.numTVA, {
        validators: [Validators.maxLength(30)],
      }),
      codeGCN: new FormControl(referencesRawValue.codeGCN, {
        validators: [Validators.maxLength(100)],
      }),
    });
  }

  getReferences(form: ReferencesFormGroup): IReferences | NewReferences {
    return this.convertReferencesRawValueToReferences(form.getRawValue() as ReferencesFormRawValue | NewReferencesFormRawValue);
  }

  resetForm(form: ReferencesFormGroup, references: ReferencesFormGroupInput): void {
    const referencesRawValue = this.convertReferencesToReferencesRawValue({ ...this.getFormDefaults(), ...references });
    form.reset(
      {
        ...referencesRawValue,
        id: { value: referencesRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */
    );
  }

  private getFormDefaults(): ReferencesFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      dateDebutValidite: currentTime,
      dateFinValidite: currentTime,
      gestionEngagementJuridique: false,
      gestionService: false,
      gestionEngagementJuridiqueOuService: false,
      mOA: false,
      mOAUniquement: false,
      gestionStatutMiseEnPaiement: false,
    };
  }

  private convertReferencesRawValueToReferences(
    rawReferences: ReferencesFormRawValue | NewReferencesFormRawValue
  ): IReferences | NewReferences {
    return {
      ...rawReferences,
      dateDebutValidite: dayjs(rawReferences.dateDebutValidite, DATE_TIME_FORMAT),
      dateFinValidite: dayjs(rawReferences.dateFinValidite, DATE_TIME_FORMAT),
    };
  }

  private convertReferencesToReferencesRawValue(
    references: IReferences | (Partial<NewReferences> & ReferencesFormDefaults)
  ): ReferencesFormRawValue | PartialWithRequiredKeyOf<NewReferencesFormRawValue> {
    return {
      ...references,
      dateDebutValidite: references.dateDebutValidite ? references.dateDebutValidite.format(DATE_TIME_FORMAT) : undefined,
      dateFinValidite: references.dateFinValidite ? references.dateFinValidite.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}

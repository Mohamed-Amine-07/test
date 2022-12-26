import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../references.test-samples';

import { ReferencesFormService } from './references-form.service';

describe('References Form Service', () => {
  let service: ReferencesFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ReferencesFormService);
  });

  describe('Service methods', () => {
    describe('createReferencesFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createReferencesFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codeLigneAdressage: expect.any(Object),
            numSIREN: expect.any(Object),
            raisonSociale: expect.any(Object),
            typeEntit: expect.any(Object),
            numSIRET: expect.any(Object),
            codeRoutage: expect.any(Object),
            libelleCodeRoutage: expect.any(Object),
            typeCodeRoutage: expect.any(Object),
            statutLigneDeFacturation: expect.any(Object),
            flagPlateformeReception: expect.any(Object),
            matriculePlateformeReception: expect.any(Object),
            libellePlateformeReception: expect.any(Object),
            donneeContactPlateformeReception: expect.any(Object),
            dateDebutValidite: expect.any(Object),
            datefinValidite: expect.any(Object),
            statutPlateformeReception: expect.any(Object),
            gestionEngagementJuridique: expect.any(Object),
            gestionService: expect.any(Object),
            gestionEngagementJuridiqueOuService: expect.any(Object),
            mOA: expect.any(Object),
            mOAUniquement: expect.any(Object),
            gestionStatutMiseEnPaiement: expect.any(Object),
            numTVA: expect.any(Object),
            codeGCN: expect.any(Object),
          })
        );
      });

      it('passing IReferences should create a new form with FormGroup', () => {
        const formGroup = service.createReferencesFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            codeLigneAdressage: expect.any(Object),
            numSIREN: expect.any(Object),
            raisonSociale: expect.any(Object),
            typeEntit: expect.any(Object),
            numSIRET: expect.any(Object),
            codeRoutage: expect.any(Object),
            libelleCodeRoutage: expect.any(Object),
            typeCodeRoutage: expect.any(Object),
            statutLigneDeFacturation: expect.any(Object),
            flagPlateformeReception: expect.any(Object),
            matriculePlateformeReception: expect.any(Object),
            libellePlateformeReception: expect.any(Object),
            donneeContactPlateformeReception: expect.any(Object),
            dateDebutValidite: expect.any(Object),
            datefinValidite: expect.any(Object),
            statutPlateformeReception: expect.any(Object),
            gestionEngagementJuridique: expect.any(Object),
            gestionService: expect.any(Object),
            gestionEngagementJuridiqueOuService: expect.any(Object),
            mOA: expect.any(Object),
            mOAUniquement: expect.any(Object),
            gestionStatutMiseEnPaiement: expect.any(Object),
            numTVA: expect.any(Object),
            codeGCN: expect.any(Object),
          })
        );
      });
    });

    describe('getReferences', () => {
      it('should return NewReferences for default References initial value', () => {
        // eslint-disable-next-line @typescript-eslint/no-unused-vars
        const formGroup = service.createReferencesFormGroup(sampleWithNewData);

        const references = service.getReferences(formGroup) as any;

        expect(references).toMatchObject(sampleWithNewData);
      });

      it('should return NewReferences for empty References initial value', () => {
        const formGroup = service.createReferencesFormGroup();

        const references = service.getReferences(formGroup) as any;

        expect(references).toMatchObject({});
      });

      it('should return IReferences', () => {
        const formGroup = service.createReferencesFormGroup(sampleWithRequiredData);

        const references = service.getReferences(formGroup) as any;

        expect(references).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IReferences should not enable id FormControl', () => {
        const formGroup = service.createReferencesFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewReferences should disable id FormControl', () => {
        const formGroup = service.createReferencesFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});

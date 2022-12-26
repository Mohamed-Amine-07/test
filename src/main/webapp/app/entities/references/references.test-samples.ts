import dayjs from 'dayjs/esm';

import { IReferences, NewReferences } from './references.model';

export const sampleWithRequiredData: IReferences = {
  id: 4091,
};

export const sampleWithPartialData: IReferences = {
  id: 82353,
  libelleCodeRoutage: 'Avon b',
  typeCodeRoutage: 'Soap depos',
  flagPlateformeReception: 'sta',
  donneeContactPlateformeReception: 'Analyste transmitting',
  gestionService: false,
  mOA: false,
  numTVA: 'streamline',
};

export const sampleWithFullData: IReferences = {
  id: 80885,
  codeLigneAdressage: 'end-to-end Midi-Pyrénées',
  numSIREN: 99089,
  raisonSociale: 'Shilling COM SAS',
  typeEntit: 'portal',
  numSIRET: 51336,
  codeRoutage: 'deposit Djibouti Niger',
  libelleCodeRoutage: 'a SMS c',
  typeCodeRoutage: 'Dollar',
  statutLigneDeFacturation: 'Monténé',
  flagPlateformeReception: 'c w',
  matriculePlateformeReception: 69316,
  libellePlateformeReception: 'haptic encryption engineer',
  donneeContactPlateformeReception: 'viral Bike',
  dateDebutValidite: dayjs('2022-12-25T13:04'),
  datefinValidite: dayjs('2022-12-26T05:51'),
  statutPlateformeReception: 'Table C',
  gestionEngagementJuridique: false,
  gestionService: true,
  gestionEngagementJuridiqueOuService: true,
  mOA: false,
  mOAUniquement: true,
  gestionStatutMiseEnPaiement: false,
  numTVA: 'Steel reintermediate synthesiz',
  codeGCN: 'Inverse interactive program',
};

export const sampleWithNewData: NewReferences = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

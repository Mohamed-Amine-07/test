import dayjs from 'dayjs/esm';

import { TypeEntiteDestinataire } from 'app/entities/enumerations/type-entite-destinataire.model';

import { IRecipientSiren, NewRecipientSiren } from './recipient-siren.model';

export const sampleWithRequiredData: IRecipientSiren = {
  id: 40563,
};

export const sampleWithPartialData: IRecipientSiren = {
  id: 71452,
  identifiantLigneAdressage: 'Rubber',
  sirenDestinataire: 'payment F',
  raisonSocialeDestinataire: 'tan',
};

export const sampleWithFullData: IRecipientSiren = {
  id: 68726,
  identifiantLigneAdressage: 'Metal panel Buckinghamshire',
  sirenDestinataire: 'Account e',
  raisonSocialeDestinataire: 'innovate 1080p',
  typeEntiteDestinataire: TypeEntiteDestinataire['ASSUJETTI'],
  modificationDate: dayjs('2023-03-06T19:27'),
};

export const sampleWithNewData: NewRecipientSiren = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

import dayjs from 'dayjs/esm';

import { TypeEntiteDestinataire } from 'app/entities/enumerations/type-entite-destinataire.model';

import { ISiren, NewSiren } from './siren.model';

export const sampleWithRequiredData: ISiren = {
  id: 59355,
  sirenNum: 'needs-based',
  companyName: 'Ball hard',
  entityType: TypeEntiteDestinataire['ASSUJETTI'],
};

export const sampleWithPartialData: ISiren = {
  id: 10367,
  sirenNum: 'Dollar gold',
  companyName: 'Francs-Bourgeois Loan open-source',
  entityType: TypeEntiteDestinataire['PUBLIQUE'],
};

export const sampleWithFullData: ISiren = {
  id: 65010,
  sirenNum: 'Configurable Franche-Comté',
  companyName: 'a Money Card',
  entityType: TypeEntiteDestinataire['PUBLIQUE'],
  modificationDate: dayjs('2023-07-21T08:47'),
};

export const sampleWithNewData: NewSiren = {
  sirenNum: 'invoice Bretagne Incredible',
  companyName: 'internet Up-sized',
  entityType: TypeEntiteDestinataire['PUBLIQUE'],
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

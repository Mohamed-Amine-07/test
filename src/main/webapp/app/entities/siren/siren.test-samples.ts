import dayjs from 'dayjs/esm';

import { TypeEntiteDestinataire } from 'app/entities/enumerations/type-entite-destinataire.model';

import { ISiren, NewSiren } from './siren.model';

export const sampleWithRequiredData: ISiren = {
  id: 59355,
  sirenNum: 'needs-bas',
  companyName: 'Ball hard',
  entityType: TypeEntiteDestinataire['ASSUJETTI'],
  modificationDate: dayjs('2023-07-21T03:46'),
};

export const sampleWithPartialData: ISiren = {
  id: 10367,
  sirenNum: 'Dollar go',
  companyName: 'Francs-Bourgeois Loan open-source',
  entityType: TypeEntiteDestinataire['PUBLIQUE'],
  modificationDate: dayjs('2023-07-20T21:43'),
};

export const sampleWithFullData: ISiren = {
  id: 46419,
  sirenNum: 'Ergonomic',
  companyName: 'PNG Synergistic',
  entityType: TypeEntiteDestinataire['PUBLIQUE'],
  modificationDate: dayjs('2023-07-21T06:33'),
};

export const sampleWithNewData: NewSiren = {
  sirenNum: 'payment f',
  companyName: 'b paradigms optimize',
  entityType: TypeEntiteDestinataire['PUBLIQUE'],
  modificationDate: dayjs('2023-07-21T05:48'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

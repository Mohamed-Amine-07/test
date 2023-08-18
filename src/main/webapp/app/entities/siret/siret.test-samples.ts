import dayjs from 'dayjs/esm';

import { TypeEntity } from 'app/entities/enumerations/type-entity.model';

import { ISiret, NewSiret } from './siret.model';

export const sampleWithRequiredData: ISiret = {
  id: 61519,
  siretNum: 'driver markets',
  principalEstablishment: TypeEntity['S'],
  label: 'Frozen Jewelery',
  addressLigne1: 'withdrawal',
  addressLigne2: "de d'Abbeville",
  addressLigne3: 'multi-byte b',
  town: 'Poitou-Charentes',
  postalCode: 51074,
  country: 'Dominique',
  modificationDate: dayjs('2023-07-21T01:18'),
};

export const sampleWithPartialData: ISiret = {
  id: 24471,
  siretNum: 'Lilangeni Acco',
  principalEstablishment: TypeEntity['P'],
  label: 'Palladium',
  addressLigne1: 'Music',
  addressLigne2: 'ubiquitous coherent',
  addressLigne3: 'Centralized',
  town: 'systems',
  postalCode: 76029,
  country: 'Ukraine',
  modificationDate: dayjs('2023-07-20T23:41'),
};

export const sampleWithFullData: ISiret = {
  id: 2549,
  siretNum: 'mission-critic',
  principalEstablishment: TypeEntity['S'],
  label: 'Keyboard Gorgeous',
  addressLigne1: 'Clothing payment',
  addressLigne2: 'platforms synthesizing Automated',
  addressLigne3: 'Music',
  town: 'overriding',
  postalCode: 16242,
  country: 'Irak',
  modificationDate: dayjs('2023-07-21T02:15'),
};

export const sampleWithNewData: NewSiret = {
  siretNum: 'payment Unbran',
  principalEstablishment: TypeEntity['P'],
  label: 'FTP cross-platform',
  addressLigne1: 'b Realigned demand-driven',
  addressLigne2: 'magenta open-source synergize',
  addressLigne3: 'Mali dynamic Account',
  town: 'primary',
  postalCode: 99392,
  country: 'Macédoine',
  modificationDate: dayjs('2023-07-21T01:18'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

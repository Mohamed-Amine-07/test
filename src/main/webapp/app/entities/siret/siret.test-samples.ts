import dayjs from 'dayjs/esm';

import { ISiret, NewSiret } from './siret.model';

export const sampleWithRequiredData: ISiret = {
  id: 61519,
  siretNum: 'driver markets',
};

export const sampleWithPartialData: ISiret = {
  id: 34100,
  siretNum: 'Assistant',
  modificationDate: dayjs('2023-07-20T18:15'),
};

export const sampleWithFullData: ISiret = {
  id: 27303,
  siretNum: 'withdrawal',
  modificationDate: dayjs('2023-07-20T22:59'),
};

export const sampleWithNewData: NewSiret = {
  siretNum: 'Mouse navigate',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

import dayjs from 'dayjs/esm';

import { IRecipientSiret, NewRecipientSiret } from './recipient-siret.model';

export const sampleWithRequiredData: IRecipientSiret = {
  id: 42504,
};

export const sampleWithPartialData: IRecipientSiret = {
  id: 93809,
};

export const sampleWithFullData: IRecipientSiret = {
  id: 80934,
  modificationDate: dayjs('2023-03-07T15:37'),
};

export const sampleWithNewData: NewRecipientSiret = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

import { Type } from 'app/entities/enumerations/type.model';

import { IRecipientSiret, NewRecipientSiret } from './recipient-siret.model';

export const sampleWithRequiredData: IRecipientSiret = {
  id: 42504,
  siretDestinataire: 'c b',
};

export const sampleWithPartialData: IRecipientSiret = {
  id: 80652,
  siretDestinataire: 'asynchronous H',
  type: Type['P'],
};

export const sampleWithFullData: IRecipientSiret = {
  id: 4254,
  siretDestinataire: 'synergies grey',
  type: Type['S'],
};

export const sampleWithNewData: NewRecipientSiret = {
  siretDestinataire: 'Haute-Normandi',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

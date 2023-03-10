import { IRecipientSiret, NewRecipientSiret } from './recipient-siret.model';

export const sampleWithRequiredData: IRecipientSiret = {
  id: 42504,
  siretDestinataire: 'c b',
};

export const sampleWithPartialData: IRecipientSiret = {
  id: 80205,
  siretDestinataire: 'open-source dr',
};

export const sampleWithFullData: IRecipientSiret = {
  id: 4254,
  siretDestinataire: 'synergies grey',
};

export const sampleWithNewData: NewRecipientSiret = {
  siretDestinataire: 'Awesome Intell',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

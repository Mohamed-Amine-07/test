import { IRecipientRoutingCode, NewRecipientRoutingCode } from './recipient-routing-code.model';

export const sampleWithRequiredData: IRecipientRoutingCode = {
  id: 4460,
};

export const sampleWithPartialData: IRecipientRoutingCode = {
  id: 86206,
  libelleCodeRoutageDestinataire: 'needs-based c Steel',
  typeCodeRoutageDestinataire: 'Gloves pay',
};

export const sampleWithFullData: IRecipientRoutingCode = {
  id: 22128,
  codeRoutageDestinataire: 'Chicken streamline 1080p',
  libelleCodeRoutageDestinataire: 'withdrawal 24/365 Champagne-Ardenne',
  typeCodeRoutageDestinataire: 'Gorgeous L',
};

export const sampleWithNewData: NewRecipientRoutingCode = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

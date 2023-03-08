import dayjs from 'dayjs/esm';

import { IRecipientRoutingCode, NewRecipientRoutingCode } from './recipient-routing-code.model';

export const sampleWithRequiredData: IRecipientRoutingCode = {
  id: 4460,
};

export const sampleWithPartialData: IRecipientRoutingCode = {
  id: 84328,
  libelleCodeRoutageDestinataire: 'Dollar',
  typeCodeRoutageDestinataire: 'infrastruc',
  modificationDate: dayjs('2023-03-06T19:34'),
};

export const sampleWithFullData: IRecipientRoutingCode = {
  id: 64844,
  codeRoutageDestinataire: 'Electronics Chicken streamline',
  libelleCodeRoutageDestinataire: 'feed withdrawal 24/365',
  typeCodeRoutageDestinataire: 'intuitive ',
  modificationDate: dayjs('2023-03-07T04:35'),
};

export const sampleWithNewData: NewRecipientRoutingCode = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

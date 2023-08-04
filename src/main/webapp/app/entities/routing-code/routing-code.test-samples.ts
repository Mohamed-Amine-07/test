import dayjs from 'dayjs/esm';

import { Type } from 'app/entities/enumerations/type.model';

import { IRoutingCode, NewRoutingCode } from './routing-code.model';

export const sampleWithRequiredData: IRoutingCode = {
  id: 87011,
  routingCode: 'Fresh',
  label: 'Du infomediaries Burundi',
};

export const sampleWithPartialData: IRoutingCode = {
  id: 65129,
  routingCode: 'Horizontal',
  label: 'back-end Account',
  modificationDate: dayjs('2023-07-20T18:46'),
};

export const sampleWithFullData: IRoutingCode = {
  id: 24054,
  routingCode: 'Ghana a transmitting',
  label: 'Poitou-Charentes Ergonomic initiatives',
  type: Type['P'],
  modificationDate: dayjs('2023-07-20T14:18'),
};

export const sampleWithNewData: NewRoutingCode = {
  routingCode: 'Cambridgeshire',
  label: 'Sharable',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

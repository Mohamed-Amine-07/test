import dayjs from 'dayjs/esm';

import { Type } from 'app/entities/enumerations/type.model';

import { IRoutingCode, NewRoutingCode } from './routing-code.model';

export const sampleWithRequiredData: IRoutingCode = {
  id: 87011,
  routingCode: 'Fresh',
  label: 'Du infomediaries Burundi',
  type: Type['DUNS'],
  modificationDate: dayjs('2023-07-20T18:33'),
};

export const sampleWithPartialData: IRoutingCode = {
  id: 65129,
  routingCode: 'Horizontal',
  label: 'back-end Account',
  type: Type['CODESERVICE'],
  modificationDate: dayjs('2023-07-21T07:33'),
};

export const sampleWithFullData: IRoutingCode = {
  id: 87059,
  routingCode: 'paradigm Vision-oriented',
  label: 'c PNG Centralized',
  type: Type['DUNS'],
  modificationDate: dayjs('2023-07-21T00:32'),
};

export const sampleWithNewData: NewRoutingCode = {
  routingCode: 'a',
  label: 'Money cross-platform Saint-Christophe-et-Niévès',
  type: Type['DUNS'],
  modificationDate: dayjs('2023-07-20T23:23'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

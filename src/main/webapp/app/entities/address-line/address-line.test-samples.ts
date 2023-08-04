import dayjs from 'dayjs/esm';

import { Statut } from 'app/entities/enumerations/statut.model';

import { IAddressLine, NewAddressLine } from './address-line.model';

export const sampleWithRequiredData: IAddressLine = {
  id: 34151,
  addressLineId: 'systems benchmark Small',
};

export const sampleWithPartialData: IAddressLine = {
  id: 57019,
  addressLineId: 'Movies index Mouse',
  invoicingLineStatus: 'de',
  pdpDestinationFlag: true,
  pdpDestinationIdentifier: 'payment Kids initiatives',
  pdpLabelDesignation: 'PCI Soft',
  pdpRecipientContact: "d'Azur",
  engagementStatus: true,
  paymentStatusManagement: false,
  modificationDate: dayjs('2023-07-20T21:33'),
};

export const sampleWithFullData: IAddressLine = {
  id: 56636,
  addressLineId: 'Kids',
  invoicingLineStatus: 'Paraguay',
  pdpDestinationFlag: true,
  pdpDestinationIdentifier: 'c Technicien',
  pdpLabelDesignation: 'Buckinghamshire port homogeneous',
  pdpRecipientContact: 'Money system-worthy',
  dateOfUseStart: dayjs('2023-07-20T15:24'),
  dateOfUseEnd: dayjs('2023-07-20T21:33'),
  pdpStatus: 'extend Fantastic Loan',
  engagementStatus: true,
  serviceStatus: true,
  engagementServiceManagement: false,
  moaStatus: Statut['ACTIF'],
  uniqueMoaStatus: true,
  paymentStatusManagement: true,
  modificationDate: dayjs('2023-07-20T13:51'),
};

export const sampleWithNewData: NewAddressLine = {
  addressLineId: 'mint e-tailers Producteur',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

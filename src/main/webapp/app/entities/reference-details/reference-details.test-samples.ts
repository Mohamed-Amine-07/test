import dayjs from 'dayjs/esm';

import { FlagDestinationPdp } from 'app/entities/enumerations/flag-destination-pdp.model';
import { Statut } from 'app/entities/enumerations/statut.model';

import { IReferenceDetails, NewReferenceDetails } from './reference-details.model';

export const sampleWithRequiredData: IReferenceDetails = {
  id: 98983,
  statutLigneFacturation: 'Wooden ',
};

export const sampleWithPartialData: IReferenceDetails = {
  id: 48096,
  statutLigneFacturation: 'RSS Tec',
  identifiantDestinatairePdp: 'modular Fresh generating',
  designationLibellePdp: 'process olive',
  statutEngagement: true,
  statutMoaUnique: false,
  getsionStatutMisePaiement: false,
};

export const sampleWithFullData: IReferenceDetails = {
  id: 87857,
  statutLigneFacturation: 'online ',
  flagDestinationPdp: FlagDestinationPdp['EMPTY'],
  identifiantDestinatairePdp: 'Open-architected firewall',
  designationLibellePdp: 'open-source customized',
  contactDestinatairePdp: 'PNG c',
  dateDebutUtilisation: dayjs('2023-03-10T02:32'),
  dateFinUtilisation: dayjs('2023-03-09T21:58'),
  statutPdp: Statut['ACTIF'],
  statutEngagement: false,
  statutService: true,
  gestionEngagementService: false,
  statutMoa: true,
  statutMoaUnique: false,
  getsionStatutMisePaiement: false,
  modificationDate: dayjs('2023-03-10T06:12'),
};

export const sampleWithNewData: NewReferenceDetails = {
  statutLigneFacturation: 'leverag',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

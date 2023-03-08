import dayjs from 'dayjs/esm';

import { FlagDestinationPdp } from 'app/entities/enumerations/flag-destination-pdp.model';
import { Statut } from 'app/entities/enumerations/statut.model';

import { IReferenceDetails, NewReferenceDetails } from './reference-details.model';

export const sampleWithRequiredData: IReferenceDetails = {
  id: 98983,
};

export const sampleWithPartialData: IReferenceDetails = {
  id: 84064,
  contactDestinatairePdp: 'Plastic',
  statutEngagement: true,
  statutService: false,
};

export const sampleWithFullData: IReferenceDetails = {
  id: 48096,
  statutLigneFacturation: 'RSS Tec',
  flagDestinationPdp: FlagDestinationPdp['EMPTY'],
  identifiantDestinatairePdp: 'Auto',
  designationLibellePdp: 'SQL',
  contactDestinatairePdp: 'Poitou-Charentes process olive',
  dateDebutUtilisation: dayjs('2023-03-07T04:49'),
  dateFinUtilisation: dayjs('2023-03-07T11:16'),
  statutPdp: Statut['ACTIF'],
  statutEngagement: true,
  statutService: false,
  gestionEngagementService: true,
  statutMoa: false,
  statutMoaUnique: false,
  getsionStatutMisePaiement: false,
};

export const sampleWithNewData: NewReferenceDetails = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

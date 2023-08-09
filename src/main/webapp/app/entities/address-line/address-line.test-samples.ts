import dayjs from 'dayjs/esm';

import { TypeModificationCode } from 'app/entities/enumerations/type-modification-code.model';
import { TypeEntiteDestinataire } from 'app/entities/enumerations/type-entite-destinataire.model';
import { Statut } from 'app/entities/enumerations/statut.model';
import { PlatformType } from 'app/entities/enumerations/platform-type.model';

import { IAddressLine, NewAddressLine } from './address-line.model';

export const sampleWithRequiredData: IAddressLine = {
  id: 34151,
  addressLineCode: 'systems benchmark Small',
  codeTypeModification: TypeModificationCode['I'],
  modificationId: 'payment definition b',
  entityType: TypeEntiteDestinataire['PUBLIQUE'],
  invoicingLineStatus: Statut['ACTIF'],
  platformType: PlatformType['PDP'],
  platformReceptionRegNumber: 90325,
  pdpSocialRaison: 'Superviseur enterprise',
  platformReceptionState: Statut['INACTIF'],
  modificationDate: dayjs('2023-07-21T09:23'),
};

export const sampleWithPartialData: IAddressLine = {
  id: 192,
  addressLineCode: 'system portals',
  codeTypeModification: TypeModificationCode['M'],
  modificationId: 'Soft',
  entityType: TypeEntiteDestinataire['PUBLIQUE'],
  invoicingLineStatus: Statut['INACTIF'],
  platformType: PlatformType['PDP'],
  platformReceptionRegNumber: 92835,
  pdpSocialRaison: 'la 24/7 primary',
  platformReceptionState: Statut['INACTIF'],
  managementService: true,
  managementServiceOrLegal: true,
  moa: false,
  moaOnly: true,
  managementStatePayment: true,
  modificationDate: dayjs('2023-07-21T10:25'),
};

export const sampleWithFullData: IAddressLine = {
  id: 96543,
  addressLineCode: 'cross-platform panel',
  applicationDate: dayjs('2023-07-21T06:22'),
  codeTypeModification: TypeModificationCode['I'],
  modificationId: 'Vaneau',
  entityType: TypeEntiteDestinataire['ASSUJETTI'],
  invoicingLineStatus: Statut['ACTIF'],
  platformType: PlatformType['PPF'],
  platformReceptionRegNumber: 28700,
  pdpSocialRaison: 'Cambridgeshire b archive',
  pdpCommercialName: 'Loan generating extend',
  platformReceptionDataContact: 'program Grocery Tasty',
  platformPeriodStart: dayjs('2023-07-20T22:28'),
  platformPeriodEnd: dayjs('2023-07-20T17:02'),
  platformReceptionState: Statut['INACTIF'],
  managementLegalEngagement: false,
  managementService: false,
  managementServiceOrLegal: false,
  moa: false,
  moaOnly: true,
  managementStatePayment: false,
  modificationDate: dayjs('2023-07-21T12:05'),
};

export const sampleWithNewData: NewAddressLine = {
  addressLineCode: 'Du Licensed',
  codeTypeModification: TypeModificationCode['A'],
  modificationId: 'Bedfordshire Gloves Loan',
  entityType: TypeEntiteDestinataire['PUBLIQUE'],
  invoicingLineStatus: Statut['INACTIF'],
  platformType: PlatformType['PPF'],
  platformReceptionRegNumber: 64435,
  pdpSocialRaison: 'a plum Burundi',
  platformReceptionState: Statut['INACTIF'],
  modificationDate: dayjs('2023-07-20T15:48'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

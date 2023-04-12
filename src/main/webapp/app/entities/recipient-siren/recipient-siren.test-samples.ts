import { TypeEntiteDestinataire } from 'app/entities/enumerations/type-entite-destinataire.model';

import { IRecipientSiren, NewRecipientSiren } from './recipient-siren.model';

export const sampleWithRequiredData: IRecipientSiren = {
  id: 40563,
  identifiantLigneAdressage: 'firewall Clothing Rubber',
  sirenDestinataire: 'payment F',
  raisonSocialeDestinataire: 'tan',
  typeEntiteDestinataire: TypeEntiteDestinataire['ASSUJETTI'],
};

export const sampleWithPartialData: IRecipientSiren = {
  id: 91141,
  identifiantLigneAdressage: 'Papouasie-Nouvelle-Guinée',
  sirenDestinataire: 'panel Buc',
  raisonSocialeDestinataire: 'Account embrace compressing',
  typeEntiteDestinataire: TypeEntiteDestinataire['PUBLIQUE'],
};

export const sampleWithFullData: IRecipientSiren = {
  id: 37423,
  identifiantLigneAdressage: 'Soft quantifying reboot',
  sirenDestinataire: 'reboot ro',
  raisonSocialeDestinataire: 'microchip digital Charlemagne',
  typeEntiteDestinataire: TypeEntiteDestinataire['PUBLIQUE'],
};

export const sampleWithNewData: NewRecipientSiren = {
  identifiantLigneAdressage: 'la',
  sirenDestinataire: 'Incredibl',
  raisonSocialeDestinataire: 'Soft hacking synthesize',
  typeEntiteDestinataire: TypeEntiteDestinataire['PUBLIQUE'],
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);

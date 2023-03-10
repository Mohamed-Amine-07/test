import { IRecipientSiren } from 'app/entities/recipient-siren/recipient-siren.model';

export interface IRecipientSiret {
  id: number;
  siretDestinataire?: string | null;
  recipientSiren?: Pick<IRecipientSiren, 'id'> | null;
}

export type NewRecipientSiret = Omit<IRecipientSiret, 'id'> & { id: null };

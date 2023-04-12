import { IRecipientSiret } from 'app/entities/recipient-siret/recipient-siret.model';

export interface IRecipientRoutingCode {
  id: number;
  codeRoutageDestinataire?: string | null;
  libelleCodeRoutageDestinataire?: string | null;
  typeCodeRoutageDestinataire?: string | null;
  recipientSiret?: Pick<IRecipientSiret, 'id'> | null;
}

export type NewRecipientRoutingCode = Omit<IRecipientRoutingCode, 'id'> & { id: null };

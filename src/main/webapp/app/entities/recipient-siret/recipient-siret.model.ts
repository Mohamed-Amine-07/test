import { IRecipientSiren } from 'app/entities/recipient-siren/recipient-siren.model';
import { Type } from 'app/entities/enumerations/type.model';

export interface IRecipientSiret {
  id: number;
  siretDestinataire?: string | null;
  type?: Type | null;
  recipientSiren?: Pick<IRecipientSiren, 'id'> | null;
}

export type NewRecipientSiret = Omit<IRecipientSiret, 'id'> & { id: null };

import dayjs from 'dayjs/esm';
import { IRecipientSiren } from 'app/entities/recipient-siren/recipient-siren.model';

export interface IRecipientSiret {
  id: number;
  modificationDate?: dayjs.Dayjs | null;
  recipientSiren?: Pick<IRecipientSiren, 'id'> | null;
}

export type NewRecipientSiret = Omit<IRecipientSiret, 'id'> & { id: null };

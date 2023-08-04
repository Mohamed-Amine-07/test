import dayjs from 'dayjs/esm';
import { TypeEntiteDestinataire } from 'app/entities/enumerations/type-entite-destinataire.model';

export interface ISiren {
  id: number;
  sirenNum?: string | null;
  companyName?: string | null;
  entityType?: TypeEntiteDestinataire | null;
  modificationDate?: dayjs.Dayjs | null;
}

export type NewSiren = Omit<ISiren, 'id'> & { id: null };

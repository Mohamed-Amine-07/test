import dayjs from 'dayjs/esm';
import { TypeEntiteDestinataire } from 'app/entities/enumerations/type-entite-destinataire.model';

export interface IRecipientSiren {
  id: number;
  identifiantLigneAdressage?: string | null;
  sirenDestinataire?: string | null;
  raisonSocialeDestinataire?: string | null;
  typeEntiteDestinataire?: TypeEntiteDestinataire | null;
  modificationDate?: dayjs.Dayjs | null;
}

export type NewRecipientSiren = Omit<IRecipientSiren, 'id'> & { id: null };

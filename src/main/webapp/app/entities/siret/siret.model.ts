import dayjs from 'dayjs/esm';
import { ISiren } from 'app/entities/siren/siren.model';

export interface ISiret {
  id: number;
  siretNum?: string | null;
  modificationDate?: dayjs.Dayjs | null;
  fkSiretSiren?: Pick<ISiren, 'id'> | null;
}

export type NewSiret = Omit<ISiret, 'id'> & { id: null };

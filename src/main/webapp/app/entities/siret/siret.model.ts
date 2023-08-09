import dayjs from 'dayjs/esm';
import { ISiren } from 'app/entities/siren/siren.model';
import { TypeEntity } from 'app/entities/enumerations/type-entity.model';

export interface ISiret {
  id: number;
  siretNum?: string | null;
  principalEstablishment?: TypeEntity | null;
  label?: string | null;
  addressLigne1?: string | null;
  addressLigne2?: string | null;
  addressLigne3?: string | null;
  town?: string | null;
  postalCode?: number | null;
  country?: string | null;
  modificationDate?: dayjs.Dayjs | null;
  fkSiretSiren?: Pick<ISiren, 'id'> | null;
}

export type NewSiret = Omit<ISiret, 'id'> & { id: null };

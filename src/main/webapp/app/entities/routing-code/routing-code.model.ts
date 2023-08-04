import dayjs from 'dayjs/esm';
import { ISiret } from 'app/entities/siret/siret.model';
import { Type } from 'app/entities/enumerations/type.model';

export interface IRoutingCode {
  id: number;
  routingCode?: string | null;
  label?: string | null;
  type?: Type | null;
  modificationDate?: dayjs.Dayjs | null;
  fkRoutingCodeSiret?: Pick<ISiret, 'id'> | null;
}

export type NewRoutingCode = Omit<IRoutingCode, 'id'> & { id: null };

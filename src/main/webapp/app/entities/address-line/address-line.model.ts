import dayjs from 'dayjs/esm';
import { IRoutingCode } from 'app/entities/routing-code/routing-code.model';
import { ISiren } from 'app/entities/siren/siren.model';
import { ISiret } from 'app/entities/siret/siret.model';
import { Statut } from 'app/entities/enumerations/statut.model';

export interface IAddressLine {
  id: number;
  addressLineId?: string | null;
  invoicingLineStatus?: string | null;
  pdpDestinationFlag?: boolean | null;
  pdpDestinationIdentifier?: string | null;
  pdpLabelDesignation?: string | null;
  pdpRecipientContact?: string | null;
  dateOfUseStart?: dayjs.Dayjs | null;
  dateOfUseEnd?: dayjs.Dayjs | null;
  pdpStatus?: string | null;
  engagementStatus?: boolean | null;
  serviceStatus?: boolean | null;
  engagementServiceManagement?: boolean | null;
  moaStatus?: Statut | null;
  uniqueMoaStatus?: boolean | null;
  paymentStatusManagement?: boolean | null;
  modificationDate?: dayjs.Dayjs | null;
  pkRoutingCode?: Pick<IRoutingCode, 'id'> | null;
  fkAddressLineSiren?: Pick<ISiren, 'id'> | null;
  fkAddressLineSiret?: Pick<ISiret, 'id'> | null;
}

export type NewAddressLine = Omit<IAddressLine, 'id'> & { id: null };

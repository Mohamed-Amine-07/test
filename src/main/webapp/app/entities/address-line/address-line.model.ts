import dayjs from 'dayjs/esm';
import { IRoutingCode } from 'app/entities/routing-code/routing-code.model';
import { ISiren } from 'app/entities/siren/siren.model';
import { ISiret } from 'app/entities/siret/siret.model';
import { TypeModificationCode } from 'app/entities/enumerations/type-modification-code.model';
import { TypeEntiteDestinataire } from 'app/entities/enumerations/type-entite-destinataire.model';
import { Statut } from 'app/entities/enumerations/statut.model';
import { PlatformType } from 'app/entities/enumerations/platform-type.model';

export interface IAddressLine {
  id: number;
  addressLineCode?: string | null;
  applicationDate?: dayjs.Dayjs | null;
  codeTypeModification?: TypeModificationCode | null;
  modificationId?: string | null;
  entityType?: TypeEntiteDestinataire | null;
  invoicingLineStatus?: Statut | null;
  platformType?: PlatformType | null;
  platformReceptionRegNumber?: number | null;
  pdpSocialRaison?: string | null;
  pdpCommercialName?: string | null;
  platformReceptionDataContact?: string | null;
  platformPeriodStart?: dayjs.Dayjs | null;
  platformPeriodEnd?: dayjs.Dayjs | null;
  platformReceptionState?: Statut | null;
  managementLegalEngagement?: boolean | null;
  managementService?: boolean | null;
  managementServiceOrLegal?: boolean | null;
  moa?: boolean | null;
  moaOnly?: boolean | null;
  managementStatePayment?: boolean | null;
  modificationDate?: dayjs.Dayjs | null;
  pkRoutingCode?: Pick<IRoutingCode, 'id'> | null;
  fkAddressLineSiren?: Pick<ISiren, 'id'> | null;
  fkAddressLineSiret?: Pick<ISiret, 'id'> | null;
}

export type NewAddressLine = Omit<IAddressLine, 'id'> & { id: null };

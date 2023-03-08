import dayjs from 'dayjs/esm';
import { IRecipientSiren } from 'app/entities/recipient-siren/recipient-siren.model';
import { IRecipientSiret } from 'app/entities/recipient-siret/recipient-siret.model';
import { IRecipientRoutingCode } from 'app/entities/recipient-routing-code/recipient-routing-code.model';
import { FlagDestinationPdp } from 'app/entities/enumerations/flag-destination-pdp.model';
import { Statut } from 'app/entities/enumerations/statut.model';

export interface IReferenceDetails {
  id: number;
  statutLigneFacturation?: string | null;
  flagDestinationPdp?: FlagDestinationPdp | null;
  identifiantDestinatairePdp?: string | null;
  designationLibellePdp?: string | null;
  contactDestinatairePdp?: string | null;
  dateDebutUtilisation?: dayjs.Dayjs | null;
  dateFinUtilisation?: dayjs.Dayjs | null;
  statutPdp?: Statut | null;
  statutEngagement?: boolean | null;
  statutService?: boolean | null;
  gestionEngagementService?: boolean | null;
  statutMoa?: boolean | null;
  statutMoaUnique?: boolean | null;
  getsionStatutMisePaiement?: boolean | null;
  recipientSiren?: Pick<IRecipientSiren, 'id'> | null;
  recipientSiret?: Pick<IRecipientSiret, 'id'> | null;
  recipientRoutingCode?: Pick<IRecipientRoutingCode, 'id'> | null;
}

export type NewReferenceDetails = Omit<IReferenceDetails, 'id'> & { id: null };

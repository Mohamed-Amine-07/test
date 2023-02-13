import dayjs from 'dayjs/esm';

export interface IReferences {
  id: number;
  codeLigneAdressage?: string | null;
  numSIREN?: number | null;
  raisonSociale?: string | null;
  typeEntit?: string | null;
  numSIRET?: number | null;
  codeRoutage?: string | null;
  libelleCodeRoutage?: string | null;
  typeCodeRoutage?: string | null;
  statutLigneDeFacturation?: string | null;
  flagPlateformeReception?: string | null;
  matriculePlateformeReception?: number | null;
  libellePlateformeReception?: string | null;
  donneeContactPlateformeReception?: string | null;
  dateDebutValidite?: dayjs.Dayjs | null;
  datefinValidite?: dayjs.Dayjs | null;
  statutPlateformeReception?: string | null;
  gestionEngagementJuridique?: boolean | null;
  gestionService?: boolean | null;
  gestionEngagementJuridiqueOuService?: boolean | null;
  mOA?: boolean | null;
  mOAUniquement?: boolean | null;
  gestionStatutMiseEnPaiement?: boolean | null;
  numTVA?: string | null;
  codeGCN?: string | null;
}

export type NewReferences = Omit<IReferences, 'id'> & { id: null };

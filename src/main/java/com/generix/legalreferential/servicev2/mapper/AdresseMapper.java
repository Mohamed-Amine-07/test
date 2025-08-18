package com.generix.legalreferential.servicev2.mapper;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.dtov2.annuaire.*;
import org.openapitools.jackson.nullable.JsonNullable;

public class AdresseMapper {

    public static AdresseRead mapAdresse(
        String ligne1,
        String ligne2,
        String ligne3,
        String codePostal,
        String localite,
        String subdivision,
        String codePays,
        String libellePays
    ) {
        AdresseRead adresse = new AdresseRead();

        adresse.setLigneAdresse1(toJsonNullable(ligne1));
        adresse.setLigneAdresse2(toJsonNullable(ligne2));
        adresse.setLigneAdresse3(toJsonNullable(ligne3));
        adresse.setCodePostal(toJsonNullable(codePostal));
        adresse.setLocalite(toJsonNullable(localite));
        adresse.subDivisionPays(subdivision);
        adresse.setCodePays(toJsonNullable(codePays));
        adresse.setLibellePays(libellePays);

        return adresse;
    }

    private static JsonNullable<String> toJsonNullable(String value) {
        return JsonNullable.of(value);
    }

    public class B2GMapper {

        public static EtablissementPayloadHistoUleDonneesB2gComplementaires mapB2gComplementaryData(Siret siret) {
            EtablissementPayloadHistoUleDonneesB2gComplementaires b2g = new EtablissementPayloadHistoUleDonneesB2gComplementaires();

            b2g.setMoa(siret.getB2gMoa());
            b2g.setMoaUniquement(siret.getB2gMoaOnly());
            b2g.setGestionEngagementJuridique(siret.getB2gLegalEngagementManagement());
            b2g.setGestionEngagementJuridiqueOuService(siret.getB2gLegalOrServiceEngagementManagement());
            b2g.setGestionStatutMiseEnPaiement(siret.getB2gPaymentStatusManagement());
            b2g.setGestionCodeService(siret.getB2gServiceCodeManagement());

            return b2g;
        }
    }
}

package com.generix.legalreferential.service.mapper.flux14;

import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SiretDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper for mapping {@link RequestFlux14SiretDTO} to {@link SiretDTO}.
 */
@Mapper(componentModel = "spring")
public interface RequestSiretMapper {
    @Mapping(source = "idInstance", target = "instanceID")
    @Mapping(source = "statut", target = "status")
    @Mapping(source = "siret", target = "siret")
    @Mapping(source = "typeEtablissement", target = "establishmentType")
    @Mapping(source = "denomination", target = "denomination")
    @Mapping(source = "adresse.ligneAdresse1", target = "addressLine1")
    @Mapping(source = "adresse.ligneAdresse2", target = "addressLine2")
    @Mapping(source = "adresse.ligneAdresse3", target = "addressLine3")
    @Mapping(source = "adresse.codePays", target = "addressCountryCode")
    @Mapping(source = "adresse.subDivisionPays", target = "addressCountrySubdivision")
    @Mapping(source = "adresse.localite", target = "addressCity")
    //TODO find how to convert countrycode to countryLabel
    @Mapping(source = "adresse.codePays", target = "addressCountryLabel")
    @Mapping(source = "adresse.codePostal", target = "addressPostalCode")
    @Mapping(source = "donneesB2gComplementaires.moa", target = "b2gMoa")
    @Mapping(source = "donneesB2gComplementaires.moaUniquement", target = "b2gMoaOnly")
    @Mapping(source = "donneesB2gComplementaires.gestionStatutMiseEnPaiement", target = "b2gPaymentStatusManagement")
    @Mapping(source = "donneesB2gComplementaires.gestionEngagementJuridique", target = "b2gLegalEngagementManagement")
    @Mapping(source = "donneesB2gComplementaires.gestionEngagementJuridiqueOuService", target = "b2gLegalOrServiceEngagementManagement")
    @Mapping(source = "donneesB2gComplementaires.gestionCodeService", target = "b2gServiceCodeManagement")
    SiretDTO toSiretDTO(RequestFlux14SiretDTO requestFlux14SiretDTO);
}

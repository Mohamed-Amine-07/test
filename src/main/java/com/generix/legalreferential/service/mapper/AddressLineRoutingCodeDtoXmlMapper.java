package com.generix.legalreferential.service.mapper;

import com.generix.legalreferential.service.dto.custom.annuaire.InformationAnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import com.generix.legalreferential.service.dto.custom.flux13.*;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * Mapper for the DTO {@link AddressLineRoutingCodeRequestDTO} and  {@link AnnuaireActualisationXmlDTO}.
 */
@Mapper(componentModel = "spring")
public interface AddressLineRoutingCodeDtoXmlMapper {
    AddressLineRoutingCodeDtoXmlMapper INSTANCE = Mappers.getMapper(AddressLineRoutingCodeDtoXmlMapper.class);

    @Mapping(source = "etatAdministratif", target = "statut")
    @Mapping(source = "siret", target = "idSIRET")
    @Mapping(source = "identifiantRoutage", target = "idRoutage")
    @Mapping(source = "libelleCodeRoutage", target = "nom")
    @Mapping(source = "adresse.ligneAdresse1", target = "ligneAdresse1")
    @Mapping(source = "adresse.ligneAdresse2", target = "ligneAdresse2")
    @Mapping(source = "adresse.ligneAdresse3", target = "ligneAdresse3")
    @Mapping(source = "adresse.localite", target = "localite")
    @Mapping(source = "adresse.codePostal", target = "cp")
    @Mapping(source = "adresse.subDivisionPays", target = "subdivisionPays")
    @Mapping(source = "adresse.codePays", target = "codePays")
    CodeRoutageXmlDTO mapToCodeRoutage(AnnuaireCodeRoutageRequest codeRoutageRequest);

    @Mapping(source = "periodeEffet.dateDebutEffet", target = "dateDebut")
    @Mapping(source = "periodeEffet.dateFinEffet", target = "dateFin")
    DateEffetXmlDTO mapToDateEffet(PeriodeEffetDTO periodeEffet);

    @Mapping(source = "siren", target = "idLinSIREN")
    @Mapping(source = "siret", target = "idLinSIRET")
    @Mapping(source = "identifiantRoutage", target = "idLinRoutage")
    @Mapping(source = "suffixeAdressage", target = "suffixe")
    IdentifiantXmlDTO mapToIdentifiant(InformationAnnuaireDTO informationAnnuaire);

    @Mapping(source = "informationAnnuaire", target = "identifiant")
    InfoAdressageXmlDTO mapToInfoAdressage(InformationAnnuaireDTO informationAnnuaire);

    //    @Mapping(source = "informationAnnuaire.siren", target = "nature")
    @Mapping(source = "periodeEffet", target = "dateEffet")
    @Mapping(source = "informationAnnuaire", target = "infoAdressage")
    @Mapping(source = "informationAnnuaire.matriculePlateforme", target = "idPlateforme")
    LigneAnnuaireXmlDTO mapToLigneAnnuaire(AnnuaireAdressLineRequestBody adressLineRequestBody);

    @Mapping(source = "codesRoutage", target = "blocCodesRoutage.codesRoutage")
    @Mapping(source = "lignesAdressage", target = "blocLignesAnnuaire.lignesAdressage")
    AnnuaireActualisationXmlDTO mapToAnnuaireActualisation(AddressLineRoutingCodeRequestDTO dto);
}

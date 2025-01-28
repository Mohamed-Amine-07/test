package com.generix.legalreferential.service.mapper.flux13;

import static com.generix.legalreferential.config.Constants.*;

import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.Nature;
import com.generix.legalreferential.service.dto.custom.enumeration.Operation;
import com.generix.legalreferential.service.dto.custom.flux13.*;
import java.util.Map;
import java.util.function.Consumer;
import org.apache.logging.log4j.util.TriConsumer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

/**
 * Mapper for the DTO {@link AddressLineRoutingCodeRequestDTO} and  {@link AnnuaireActualisationXmlDTO}.
 */
@Mapper(componentModel = "spring")
public interface AddressLineRoutingCodeDtoXmlMapper {
    AddressLineRoutingCodeDtoXmlMapper INSTANCE = Mappers.getMapper(AddressLineRoutingCodeDtoXmlMapper.class);

    @Named("convertToStatut")
    default Statut convertToStatut(Statut etatAdministratif) {
        Map<Statut, Statut> statutMap = Map.of(Statut.F, Statut.I, Statut.A, Statut.A);
        return etatAdministratif != null ? statutMap.get(etatAdministratif) : null;
    }

    @Named("convertToNature")
    default Nature convertToNature(Operation operation) {
        Map<Operation, Nature> operationMap = Map.of(
            Operation.Creation,
            Nature.D,
            Operation.Modification,
            Nature.D,
            Operation.Annulation,
            Nature.M
        );
        return operation != null ? operationMap.get(operation) : null;
    }

    @Mapping(source = "etatAdministratif", target = "statut", qualifiedByName = "convertToStatut")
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
    CodeRoutageXmlDTO mapToCodeRoutage(CodeRoutageRequestDTO codeRoutageRequest);

    @Mapping(source = "periodeEffet.dateDebutEffet", target = "dateDebut")
    @Mapping(source = "periodeEffet.dateFinEffet", target = "dateFin")
    DateEffetXmlDTO mapToDateEffet(PeriodeEffetDTO periodeEffet);

    private void setIdentifiantElement(String value, String qualifiant, Consumer<IdentifiantElementXmlDTO> setter) {
        if (value != null && !value.isEmpty()) {
            setter.accept(new IdentifiantElementXmlDTO(value, qualifiant));
        }
    }

    @Mapping(source = "siren", target = "idLinSIREN")
    @Mapping(source = "siret", target = "idLinSIRET")
    @Mapping(source = "identifiantRoutage", target = "idLinRoutage")
    @Mapping(source = "suffixeAdressage", target = "suffixe")
    default IdentifiantXmlDTO mapToIdentifiant(InformationAnnuaireDTO informationAnnuaire) {
        IdentifiantXmlDTO identifiantXmlDTO = new IdentifiantXmlDTO();

        setIdentifiantElement(informationAnnuaire.getSiren(), TYPE_IDENTIFIANT_SIREN, identifiantXmlDTO::setIdLinSIREN);
        setIdentifiantElement(informationAnnuaire.getSiret(), TYPE_IDENTIFIANT_SIRET, identifiantXmlDTO::setIdLinSIRET);
        setIdentifiantElement(
            informationAnnuaire.getIdentifiantRoutage(),
            TYPE_IDENTIFIANT_ROUTAGE_CODE,
            identifiantXmlDTO::setIdLinRoutage
        );

        identifiantXmlDTO.setSuffixe(informationAnnuaire.getSuffixeAdressage());

        return identifiantXmlDTO;
    }

    @Mapping(source = "informationAnnuaire", target = "identifiant")
    InfoAdressageXmlDTO mapToInfoAdressage(InformationAnnuaireDTO informationAnnuaire);

    @Mapping(source = "operation", target = "nature", qualifiedByName = "convertToNature")
    @Mapping(source = "periodeEffet", target = "dateEffet")
    @Mapping(source = "informationAdressage", target = "infoAdressage")
    @Mapping(source = "informationAdressage.matriculePlateforme", target = "idPlateforme")
    LigneAnnuaireXmlDTO mapToLigneAnnuaire(LigneAnnuaireRequestDTO adressLineRequestBody);

    @Mapping(source = "codesRoutage", target = "blocCodesRoutage.codesRoutage")
    @Mapping(source = "lignesAdressage", target = "blocLignesAnnuaire.lignesAdressage")
    AnnuaireActualisationXmlDTO mapToAnnuaireActualisation(AddressLineRoutingCodeRequestDTO dto);
}

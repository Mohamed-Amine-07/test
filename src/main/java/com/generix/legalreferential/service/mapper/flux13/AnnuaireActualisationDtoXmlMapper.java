package com.generix.legalreferential.service.mapper.flux13;

import static com.generix.legalreferential.config.Constants.*;

import com.generix.legalreferential.domain.enumeration.Nature;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAdressageDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.Operation;
import com.generix.legalreferential.service.dto.custom.flux13.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

/**
 * Mapper for the DTO {@link AnnuaireActualisationRequestDTO} and  {@link AnnuaireActualisationXmlDTO}.
 */
@Mapper(componentModel = "spring")
public interface AnnuaireActualisationDtoXmlMapper {
    AnnuaireActualisationDtoXmlMapper INSTANCE = Mappers.getMapper(AnnuaireActualisationDtoXmlMapper.class);
    static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    static final DateTimeFormatter OUTPUT_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd");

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

    @Named("formatDate")
    default String formatDate(String date) {
        if (date == null || date.isEmpty()) {
            return null; // Gérer les valeurs null ou vides
        }
        try {
            LocalDate localDate = LocalDate.parse(date, INPUT_FORMAT);
            return localDate.format(OUTPUT_FORMAT);
        } catch (Exception e) {
            return null; // Retourner null en cas d'erreur de format
        }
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
    CodeRoutageXmlDTO mapToCodeRoutageXmlDTO(CodeRoutageRequestDTO codeRoutageRequest);

    @Mapping(source = "periodeEffet.dateDebutEffet", target = "dateDebut", qualifiedByName = "formatDate")
    @Mapping(source = "periodeEffet.dateFinEffet", target = "dateFin", qualifiedByName = "formatDate")
    DateEffetXmlDTO mapToDateEffetXmlDTO(PeriodeEffetDTO periodeEffet);

    private void setIdentifiantElementXmlDTO(String value, String qualifiant, Consumer<IdentifiantElementXmlDTO> setter) {
        if (value != null && !value.isEmpty()) {
            setter.accept(new IdentifiantElementXmlDTO(value, qualifiant));
        }
    }

    @Mapping(target = "idLinSIREN")
    @Mapping(target = "idLinSIRET")
    @Mapping(target = "idLinRoutage")
    @Mapping(target = "suffixe")
    default IdentifiantXmlDTO mapToIdentifiantXmlDTO(InformationAdressageDTO informationAnnuaire) {
        IdentifiantXmlDTO identifiantXmlDTO = new IdentifiantXmlDTO();

        setIdentifiantElementXmlDTO(informationAnnuaire.getSiren(), TYPE_IDENTIFIANT_SIREN, identifiantXmlDTO::setIdLinSIREN);
        setIdentifiantElementXmlDTO(informationAnnuaire.getSiret(), TYPE_IDENTIFIANT_SIRET, identifiantXmlDTO::setIdLinSIRET);
        setIdentifiantElementXmlDTO(
            informationAnnuaire.getIdentifiantRoutage(),
            TYPE_IDENTIFIANT_ROUTAGE_CODE,
            identifiantXmlDTO::setIdLinRoutage
        );

        identifiantXmlDTO.setSuffixe(informationAnnuaire.getSuffixeAdressage());

        return identifiantXmlDTO;
    }

    @Mapping(source = "informationAnnuaire", target = "identifiant")
    InfoAdressageXmlDTO mapToInfoAdressageXmlDTO(InformationAdressageDTO informationAnnuaire);

    @Mapping(source = "operation", target = "nature", qualifiedByName = "convertToNature")
    @Mapping(source = "periodeEffet", target = "dateEffet")
    @Mapping(source = "informationAdressage", target = "infoAdressage")
    @Mapping(source = "informationAdressage.matriculePlateforme", target = "idPlateforme")
    LigneAnnuaireXmlDTO mapToLigneAnnuaireXmlDTO(LigneAnnuaireRequestDTO adressLineRequestBody);

    @Mapping(target = "blocCodesRoutage.codesRoutage")
    @Mapping(target = "blocLignesAnnuaire.lignesAdressage")
    default AnnuaireActualisationXmlDTO mapToAnnuaireActualisationXmlDTO(AnnuaireActualisationRequestDTO dto) {
        AnnuaireActualisationXmlDTO xmlDTO = new AnnuaireActualisationXmlDTO();

        Optional
            .ofNullable(dto.getCodesRoutage())
            .filter(list -> !list.isEmpty())
            .ifPresent(codes ->
                xmlDTO.setBlocCodesRoutage(
                    new BlocCodesRoutageXmlDTO(codes.stream().map(this::mapToCodeRoutageXmlDTO).collect(Collectors.toList()))
                )
            );

        Optional
            .ofNullable(dto.getLignesAdressage())
            .filter(list -> !list.isEmpty())
            .ifPresent(lignes ->
                xmlDTO.setBlocLignesAnnuaire(
                    new BlocLignesAnnuaireXmlDTO(lignes.stream().map(this::mapToLigneAnnuaireXmlDTO).collect(Collectors.toList()))
                )
            );

        return xmlDTO;
    }
}

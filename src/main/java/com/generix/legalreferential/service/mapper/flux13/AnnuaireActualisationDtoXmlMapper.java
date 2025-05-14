package com.generix.legalreferential.service.mapper.flux13;

import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE;
import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_SIREN;
import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_SIRET;

import com.generix.legalreferential.domain.enumeration.Nature;
import com.generix.legalreferential.domain.enumeration.Operation;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAdressageDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationXmlDTO;
import com.generix.legalreferential.service.dto.custom.flux13.BlocCodesRoutageXmlDTO;
import com.generix.legalreferential.service.dto.custom.flux13.BlocLignesAnnuaireXmlDTO;
import com.generix.legalreferential.service.dto.custom.flux13.CodeRoutageRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.CodeRoutageXmlDTO;
import com.generix.legalreferential.service.dto.custom.flux13.DateEffetXmlDTO;
import com.generix.legalreferential.service.dto.custom.flux13.ElementWithQualifiantXmlDTO;
import com.generix.legalreferential.service.dto.custom.flux13.IdentifiantXmlDTO;
import com.generix.legalreferential.service.dto.custom.flux13.InfoAdressageXmlDTO;
import com.generix.legalreferential.service.dto.custom.flux13.LigneAnnuaireRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.LigneAnnuaireXmlDTO;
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
    DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    DateTimeFormatter OUTPUT_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd");

    @Named("convertToStatut")
    default String convertToStatut(Statut etatAdministratif) {
        if(etatAdministratif == null) {
            return null;
        }
        Map<Statut, Statut> statutMap = Map.of(Statut.F, Statut.I, Statut.C, Statut.I);
        return statutMap.getOrDefault(etatAdministratif, etatAdministratif).name();
    }

    @Named("convertToNature")
    default Nature convertToNature(Operation operation) {
        if (operation == null) return null;
        Map<Operation, Nature> operationMap = Map.of(
            Operation.Creation,
            Nature.D,
            Operation.Modification,
            Nature.D,
            Operation.Annulation,
            Nature.M
        );
        return operationMap.getOrDefault(operation, null);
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

    default CodeRoutageXmlDTO mapToCodeRoutageXmlDTO(CodeRoutageRequestDTO codeRoutageRequest) {
        CodeRoutageXmlDTO codeRoutageXmlDTO = new CodeRoutageXmlDTO();

        codeRoutageXmlDTO.setStatut(convertToStatut(codeRoutageRequest.getEtatAdministratif()));
        setElementWithQualifiantXmlDTO(codeRoutageRequest.getSiret(), TYPE_IDENTIFIANT_SIRET, codeRoutageXmlDTO::setIdSIRET);
        setElementWithQualifiantXmlDTO(
            codeRoutageRequest.getIdentifiantRoutage(),
            TYPE_IDENTIFIANT_ROUTAGE_CODE,
            codeRoutageXmlDTO::setIdRoutage
        );
        codeRoutageXmlDTO.setNom(codeRoutageRequest.getLibelleCodeRoutage());
        if (codeRoutageRequest.getAdresse() != null) {
            codeRoutageXmlDTO.setLigneAdresse1(codeRoutageRequest.getAdresse().getLigneAdresse1());
            codeRoutageXmlDTO.setLigneAdresse2(codeRoutageRequest.getAdresse().getLigneAdresse2());
            codeRoutageXmlDTO.setLigneAdresse3(codeRoutageRequest.getAdresse().getLigneAdresse3());
            codeRoutageXmlDTO.setLocalite(codeRoutageRequest.getAdresse().getLocalite());
            codeRoutageXmlDTO.setCp(codeRoutageRequest.getAdresse().getCodePostal());
            codeRoutageXmlDTO.setSubdivisionPays(codeRoutageRequest.getAdresse().getSubDivisionPays());
            codeRoutageXmlDTO.setCodePays(codeRoutageRequest.getAdresse().getCodePays());
        }

        return codeRoutageXmlDTO;
    }

    @Mapping(source = "periodeEffet.dateDebutEffet", target = "dateDebut", qualifiedByName = "formatDate")
    @Mapping(source = "periodeEffet.dateFinEffet", target = "dateFin", qualifiedByName = "formatDate")
    DateEffetXmlDTO mapToDateEffetXmlDTO(PeriodeEffetDTO periodeEffet);

    private void setElementWithQualifiantXmlDTO(String value, String qualifiant, Consumer<ElementWithQualifiantXmlDTO> setter) {
        if (value != null && !value.isEmpty()) {
            setter.accept(new ElementWithQualifiantXmlDTO(value, qualifiant));
        }
    }

    default IdentifiantXmlDTO mapToIdentifiantXmlDTO(InformationAdressageDTO informationAnnuaire) {
        IdentifiantXmlDTO identifiantXmlDTO = new IdentifiantXmlDTO();

        setElementWithQualifiantXmlDTO(informationAnnuaire.getSiren(), TYPE_IDENTIFIANT_SIREN, identifiantXmlDTO::setIdLinSIREN);
        setElementWithQualifiantXmlDTO(informationAnnuaire.getSiret(), TYPE_IDENTIFIANT_SIRET, identifiantXmlDTO::setIdLinSIRET);
        setElementWithQualifiantXmlDTO(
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

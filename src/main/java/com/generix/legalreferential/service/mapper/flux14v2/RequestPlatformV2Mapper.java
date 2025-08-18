package com.generix.legalreferential.service.mapper.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.PlatformPutRequest;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.service.dto.PlatformDTO;
import org.mapstruct.*;
import java.time.LocalDate;

/**
 * Mapper for Platform Flux14 v2 requests.
 */
@Mapper(componentModel = "spring")
public interface RequestPlatformV2Mapper {

    @Mapping(source = "idInstance.value", target = "instanceID")
    @Mapping(source = "statut", target = "platformStatus", qualifiedByName = "statutToEnum")
    @Mapping(source = "typePlateforme", target = "platformType", qualifiedByName = "typePlateformeToString")
    @Mapping(source = "matriculePlateforme.value", target = "platformMatricule")
    @Mapping(source = "sirenPlateforme.value", target = "platformSiren")
    @Mapping(source = "raisonSociale.value", target = "platformCompanyName")
    @Mapping(source = "appellationCommerciale", target = "platformCommercialName")
    @Mapping(source = "contactPlateforme", target = "platformContactOrUrl")
    @Mapping(source = "dateDebutImmatriculation.value", target = "registrationBeginDate", qualifiedByName = "stringToLocalDate")
    @Mapping(source = "dateFinImmatriculation.value", target = "registrationEndDate", qualifiedByName = "stringToLocalDate")
    @Mapping(target = "platformID", ignore = true)
    PlatformDTO toPlatformDTO(PlatformPutRequest platformPutRequest);

    @Named("motifToEnum")
    default Motif motifToEnum(Motif motif) {
        // Direct mapping since both are the same enum now
        return motif;
    }

    @Named("statutToEnum")
    default Statut statutToEnum(Statut statut) {
        // Direct mapping since both are the same enum now
        return statut;
    }

    @Named("typePlateformeToString")
    default String typePlateformeToString(com.generix.legalreferential.dtov2.flux14v2.TypePlateforme typePlateforme) {
        return typePlateforme != null ? typePlateforme.getValue() : null;
    }

    @Named("stringToLocalDate")
    default LocalDate stringToLocalDate(String dateString) {
        return dateString != null ? LocalDate.parse(dateString) : null;
    }
}

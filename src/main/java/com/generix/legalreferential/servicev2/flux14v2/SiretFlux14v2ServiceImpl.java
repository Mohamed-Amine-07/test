package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.dtov2.flux14v2.Adresse;
import com.generix.legalreferential.dtov2.flux14v2.Diffusible;
import com.generix.legalreferential.dtov2.flux14v2.DonneesB2gComplementaires;
import com.generix.legalreferential.dtov2.flux14v2.SiretPutRequest;
import com.generix.legalreferential.dtov2.flux14v2.TypeEtablissement;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.Flux14AdresseDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.Flux14DonneesB2gDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14SiretDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.version.SiretService;
import java.util.regex.Pattern;
import org.mapstruct.ap.shaded.freemarker.core.ReturnInstruction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.zalando.problem.Status;

/**
 * Service Implementation for managing Siret in Flux14v2.
 */
@Service
@Transactional
public class SiretFlux14v2ServiceImpl implements SiretFlux14v2Service {

    private static final Logger log = LoggerFactory.getLogger(SiretFlux14v2ServiceImpl.class);

    private static final Pattern SIRET_PATTERN = Pattern.compile("^[0-9]{14}$");

    private final SiretService siretService;

    public SiretFlux14v2ServiceImpl(@Qualifier("siretServiceImpl") SiretService siretService) {
        this.siretService = siretService;
    }

    @Override
    public SiretPutRequest putSiret(SiretPutRequest siretPutRequest) {
        log.debug("Request to process Siret from Flux14v2 : {}", siretPutRequest);

        log.info(
            "Processing Siret update for instance {} with SIRET {}",
            siretPutRequest.getIdInstance() != null ? siretPutRequest.getIdInstance().getValue() : null,
            siretPutRequest.getSiret() != null ? siretPutRequest.getSiret().getValue() : null
        );

        // Validate all mandatory fields regardless of motif (as per schema requirements)
        validateSiretRequest(siretPutRequest);

        // Convert Flux14v2 DTO to the format expected by existing business logic
        RequestFlux14SiretDTO requestFlux14SiretDTO = mapToRequestFlux14SiretDTO(siretPutRequest);

        // Call the existing business logic to update the database
        SiretDTO result = siretService.updateSiretFromFlux14(requestFlux14SiretDTO);

        log.info(
            "Siret processing completed for instance {}",
            siretPutRequest.getIdInstance() != null ? siretPutRequest.getIdInstance().getValue() : null
        );

        // Return the original request for successful operations, null for deletions
        return result != null ? siretPutRequest : null;
    }

    /**
     * Maps SiretPutRequest (v2) to RequestFlux14SiretDTO for existing business logic
     */
    private RequestFlux14SiretDTO mapToRequestFlux14SiretDTO(SiretPutRequest request) {
        RequestFlux14SiretDTO dto = new RequestFlux14SiretDTO();

        // Map instanceId (Integer to Long)
        if (request.getIdInstance() != null && request.getIdInstance().getValue() != null) {
            dto.setIdInstance(request.getIdInstance().getValue().longValue());
        }

        // Map motif enum (flux14v2.Motif to domain.enumeration.Motif)
        if (request.getMotif() != null) {
            dto.setMotif(mapMotif(request.getMotif()));
        }

        // Map status enum (flux14v2.Statut to domain.enumeration.Statut)
        // Provide default value if null since entity requires non-null status
        if (request.getStatut() != null) {
            dto.setStatut(mapStatut(request.getStatut()));
        } else {
            dto.setStatut(Statut.A); // Default to Active status
        }

        // Map siret
        if (request.getSiret() != null) {
            dto.setSiret(request.getSiret().getValue());
        }

        // Map establishment type enum (flux14v2.TypeEtablissement to domain.enumeration.EstablishmentType)
        // Provide default value if null since entity requires non-null establishmentType
        if (request.getTypeEtablissement() != null) {
            dto.setTypeEtablissement(mapTypeEtablissement(request.getTypeEtablissement()));
        } else {
            dto.setTypeEtablissement(EstablishmentType.P); // Default to Principal
        }

        // Map denomination
        if (request.getDenomination() != null) {
            dto.setDenomination(request.getDenomination().getValue());
        }

        // Map address if provided
        if (request.getAdresse() != null) {
            dto.setAdresse(mapAdresse(request.getAdresse()));
        }

        // Map donneesB2gComplementaires - set default values to false when not provided
        if (request.getDonneesB2gComplementaires() != null) {
            dto.setDonneesB2gComplementaires(mapDonneesB2g(request.getDonneesB2gComplementaires()));
        } else {
            // Set default values to false for all B2G fields when not provided
            Flux14DonneesB2gDTO defaultB2g = new Flux14DonneesB2gDTO();
            defaultB2g.setGestionEngagementJuridique(false);
            defaultB2g.setGestionCodeService(false);
            defaultB2g.setGestionEngagementJuridiqueOuService(false);
            defaultB2g.setMoa(false);
            defaultB2g.setMoaUniquement(false);
            defaultB2g.setGestionStatutMiseEnPaiement(false);
            dto.setDonneesB2gComplementaires(defaultB2g);
        }

        // Map diffusible field (v2 feature)
        if (request.getDiffusible() != null) {
            dto.setDiffusible(mapDiffusible(request.getDiffusible()));
        }

        return dto;
    }

    /**
     * Maps Motif (direct mapping since both are the same enum now)
     */
    private Motif mapMotif(Motif motif) {
        // Direct mapping since both are the same enum now
        return motif;
    }

    /**
     * Maps Statut (direct mapping since both are the same enum now)
     */
    private Statut mapStatut(Statut statut) {
        if (statut == Statut.I) {
            return Statut.F;
        } else {
            return statut;
        }
    }

    /**
     * Maps flux14v2.TypeEtablissement to domain.enumeration.EstablishmentType
     */
    private EstablishmentType mapTypeEtablissement(TypeEtablissement typeEtablissement) {
        if (typeEtablissement == null) return null;
        return switch (typeEtablissement) {
            case P -> EstablishmentType.P;
            case S -> EstablishmentType.S;
        };
    }

    /**
     * Maps flux14v2.Adresse to v1.Flux14AdresseDTO
     * For Flux 14, address fields are optional and invalid fields are ignored
     */
    private Flux14AdresseDTO mapAdresse(Adresse adresse) {
        if (adresse == null) return null;

        Flux14AdresseDTO dto = new Flux14AdresseDTO();

        // Map address fields only if they are valid according to business rules
        // For Flux 14, we ignore invalid address fields instead of rejecting the whole request
        dto.setLigneAdresse1(validateAndGetAddressField(adresse.getLigneAdresse1(), 255, "ligneAdresse1"));
        dto.setLigneAdresse2(validateAndGetAddressField(adresse.getLigneAdresse2(), 255, "ligneAdresse2"));
        dto.setLigneAdresse3(validateAndGetAddressField(adresse.getLigneAdresse3(), 255, "ligneAdresse3"));
        dto.setLocalite(validateAndGetAddressField(adresse.getLocalite(), 255, "localite"));
        dto.setCodePostal(validateAndGetAddressField(adresse.getCodePostal(), 10, "codePostal"));
        dto.setSubDivisionPays(validateAndGetAddressField(adresse.getSubDivisionPays(), 255, "subDivisionPays"));
        dto.setCodePays(validateAndGetAddressField(adresse.getCodePays(), 2, "codePays"));

        return dto;
    }

    /**
     * Validates an address field and returns it if valid, null if invalid
     * For Flux 14, invalid address fields are ignored rather than causing validation errors
     */
    private String validateAndGetAddressField(String value, int maxLength, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        // Check length constraint
        if (value.length() > maxLength) {
            log.warn("Address field '{}' exceeds maximum length of {} characters, ignoring field for Flux 14", fieldName, maxLength);
            return null;
        }

        // For codePostal, check if it contains only digits (if not empty)
        if ("codePostal".equals(fieldName) && !value.matches("^[0-9]{2,10}$")) {
            log.warn("Address field '{}' must contain only digits (2–10 characters), ignoring field for Flux 14", fieldName);
            return null;
        }

        // For codePays, check if it's exactly 2 characters
        if ("codePays".equals(fieldName) && value.length() != 2) {
            log.warn("Address field '{}' is not exactly 2 characters, ignoring field for Flux 14", fieldName);
            return null;
        }

        return value;
    }

    /**
     * Maps flux14v2.DonneesB2gComplementaires to v1.Flux14DonneesB2gDTO
     */
    private Flux14DonneesB2gDTO mapDonneesB2g(DonneesB2gComplementaires donneesB2g) {
        if (donneesB2g == null) return null;

        Flux14DonneesB2gDTO dto = new Flux14DonneesB2gDTO();
        dto.setGestionEngagementJuridique(donneesB2g.getGestionEngagementJuridique());
        dto.setGestionCodeService(donneesB2g.getGestionCodeService());
        dto.setGestionEngagementJuridiqueOuService(donneesB2g.getGestionEngagementJuridiqueOuService());
        dto.setMoa(donneesB2g.getMoa());
        dto.setMoaUniquement(donneesB2g.getMoaUniquement());
        dto.setGestionStatutMiseEnPaiement(donneesB2g.getGestionStatutMiseEnPaiement());
        return dto;
    }

    /**
     * Maps flux14v2.Diffusible to dtov2.enumeration.StatutDiffusion
     */
    private StatutDiffusion mapDiffusible(Diffusible diffusible) {
        if (diffusible == null) return null;

        return switch (diffusible) {
            case O -> StatutDiffusion.O;
            case P -> StatutDiffusion.P;
            case M -> StatutDiffusion.M;
        };
    }

    /**
     * Validate all mandatory SIRET request fields as per schema requirements
     */
    private void validateSiretRequest(SiretPutRequest request) {
        // Fast null checks first - all fields are mandatory per schema
        if (request.getSiret() == null || request.getSiret().getValue() == null) {
            throw new AnnuaireException("Le SIRET ne peut pas être nul", "Siret", "SIRET_NULL", Status.BAD_REQUEST);
        }

        if (request.getDenomination() == null || request.getDenomination().getValue() == null) {
            throw new AnnuaireException("La dénomination ne peut pas être nulle", "Siret", "DENOMINATION_NULL", Status.BAD_REQUEST);
        }

        if (request.getStatut() == null) {
            throw new AnnuaireException("Le statut ne peut pas être nul", "Siret", "STATUT_NULL", Status.BAD_REQUEST);
        }

        if (request.getTypeEtablissement() == null) {
            throw new AnnuaireException(
                "Le type d'établissement ne peut pas être nul",
                "Siret",
                "TYPE_ETABLISSEMENT_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getDiffusible() == null) {
            throw new AnnuaireException("Le statut de diffusion ne peut pas être nul", "Siret", "DIFFUSIBLE_NULL", Status.BAD_REQUEST);
        }

        // Length check before regex (cheaper operation)
        String siret = request.getSiret().getValue();
        if (siret.length() != 14) {
            throw new AnnuaireException(
                "Le SIRET doit contenir exactement 14 chiffres",
                "Siret",
                "INVALID_SIRET_LENGTH",
                Status.BAD_REQUEST
            );
        }

        // Use pre-compiled pattern for better performance
        if (!SIRET_PATTERN.matcher(siret).matches()) {
            throw new AnnuaireException(
                "Le SIRET doit contenir uniquement des chiffres",
                "Siret",
                "INVALID_SIRET_FORMAT",
                Status.BAD_REQUEST
            );
        }

        // Validate denomination is not empty (using StringUtils for better performance)
        if (!StringUtils.hasText(request.getDenomination().getValue())) {
            throw new AnnuaireException("La dénomination ne peut pas être vide", "Siret", "EMPTY_DENOMINATION", Status.BAD_REQUEST);
        }
    }
}

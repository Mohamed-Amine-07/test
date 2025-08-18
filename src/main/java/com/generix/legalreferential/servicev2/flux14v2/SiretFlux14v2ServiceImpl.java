package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14SiretDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.Flux14AdresseDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.Flux14DonneesB2gDTO;
import com.generix.legalreferential.dtov2.flux14v2.SiretPutRequest;
import com.generix.legalreferential.dtov2.flux14v2.TypeEtablissement;
import com.generix.legalreferential.dtov2.flux14v2.Diffusible;
import com.generix.legalreferential.dtov2.flux14v2.Adresse;
import com.generix.legalreferential.dtov2.flux14v2.DonneesB2gComplementaires;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.service.version.SiretService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing Siret in Flux14v2.
 */
@Service
@Transactional
public class SiretFlux14v2ServiceImpl implements SiretFlux14v2Service {

    private static final Logger log = LoggerFactory.getLogger(SiretFlux14v2ServiceImpl.class);

    private final SiretService siretService;

    public SiretFlux14v2ServiceImpl(@Qualifier("siretServiceImpl") SiretService siretService) {
        this.siretService = siretService;
    }

    @Override
    public SiretPutRequest putSiret(SiretPutRequest siretPutRequest) {
        log.debug("Request to process Siret from Flux14v2 : {}", siretPutRequest);

        log.info("Processing Siret update for instance {} with SIRET {}",
                siretPutRequest.getIdInstance() != null ? siretPutRequest.getIdInstance().getValue() : null,
                siretPutRequest.getSiret() != null ? siretPutRequest.getSiret().getValue() : null);

        // Convert Flux14v2 DTO to the format expected by existing business logic
        RequestFlux14SiretDTO requestFlux14SiretDTO = mapToRequestFlux14SiretDTO(siretPutRequest);

        // Call the existing business logic to update the database
        SiretDTO result = siretService.updateSiretFromFlux14(requestFlux14SiretDTO);

        log.info("Siret processing completed for instance {}",
                siretPutRequest.getIdInstance() != null ? siretPutRequest.getIdInstance().getValue() : null);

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
        // Direct mapping since both are the same enum now
        return statut;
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
     */
    private Flux14AdresseDTO mapAdresse(Adresse adresse) {
        if (adresse == null) return null;

        Flux14AdresseDTO dto = new Flux14AdresseDTO();
        dto.setLigneAdresse1(adresse.getLigneAdresse1());
        dto.setLigneAdresse2(adresse.getLigneAdresse2());
        dto.setLigneAdresse3(adresse.getLigneAdresse3());
        dto.setLocalite(adresse.getLocalite());
        dto.setCodePostal(adresse.getCodePostal());
        dto.setSubDivisionPays(adresse.getSubDivisionPays());
        dto.setCodePays(adresse.getCodePays());
        return dto;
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
}

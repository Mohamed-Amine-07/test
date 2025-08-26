package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.domain.enumeration.*;
import com.generix.legalreferential.domain.enumeration.MotifEtendu;
import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.service.dto.custom.flux14.v1.*;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.version.AddressLineService;
import org.slf4j.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.zalando.problem.Status;

/**
 * Service Implementation for managing Address Line in Flux14v2.
 */
@Service
@Transactional
public class AddressLineFlux14v2ServiceImpl implements AddressLineFlux14v2Service {

    private static final Logger log = LoggerFactory.getLogger(AddressLineFlux14v2ServiceImpl.class);

    private final AddressLineService addressLineService;

    public AddressLineFlux14v2ServiceImpl(AddressLineService addressLineService) {
        this.addressLineService = addressLineService;
    }

    @Override
    public void updateAddressLine(AddressLinePutRequest addressLinePutRequest) {
        log.debug("Request to update Address Line from Flux14v2 : {}", addressLinePutRequest);

        // Validate all mandatory fields regardless of motif (as per schema requirements)
        validateAddressLineRequest(addressLinePutRequest);

        log.info(
            "Processing Address Line update for instance {} with identifier {}",
            addressLinePutRequest.getIdInstance(),
            addressLinePutRequest.getInformationsAdressage().getIdentifiantAdressage()
        );

        // Convert Flux14v2 DTO to the format expected by v1 business logic
        RequestFlux14AdresseLigneDTO requestFlux14AdresseLigneDTO = mapToRequestFlux14AdresseLigneDTO(addressLinePutRequest);

        // Call the existing v1 business logic to update the database (same as v1 controller)
        addressLineService.updateAdressLigneFromFlux14(requestFlux14AdresseLigneDTO);

        log.info("Address Line processing completed for instance {}", addressLinePutRequest.getIdInstance());
    }

    /**
     * Maps AddressLinePutRequest (v2) to RequestFlux14AdresseLigneDTO for v1 business logic
     */
    private RequestFlux14AdresseLigneDTO mapToRequestFlux14AdresseLigneDTO(AddressLinePutRequest request) {
        RequestFlux14AdresseLigneDTO dto = new RequestFlux14AdresseLigneDTO();

        // Map instanceId (Integer to Long)
        if (request.getIdInstance() != null) {
            dto.setIdInstance(request.getIdInstance().longValue());
        }

        // Map motif enum (flux14v2.MotifEtendu to domain.enumeration.MotifEtendu)
        if (request.getMotif() != null) {
            dto.setMotif(mapMotifEtendu(request.getMotif()));
        }

        // Map nature enum (flux14v2.NatureLigneAnnuaire to domain.enumeration.Nature)
        if (request.getNature() != null) {
            dto.setNature(mapNature(request.getNature()));
        }

        // Map periode effet (DatesEffet to Flux14PeriodeEffetDTO)
        if (request.getPeriodeEffet() != null) {
            dto.setPeriodeEffet(mapPeriodeEffet(request.getPeriodeEffet()));
        }

        // Map informations adressage (InformationsAdressage to Flux14InformationAdressageDTO)
        if (request.getInformationsAdressage() != null) {
            dto.setInformationsAdressage(mapInformationsAdressage(request.getInformationsAdressage()));
        }

        // Map matricule plateforme (String to String)
        if (request.getMatriculePlateforme() != null) {
            dto.setMatriculePlateforme(request.getMatriculePlateforme());
        }

        return dto;
    }

    /**
     * Maps MotifEtendu from v2 enum to domain enum
     */
    private MotifEtendu mapMotifEtendu(com.generix.legalreferential.dtov2.flux14v2.MotifEtendu motif) {
        if (motif == null) return null;
        switch (motif) {
            case C:
                return MotifEtendu.C;
            case V:
                return MotifEtendu.V;
            case P:
                return MotifEtendu.P;
            case S:
                return MotifEtendu.S;
            case N:
                return MotifEtendu.N;
            default:
                throw new AnnuaireException(
                    "Le motif ne peut pas être nul",
                    "Siren",
                    "MOTIF_CANNOT_BE_NULL",
                    Status.BAD_REQUEST
                );
        }
    }

    /**
     * Maps NatureLigneAnnuaire from v2 enum to domain enum
     */
    private Nature mapNature(NatureLigneAnnuaire nature) {
        if (nature == null) return null;
        switch (nature) {
            case D:
                return Nature.D;
            case M:
                return Nature.M;
            default:
                throw new AnnuaireException(
                    "Nature ne peut pas être nul",
                    "Siren",
                    "NATURE_CANNOT_BE_NULL",
                    Status.BAD_REQUEST
                );
        }
    }

    /**
     * Maps DatesEffet from v2 to Flux14PeriodeEffetDTO for v1 business logic
     */
    private Flux14PeriodeEffetDTO mapPeriodeEffet(com.generix.legalreferential.dtov2.flux14v2.DatesEffet periodeEffet) {
        if (periodeEffet == null) return null;

        Flux14PeriodeEffetDTO dto = new Flux14PeriodeEffetDTO();

        // Map date debut effet (String to String)
        if (periodeEffet.getDateDebutEffet() != null) {
            dto.setDateDebutEffet(periodeEffet.getDateDebutEffet());
        }

        // Map date fin effet (String to String)
        if (periodeEffet.getDateFinEffet() != null) {
            dto.setDateFinEffet(periodeEffet.getDateFinEffet());
        }

        // Map date fin effective (String to String)
        if (periodeEffet.getDatefinEffective() != null) {
            dto.setDatefinEffective(periodeEffet.getDatefinEffective());
        }

        return dto;
    }

    /**
     * Maps InformationsAdressage from v2 to Flux14InformationAdressageDTO for v1 business logic
     */
    private Flux14InformationAdressageDTO mapInformationsAdressage(
        com.generix.legalreferential.dtov2.flux14v2.InformationsAdressage informationsAdressage
    ) {
        if (informationsAdressage == null) return null;

        Flux14InformationAdressageDTO dto = new Flux14InformationAdressageDTO();

        // Map identifiant adressage
        dto.setIdentifiantAdressage(informationsAdressage.getIdentifiantAdressage());

        // Map SIREN destinataire
        if (informationsAdressage.getSirenDestinataire() != null) {
            dto.setSirenDestinataire(informationsAdressage.getSirenDestinataire().getValue());
        }

        // Map SIRET destinataire
        if (informationsAdressage.getSiretDestinataire() != null) {
            dto.setSiretDestinataire(informationsAdressage.getSiretDestinataire().getValue());
        }

        // Map identifiant routage destinataire
        if (informationsAdressage.getIdentifiantRoutageDestinataire() != null) {
            dto.setIdentifiantRoutageDestinataire(informationsAdressage.getIdentifiantRoutageDestinataire());
        }

        // Map suffixe
        dto.setSuffixe(informationsAdressage.getSuffixe());

        return dto;
    }

    /**
     * Validate all mandatory Address Line request fields as per schema requirements
     * Performance optimized: fail fast on cheaper validations first
     */
    private void validateAddressLineRequest(AddressLinePutRequest request) {
        // Fast null checks first - all fields are mandatory per schema
        if (request.getMotif() == null) {
            throw new AnnuaireException(
                "Le motif ne peut pas être nul",
                "AddressLine",
                "MOTIF_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getNature() == null) {
            throw new AnnuaireException(
                "La nature ne peut pas être nulle",
                "AddressLine",
                "NATURE_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getPeriodeEffet() == null) {
            throw new AnnuaireException(
                "La période d'effet ne peut pas être nulle",
                "AddressLine",
                "PERIODE_EFFET_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getInformationsAdressage() == null) {
            throw new AnnuaireException(
                "Les informations d'adressage ne peuvent pas être nulles",
                "AddressLine",
                "INFORMATIONS_ADRESSAGE_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getMatriculePlateforme() == null) {
            throw new AnnuaireException(
                "Le matricule plateforme ne peut pas être nul",
                "AddressLine",
                "MATRICULE_PLATEFORME_NULL",
                Status.BAD_REQUEST
            );
        }

        // Validate matricule plateforme is not empty (using StringUtils for better performance)
        if (!StringUtils.hasText(request.getMatriculePlateforme())) {
            throw new AnnuaireException(
                "Le matricule plateforme ne peut pas être vide",
                "AddressLine",
                "EMPTY_MATRICULE_PLATEFORME",
                Status.BAD_REQUEST
            );
        }

        // Validate nested informations adressage fields
        validateInformationsAdressage(request.getInformationsAdressage());

        // Validate periode effet fields
        validatePeriodeEffet(request.getPeriodeEffet());
    }

    /**
     * Validate informations adressage nested fields
     */
    private void validateInformationsAdressage(InformationsAdressage informationsAdressage) {
        if (informationsAdressage.getIdentifiantAdressage() == null) {
            throw new AnnuaireException(
                "L'identifiant d'adressage ne peut pas être nul",
                "AddressLine",
                "IDENTIFIANT_ADRESSAGE_NULL",
                Status.BAD_REQUEST
            );
        }

        if (!StringUtils.hasText(informationsAdressage.getIdentifiantAdressage())) {
            throw new AnnuaireException(
                "L'identifiant d'adressage ne peut pas être vide",
                "AddressLine",
                "EMPTY_IDENTIFIANT_ADRESSAGE",
                Status.BAD_REQUEST
            );
        }

        // Validate SIREN destinataire (mandatory field)
        if (informationsAdressage.getSirenDestinataire() == null ||
            informationsAdressage.getSirenDestinataire().getValue() == null) {
            throw new AnnuaireException(
                "Le SIREN destinataire ne peut pas être nul",
                "AddressLine",
                "SIREN_DESTINATAIRE_NULL",
                Status.BAD_REQUEST
            );
        }

        // Validate SIREN format
        String sirenDestinataire = informationsAdressage.getSirenDestinataire().getValue();
        if (sirenDestinataire.length() != 9) {
            throw new AnnuaireException(
                "Le SIREN destinataire doit contenir exactement 9 chiffres",
                "AddressLine",
                "INVALID_SIREN_DESTINATAIRE_LENGTH",
                Status.BAD_REQUEST
            );
        }

        if (!sirenDestinataire.matches("^[0-9]{9}$")) {
            throw new AnnuaireException(
                "Le SIREN destinataire doit contenir uniquement des chiffres",
                "AddressLine",
                "INVALID_SIREN_DESTINATAIRE_FORMAT",
                Status.BAD_REQUEST
            );
        }
    }

    /**
     * Validate periode effet nested fields
     */
    private void validatePeriodeEffet(DatesEffet periodeEffet) {
        if (periodeEffet.getDateDebutEffet() == null) {
            throw new AnnuaireException(
                "La date de début d'effet ne peut pas être nulle",
                "AddressLine",
                "DATE_DEBUT_EFFET_NULL",
                Status.BAD_REQUEST
            );
        }
    }
}

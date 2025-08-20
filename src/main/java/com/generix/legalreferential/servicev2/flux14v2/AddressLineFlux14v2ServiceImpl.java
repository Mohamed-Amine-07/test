package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.AddressLinePutRequest;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14AdresseLigneDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.version.AddressLineService;
import com.generix.legalreferential.dtov2.flux14v2.NatureLigneAnnuaire;
import com.generix.legalreferential.service.dto.custom.flux14.v1.Flux14PeriodeEffetDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.Flux14InformationAdressageDTO;
import com.generix.legalreferential.domain.enumeration.MotifEtendu;
import com.generix.legalreferential.domain.enumeration.Nature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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

        log.info("Processing Address Line update for instance {} with identifier {}",
                addressLinePutRequest.getIdInstance().getValue(),
                addressLinePutRequest.getInformationsAdressage().getIdentifiantAdressage());

        // Convert Flux14v2 DTO to the format expected by v1 business logic
        RequestFlux14AdresseLigneDTO requestFlux14AdresseLigneDTO = mapToRequestFlux14AdresseLigneDTO(addressLinePutRequest);

        // Call the existing v1 business logic to update the database (same as v1 controller)
        addressLineService.updateAdressLigneFromFlux14(requestFlux14AdresseLigneDTO);

        log.info("Address Line processing completed for instance {}", addressLinePutRequest.getIdInstance().getValue());
    }
    /**
     * Maps AddressLinePutRequest (v2) to RequestFlux14AdresseLigneDTO for v1 business logic
     */
    private RequestFlux14AdresseLigneDTO mapToRequestFlux14AdresseLigneDTO(AddressLinePutRequest request) {
        RequestFlux14AdresseLigneDTO dto = new RequestFlux14AdresseLigneDTO();

        // Map instanceId (Integer to Long)
        if (request.getIdInstance() != null) {
            dto.setIdInstance(request.getIdInstance().getValue().longValue());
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

        // Map matricule plateforme (MatriculePlateforme to String)
        if (request.getMatriculePlateforme() != null) {
            dto.setMatriculePlateforme(request.getMatriculePlateforme().getValue());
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

        // Map date debut effet (LocalDate to String in yyyy-MM-dd format)
        if (periodeEffet.getDateDebutEffet() != null) {
            dto.setDateDebutEffet(periodeEffet.getDateDebutEffet().getValue().toString());
        }

        // Map date fin effet (LocalDate to String in yyyy-MM-dd format)
        if (periodeEffet.getDateFinEffet() != null) {
            dto.setDateFinEffet(periodeEffet.getDateFinEffet().getValue().toString());
        }

        // Map date fin effective (LocalDate to String in yyyy-MM-dd format)
        if (periodeEffet.getDatefinEffective() != null) {
            dto.setDatefinEffective(periodeEffet.getDatefinEffective().getValue().toString());
        }

        return dto;
    }

    /**
     * Maps InformationsAdressage from v2 to Flux14InformationAdressageDTO for v1 business logic
     */
    private Flux14InformationAdressageDTO mapInformationsAdressage(com.generix.legalreferential.dtov2.flux14v2.InformationsAdressage informationsAdressage) {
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
            dto.setIdentifiantRoutageDestinataire(informationsAdressage.getIdentifiantRoutageDestinataire().getValue());
        }

        // Map suffixe
        dto.setSuffixe(informationsAdressage.getSuffixe());

        return dto;
    }
}

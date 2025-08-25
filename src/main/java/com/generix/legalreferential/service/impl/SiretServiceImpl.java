package com.generix.legalreferential.service.impl;

import static com.generix.legalreferential.shared.Constants.ADRESSE;
import static com.generix.legalreferential.shared.Constants.B2G_LEGAL_ENGAGEMENT;
import static com.generix.legalreferential.shared.Constants.B2G_LEGAL_OR_SERVICE_ENGAGEMENT;
import static com.generix.legalreferential.shared.Constants.B2G_MOA;
import static com.generix.legalreferential.shared.Constants.B2G_MOA_ONLY;
import static com.generix.legalreferential.shared.Constants.B2G_PAYMENT_STATUS;
import static com.generix.legalreferential.shared.Constants.B2G_SERVICE_CODE;
import static com.generix.legalreferential.shared.Constants.DENOMINATION;
import static com.generix.legalreferential.shared.Constants.DIFFUSIBLE;
import static com.generix.legalreferential.shared.Constants.ESTABLISHMENT_TYPE;
import static com.generix.legalreferential.shared.Constants.SIREN_IN_SIRET;
import static com.generix.legalreferential.shared.Constants.SIRET;
import static com.generix.legalreferential.shared.Constants.STATUS;

import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.repository.*;
import com.generix.legalreferential.service.dto.*;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireSiretWithSirenDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.*;
import com.generix.legalreferential.service.dto.custom.filter.v1.*;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14SiretDTO;
import com.generix.legalreferential.service.dto.custom.response.*;
import com.generix.legalreferential.service.dto.custom.specification.SiretSpecification;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.SiretMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireSiretMapper;
import com.generix.legalreferential.service.mapper.flux14.RequestSiretMapper;
import com.generix.legalreferential.service.version.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import org.slf4j.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

/**
 * Service Implementation for managing {@link Siret}.
 */
@Service
@Transactional
public class SiretServiceImpl implements SiretService {

    private static final String ENTITY_NAME = "siret";

    private final Logger log = LoggerFactory.getLogger(SiretServiceImpl.class);

    private final SiretRepository siretRepository;

    private final SirenRepository sirenRepository;

    private final SiretMapper siretMapper;

    private final AnnuaireSiretMapper annuaireSiretMapper;

    private final RequestSiretMapper requestSiretMapper;
    private final SirenService sirenService;
    private final AddressLineRepository addressLineRepository;
    private final RoutingCodeRepository routingCodeRepository;

    public SiretServiceImpl(
        SiretRepository siretRepository,
        SirenRepository sirenRepository,
        SiretMapper siretMapper,
        AnnuaireSiretMapper annuaireSiretMapper,
        RequestSiretMapper requestSiretMapper,
        SirenService sirenService,
        AddressLineRepository addressLineRepository,
        RoutingCodeRepository routingCodeRepository
    ) {
        this.siretRepository = siretRepository;
        this.sirenRepository = sirenRepository;
        this.siretMapper = siretMapper;
        this.annuaireSiretMapper = annuaireSiretMapper;
        this.requestSiretMapper = requestSiretMapper;
        this.sirenService = sirenService;
        this.addressLineRepository = addressLineRepository;
        this.routingCodeRepository = routingCodeRepository;
    }

    @Override
    public SiretDTO save(SiretDTO siretDTO) {
        this.log.debug("Request to save Siret : {}", siretDTO);
        Siret siret = this.siretMapper.toEntity(siretDTO);
        siret = this.siretRepository.save(siret);
        return this.siretMapper.toDto(siret);
    }

    @Override
    public SiretDTO findBysiret(String siret) {
        this.log.debug("Request to get by Siret : {}", siret);
        return this.siretMapper.toDto(
                this.siretRepository.findBySiret(siret).orElseThrow(() ->
                        new AnnuaireException(
                            String.format("Le Siret avec le numéro '%s' n'a pas été trouvé.", siret),
                            ENTITY_NAME,
                            "SIRET_NOT_FOUND",
                            Status.NOT_FOUND
                        )
                    )
            );
    }

    @Override
    public SiretDTO update(SiretDTO siretDTO) {
        this.log.debug("Request to update Siret : {}", siretDTO);
        Siret siret = this.siretMapper.toEntity(siretDTO);
        siret = this.siretRepository.save(siret);
        return this.siretMapper.toDto(siret);
    }

    @Override
    public Optional<SiretDTO> partialUpdate(SiretDTO siretDTO) {
        this.log.debug("Request to partially update Siret : {}", siretDTO);

        return this.siretRepository.findById(siretDTO.getInstanceID())
            .map(existingSiret -> {
                this.siretMapper.partialUpdate(existingSiret, siretDTO);

                return existingSiret;
            })
            .map(this.siretRepository::save)
            .map(this.siretMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SiretDTO> findAll(Pageable pageable) {
        this.log.debug("Request to get all Sirets");
        return this.siretRepository.findAll(pageable).map(this.siretMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SiretDTO> findOne(Long id) {
        this.log.debug("Request to get Siret : {}", id);
        return this.siretRepository.findById(id).map(this.siretMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        this.log.debug("Request to delete Siret : {}", id);
        this.siretRepository.deleteById(id);
    }

    /**
     * Find Siret By instanceID
     *
     * @param instanceID siretNum
     * @param champs
     * @return the entity
     */
    @Override
    public Optional<AnnuaireSiretResponse> findByIdInstance(Long instanceID, List<String> champs) {
        this.log.debug("Request to get Siret by idInstance : {},[{}]", instanceID, champs);
        return Optional.of(
            this.siretRepository.findById(instanceID)
                .map(el -> {
                    if (champs != null && !champs.isEmpty()) {
                        return this.annuaireSiretMapper.siretToAnnuaireSiretDTO(el, champs);
                    } else {
                        return this.annuaireSiretMapper.siretToAnnuaireSiretDTO(el);
                    }
                })
                .orElseThrow(() ->
                    new AnnuaireException("Siret non trouvé pour l'idInstance donné.", ENTITY_NAME, "SIRET_NOT_FOUND", Status.NOT_FOUND)
                )
        );
    }

    @Override
    public Optional<AnnuaireSiretWithSirenDTO> findByCodeInseeAndEnvigueur(
        String codeInsee,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    ) {
        this.log.debug("Request to get Siret by codeInsee : {}, {}, [{}], [{}]", codeInsee, dateObservation, champs, inclure);
        return Optional.of(
            this.siretRepository.findByCodeInseeAndEnvigueur(codeInsee, dateObservation.atTime(23, 59, 59))
                .map(el -> {
                    if (champs != null && !champs.isEmpty()) {
                        return this.annuaireSiretMapper.siretToAnnuaireSiretDTO(el, champs, inclure);
                    } else {
                        return this.annuaireSiretMapper.siretToAnnuaireSiretWithSirenDTO(el);
                    }
                })
                .orElseThrow(() ->
                    new AnnuaireException(
                        "Siret non trouvé pour le codeInsee et la date donnés.",
                        ENTITY_NAME,
                        "SIRET_NOT_FOUND",
                        Status.NOT_FOUND
                    )
                )
        );
    }

    @Override
    public SearchAnnuaireSiretResponse searchByCriteria(AnnuaireSiretRequestFiltresDTO searchRequest) {
        if (searchRequest == null) {
            throw new AnnuaireException(
                "La requête de recherche ne peut pas être nulle",
                ENTITY_NAME,
                "REQUEST_CANNOT_BE_NULL",
                Status.BAD_REQUEST
            );
        }
        List<Siret> results;
        List<Sort.Order> orders = new ArrayList<>();
        if (searchRequest.getTris() != null && !searchRequest.getTris().isEmpty()) {
            for (RequestSiretTrisDTO tri : searchRequest.getTris()) {
                Sort.Direction direction = RequestTrisOrdre.ascendant.name().equals(tri.getOrdre().name())
                    ? Sort.Direction.ASC
                    : Sort.Direction.DESC;
                orders.add(new Sort.Order(direction, mapRequestFieldToEntityField(tri.getChamp())));
            }
        }
        Sort sort = Sort.by(orders);
        Pageable pageable = PageRequest.of(
            searchRequest.getIgnorer() != null ? searchRequest.getIgnorer().intValue() : 0,
            searchRequest.getLimite() != null && searchRequest.getLimite() > 0 ? searchRequest.getLimite().intValue() : Integer.MAX_VALUE,
            sort
        );
        Specification<Siret> specification = SiretSpecification.buildSpecification(searchRequest);
        Page<Siret> resultsPage = siretRepository.findAll(specification, pageable);

        if (resultsPage.isEmpty()) {
            SearchAnnuaireSiretResponse response = new SearchAnnuaireSiretResponse();
            response.setRecherche(searchRequest);
            response.setNombre_total_resultats((long) 0);

            return response;
        }

        results = resultsPage.getContent();
        SearchAnnuaireSiretResponse response = new SearchAnnuaireSiretResponse();
        response.setRecherche(searchRequest);
        response.setResultats(results.stream().map(annuaireSiretMapper::siretToAnnuaireSiretWithSirenDTO).collect(Collectors.toList()));
        response.setNombre_total_resultats((long) results.size());
        return response;
    }

    public static String mapRequestFieldToEntityField(RequestTrisSiretChamp champ) {
        if (champ == null) {
            return null;
        }

        switch (champ) {
            case siret:
                return SIRET;
            case siren:
                return SIREN_IN_SIRET;
            case denomination:
                return DENOMINATION;
            case typeEtablissement:
                return ESTABLISHMENT_TYPE;
            case adresse:
                return ADRESSE;
            case diffusible:
                return DIFFUSIBLE;
            case etatAdministratif:
                return STATUS;
            case moa:
                return B2G_MOA;
            case moaUniquement:
                return B2G_MOA_ONLY;
            case gestionStatutMiseEnPaiement:
                return B2G_PAYMENT_STATUS;
            case gestionEngagementJuridique:
                return B2G_LEGAL_ENGAGEMENT;
            case gestionEngagementJuridiqueOuService:
                return B2G_LEGAL_OR_SERVICE_ENGAGEMENT;
            case gestionCodeService:
                return B2G_SERVICE_CODE;
            default:
                return null;
        }
    }

    @Override
    public Optional<SiretDTO> findBySiret(String siret) {
        this.log.debug("Request to get Siret : {}", siret);
        List<Siret> sirets = this.siretRepository.findLatestActiveSiret(siret);
        if (sirets.isEmpty()) {
            return Optional.empty();
        }
        // Return the most recent one (first in the list since it's ordered by instanceID DESC)
        return Optional.of(this.siretMapper.toDto(sirets.get(0)));
    }

    private void updateRelatedAddressLinesAndRoutingCode(Long idInstance, SiretDTO siretDTO) {
        Siret siren = this.siretMapper.toEntity(siretDTO);

        List<AddressLine> addressLines = addressLineRepository.findByFkAddressLineSiretInstanceID(idInstance);
        addressLines.forEach(addressLine -> addressLine.setFkAddressLineSiret(siren));
        addressLineRepository.saveAll(addressLines);

        List<RoutingCode> RoutingCodes = routingCodeRepository.findByFkRoutingCodeSiretInstanceID(idInstance);
        RoutingCodes.forEach(routingCode -> routingCode.setFkRoutingCodeSiret(siren));
        routingCodeRepository.saveAll(RoutingCodes);
    }

    public void checkExistingSiret(SiretDTO siretDTO) {
        findBySiret(siretDTO.getSiret())
            .map(existing -> {
                boolean isSameInstance = Objects.equals(existing.getInstanceID(), siretDTO.getInstanceID());
                if (isSameInstance) {
                    save(siretDTO);
                    save(siretDTO);
                    updateRelatedAddressLinesAndRoutingCode(existing.getInstanceID(), siretDTO);
                } else {
                    SiretDTO savedNew = save(siretDTO);
                    updateRelatedAddressLinesAndRoutingCode(existing.getInstanceID(), savedNew);
                    delete(existing.getInstanceID());
                }
                return null;
            })
            .orElseGet(() -> {
                save(siretDTO);
                return null;
            });
    }

    private void checkExisitingSiretWithInstanceID(RequestFlux14SiretDTO requestFlux14SiretDTO) {
        this.findOne(requestFlux14SiretDTO.getIdInstance())
            .filter(existing -> !existing.getSiret().equals(requestFlux14SiretDTO.getSiret()))
            .ifPresent(conflict -> {
                throw new AnnuaireException(
                    String.format("L'id d'instance '%s' est déjà lié à un autre siret", requestFlux14SiretDTO.getIdInstance()),
                    ENTITY_NAME,
                    "SIRET_ALREADY_EXISTS",
                    Status.UNPROCESSABLE_ENTITY
                );
            });
    }

    @Override
    public SiretDTO updateSiretFromFlux14(RequestFlux14SiretDTO requestFlux14SiretDTO) {
        validateSiretRequest(requestFlux14SiretDTO);
        checkExisitingSiretWithInstanceID(requestFlux14SiretDTO);
        SiretDTO siretDTO = requestSiretMapper.toSiretDTO(requestFlux14SiretDTO);
        SirenDTO sirenDTO = getValidatedSiren(extractSiren(requestFlux14SiretDTO.getSiret()));

        switch (requestFlux14SiretDTO.getMotif()) {
            case C:
            case P:
                return handleCreateOrUpdate(siretDTO, sirenDTO);
            case S:
                handleDeletion(siretDTO);
                return null;
            default:
                throw new AnnuaireException(
                    String.format("Le motif '%s' fourni est invalide.", requestFlux14SiretDTO.getMotif()),
                    ENTITY_NAME,
                    "INVALID_MOTIF",
                    Status.UNPROCESSABLE_ENTITY
                );
        }
    }

    private void validateSiretRequest(RequestFlux14SiretDTO request) {
        if (request.getSiret() == null) {
            throw new AnnuaireException(
                "Le Siret ne peut pas être nul dans la requête",
                ENTITY_NAME,
                "SIRET_CANNOT_BE_NULL",
                Status.BAD_REQUEST
            );
        }
    }

    private SirenDTO getValidatedSiren(String siren) {
        return sirenService
            .findLatestActiveSiren(siren)
            .orElseThrow(() ->
                new AnnuaireException(
                    String.format("Le Siren avec le code '%s' n'a pas été trouvé.", siren),
                    "siren",
                    "SIREN_NOT_FOUND",
                    Status.NOT_FOUND
                )
            );
    }

    private SiretDTO handleCreateOrUpdate(SiretDTO siretDTO, SirenDTO sirenDTO) {
        Optional<SiretDTO> existingSiretOpt = findBySiret(siretDTO.getSiret());

        SiretDTO updatedSiretDTO = existingSiretOpt
            .map(existing -> {
                SiretDTO updated = updateFieldsRetainingOldValues(siretDTO, existing);
                checkExistingSiret(updated);
                return updated;
            })
            .orElse(siretDTO);

        updatedSiretDTO.setFkSiretSiren(sirenDTO);
        return save(updatedSiretDTO);
    }

    private void handleDeletion(SiretDTO siretDTO) {
        final boolean[] deletedById = {false};
        final boolean[] deletedBySiret = {false};

        // Always try deletion by idInstance
        if (siretDTO.getInstanceID() != null) {
            findOne(siretDTO.getInstanceID()).ifPresentOrElse(
                existing -> {
                    delete(siretDTO.getInstanceID());
                    log.debug("Deleted Siret with ID: {}", siretDTO.getInstanceID());
                    deletedById[0] = true;
                },
                () -> log.debug("Siret with ID {} not found", siretDTO.getInstanceID())
            );
        }

        // Always try deletion by SIRET number (independent of idInstance result)
        if (siretDTO.getSiret() != null) {
            findBySiret(siretDTO.getSiret()).ifPresentOrElse(
                existing -> {
                    delete(existing.getInstanceID());
                    log.debug("Deleted Siret with SIRET number: {}", siretDTO.getSiret());
                    deletedBySiret[0] = true;
                },
                () -> log.debug("Siret with SIRET number {} not found", siretDTO.getSiret())
            );
        }

        if (!deletedById[0] && !deletedBySiret[0]) {
            log.warn("No Siret found to delete with ID: {} and SIRET: {}", siretDTO.getInstanceID(), siretDTO.getSiret());
        } else {
            log.info("Siret deletion completed - By ID: {}, By SIRET: {}", deletedById[0], deletedBySiret[0]);
        }
    }

    public SiretDTO updateFieldsRetainingOldValues(SiretDTO source, SiretDTO target) {
        SiretDTO updatedTarget = new SiretDTO();
        // Copy fields from the original target to the new object
        updatedTarget.setInstanceID(target.getInstanceID());
        updatedTarget.setSiret(target.getSiret());
        updatedTarget.setStatus(target.getStatus());
        updatedTarget.setEstablishmentType(target.getEstablishmentType());
        updatedTarget.setDenomination(target.getDenomination());
        updatedTarget.setAddressLine1(target.getAddressLine1());
        updatedTarget.setAddressLine2(target.getAddressLine2());
        updatedTarget.setAddressLine3(target.getAddressLine3());
        updatedTarget.setAddressCity(target.getAddressCity());
        updatedTarget.setAddressCountrySubdivision(target.getAddressCountrySubdivision());
        updatedTarget.setAddressCountryCode(target.getAddressCountryCode());
        updatedTarget.setAddressCountryLabel(target.getAddressCountryLabel());
        updatedTarget.setb2gMoa(target.getb2gMoa());
        updatedTarget.setb2gMoaOnly(target.getb2gMoaOnly());
        updatedTarget.setb2gPaymentStatusManagement(target.getb2gPaymentStatusManagement());
        updatedTarget.setb2gLegalEngagementManagement(target.getb2gLegalEngagementManagement());
        updatedTarget.setb2gLegalOrServiceEngagementManagement(target.getb2gLegalOrServiceEngagementManagement());
        updatedTarget.setb2gServiceCodeManagement(target.getb2gServiceCodeManagement());
        updatedTarget.setDiffusible(target.getDiffusible());
        updatedTarget.setAddressPostalCode(target.getAddressPostalCode());

        // Update the new object based on the non-null values from source
        if (source.getInstanceID() != null) updatedTarget.setInstanceID(source.getInstanceID());
        if (source.getSiret() != null) updatedTarget.setSiret(source.getSiret());
        if (source.getStatus() != null) updatedTarget.setStatus(source.getStatus());
        if (source.getEstablishmentType() != null) updatedTarget.setEstablishmentType(source.getEstablishmentType());
        if (source.getDenomination() != null) updatedTarget.setDenomination(source.getDenomination());
        if (source.getAddressLine1() != null) updatedTarget.setAddressLine1(source.getAddressLine1());
        if (source.getAddressLine2() != null) updatedTarget.setAddressLine2(source.getAddressLine2());
        if (source.getAddressLine3() != null) updatedTarget.setAddressLine3(source.getAddressLine3());
        if (source.getAddressCity() != null) updatedTarget.setAddressCity(source.getAddressCity());
        if (source.getAddressCountrySubdivision() != null) updatedTarget.setAddressCountrySubdivision(
            source.getAddressCountrySubdivision()
        );
        if (source.getAddressCountryCode() != null) updatedTarget.setAddressCountryCode(source.getAddressCountryCode());
        if (source.getAddressCountryLabel() != null) updatedTarget.setAddressCountryLabel(source.getAddressCountryLabel());
        if (source.getb2gMoa() != null) updatedTarget.setb2gMoa(source.getb2gMoa());
        if (source.getb2gMoaOnly() != null) updatedTarget.setb2gMoaOnly(source.getb2gMoaOnly());
        if (source.getb2gPaymentStatusManagement() != null) updatedTarget.setb2gPaymentStatusManagement(
            source.getb2gPaymentStatusManagement()
        );
        if (source.getb2gLegalEngagementManagement() != null) updatedTarget.setb2gLegalEngagementManagement(
            source.getb2gLegalEngagementManagement()
        );
        if (source.getb2gLegalOrServiceEngagementManagement() != null) updatedTarget.setb2gLegalOrServiceEngagementManagement(
            source.getb2gLegalOrServiceEngagementManagement()
        );
        if (source.getb2gServiceCodeManagement() != null) updatedTarget.setb2gServiceCodeManagement(source.getb2gServiceCodeManagement());
        if (source.getDiffusible() != null) updatedTarget.setDiffusible(source.getDiffusible());
        if (source.getAddressPostalCode() != null) updatedTarget.setAddressPostalCode(source.getAddressPostalCode());

        return updatedTarget;
    }

    /**
     * Extracts the SIREN from a given SIRET.
     *
     * @param siret The 14-digit SIRET number.
     * @return The 9-digit SIREN number.
     * @throws IllegalArgumentException If the SIRET is null, empty, or not 14 digits.
     */
    public static String extractSiren(String siret) {
        if (siret == null || siret.length() != 14 || !siret.matches("\\d{14}")) {
            throw new AnnuaireException(
                "SIRET invalide : doit être une chaîne numérique de 14 chiffres.",
                ENTITY_NAME,
                "INVALID_SIRET_FORMAT",
                Status.BAD_REQUEST
            );
        }
        return siret.substring(0, 9);
    }

    @Override
    public Optional<SiretDTO> findLatestActiveSiret(String siret) {
        log.debug("Request to get Siret : {}", siret);
        List<Siret> latestSiret = this.siretRepository.findLatestActiveSiret(siret);

        return latestSiret.isEmpty() ? Optional.empty() : Optional.of(this.siretMapper.toDto(latestSiret.get(0)));
    }
}

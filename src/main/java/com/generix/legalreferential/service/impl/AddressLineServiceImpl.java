package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.*;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.UpdatePatchLigneAnnuaireBody;
import com.generix.legalreferential.service.dto.custom.enumeration.FilterRequestOperator;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisChamp;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireAddressLineRequestFiltresDTO;
import com.generix.legalreferential.service.dto.custom.filter.FilterCodeRoutageRequestDTO;
import com.generix.legalreferential.service.dto.custom.filter.FilterEtablissementRequestDTO;
import com.generix.legalreferential.service.dto.custom.filter.FilterPlateformeRequestDTO;
import com.generix.legalreferential.service.dto.custom.filter.FilterUniteLegaleRequestDTO;
import com.generix.legalreferential.service.dto.custom.filter.RequestTrisDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineAddRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineAddResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineResponse;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireAddressLineMapper;

import java.net.URI;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import org.apache.commons.lang3.ObjectUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.domain.Sort.Order;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityNotFoundException;

/**
 * Service Implementation for managing {@link AddressLine}.
 */
@Service
@Transactional
public class AddressLineServiceImpl implements AddressLineService {

    private final Logger log = LoggerFactory.getLogger(AddressLineServiceImpl.class);
    private static final String DATE_PATTERN = "yyyy-MM-dd";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);

    private final AddressLineRepository addressLineRepository;

    private final AddressLineMapper addressLineMapper;
    private final AnnuaireAddressLineMapper annuaireAddressLineMapper;
    @Autowired
    private PPFService ppfService;

    @Autowired
    private SirenService sirenService;

    @Autowired
    private SiretService siretService;
    @Autowired
    private RoutingCodeService routingCodeService;

    @Autowired
    private PlatformService platformService;


    public AddressLineServiceImpl(
        AddressLineRepository addressLineRepository,
        AddressLineMapper addressLineMapper,
        AnnuaireAddressLineMapper annuaireAddressLineMapper
    ) {
        this.addressLineRepository = addressLineRepository;
        this.addressLineMapper = addressLineMapper;
        this.annuaireAddressLineMapper = annuaireAddressLineMapper;
    }

    @Override
    public AddressLineDTO save(AddressLineDTO addressLineDTO) {
        this.log.debug("Request to save AddressLine : {}", addressLineDTO);
        AddressLine addressLine = this.addressLineMapper.toEntity(addressLineDTO);
        addressLine = this.addressLineRepository.save(addressLine);
        return this.addressLineMapper.toDto(addressLine);
    }

    @Override
    public void deleteAnnuaireAddresseLine(Long idInstance) {
        // Find the line by idInstance
        Optional<AddressLine> annuaireAddressLine = addressLineRepository.findById(idInstance);
        if (!annuaireAddressLine.isPresent()) {
            throw new EntityNotFoundException("Annuaire Adresse Line not found for id-instance: " + idInstance);
        }
        String responseForDeleteFromPPFService = ppfService.deleteAnnuaireAdresseLine(idInstance);

        if(responseForDeleteFromPPFService.equals("deleted")){
        addressLineRepository.deleteById(idInstance);
        }
        else
        {
            throw new EntityNotFoundException("Annuaire Adresse Line not found for id-instance: " + idInstance);

        }
    }


    @Transactional
    @Override
    public AnnuaireAddressLineAddResponse annuaireAddresseLineAdd(
        AnnuaireAdressLineAddRequest annuaireAdressLineAddRequest, List<String> rattachements) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUser =  authentication.getName();

        AnnuaireAddressLineAddResponse annuaireAddressLineAddResponse;
        try {
            annuaireAddressLineAddResponse = ppfService.addAnnuaireAdresseLine(annuaireAdressLineAddRequest, rattachements);
            if (annuaireAddressLineAddResponse != null) {
                AddressLineDTO addressLineDTO = new AddressLineDTO();

                // Set fields based on request and response data
                addressLineDTO.setInstanceID(annuaireAddressLineAddResponse.getIdInstance());
                addressLineDTO.setAddressLineID(annuaireAddressLineAddResponse.getIdentifiantAdressage());
                addressLineDTO.setEffectBeginDate(LocalDate.parse(annuaireAdressLineAddRequest.getPeriodeEffet().getDateDebutEffet(), formatter));
                addressLineDTO.setEffectEndDate(LocalDate.parse(annuaireAdressLineAddRequest.getPeriodeEffet().getDateFinEffet(), formatter));
                addressLineDTO.setAddressSuffix(annuaireAdressLineAddRequest.getInformationAnnuaire().getSuffixeAdressage());
                addressLineDTO.setCreationDate(LocalDate.now());
                addressLineDTO.setCreationBy(currentUser);


                addressLineDTO.setFkAddressLinePlatform(platformService.findByMatricule(
                    annuaireAdressLineAddRequest.getInformationAnnuaire().getMatriculePlateforme()).orElse(null)
                );
                if(rattachements.size()>2) {
                    addressLineDTO.setFkAddressLineRoutingCode(routingCodeService.findByRoutingCodeID(
                        rattachements.get(2)).orElse(null)
                    );
                }
                else if(rattachements.size()>1) {
                    addressLineDTO.setFkAddressLineSiret(siretService.findBySiert(
                        rattachements.get(1)).orElse(null)
                    );
                }
                else {
                    addressLineDTO.setFkAddressLineSiren(
                        sirenService.findBySiern(rattachements.get(0)).orElse(null)
                    );
                }
                addressLineDTO.setLastModificationDate(Instant.now());
                addressLineDTO.setModifiedBy(currentUser);
                save(addressLineDTO);
                return annuaireAddressLineAddResponse;
            }

        } catch (Exception e) {
            // Rollback transaction if an error add local or ppf
            // add the api to delete form ppf ???

            throw new BadRequestAlertException("Unable to create Annuaire Address Line", "AnnuaireAddressLine", "nullResponse");

        }
        throw new BadRequestAlertException("Unable to create Annuaire Address Line", "AnnuaireAddressLine", "nullResponse");
    }

    @Override
    public void validateCreateLigneAnnuaireRequest(List<String> rattachements) {
        if (rattachements == null || rattachements.isEmpty()) {
            throw new BadRequestAlertException("Request body cannot be null or empty", "createLigneAnnuaire", "body");
        }

        String sirenValue = rattachements.get(0);
        SirenDTO siren = sirenService.findBySiern(sirenValue).orElseThrow(() ->
            new BadRequestAlertException("SIREN not found", "createLigneAnnuaire", "siren"));

        if (rattachements.size() > 1) {
            String siretValue = rattachements.get(1);
            SiretDTO siretDTO = siretService.findBySiert(siretValue).orElseThrow(() ->
                new BadRequestAlertException("SIRET not found", "createLigneAnnuaire", "siret"));

            if (!(siren.getInstanceID()==siretDTO.getFkSiretSiren().getInstanceID())) {
                throw new BadRequestAlertException("SIRET is not related to SIREN", "createLigneAnnuaire", "siren");
            }

            if (rattachements.size() > 2) {
                String routingCodeValue = rattachements.get(2);
                Long fkRoutingCodeSiret = routingCodeService.findByRoutingCodeID(routingCodeValue)
                    .orElseThrow(() -> new BadRequestAlertException("Routing Code not found", "createLigneAnnuaire", "routingCode"))
                    .getFkRoutingCodeSiret().getInstanceID();

                if (!(siretDTO.getInstanceID()==fkRoutingCodeSiret)) {
                    throw new BadRequestAlertException("Routing Code is not related to SIRET", "createLigneAnnuaire", "routingCode");
                }
            }
        }
    }


    @Override
    public AddressLineDTO update(AddressLineDTO addressLineDTO) {
        this.log.debug("Request to update AddressLine : {}", addressLineDTO);
        AddressLine addressLine = this.addressLineMapper.toEntity(addressLineDTO);
        addressLine = this.addressLineRepository.save(addressLine);
        return this.addressLineMapper.toDto(addressLine);
    }

    @Override
    public Optional<AddressLineDTO> partialUpdate(AddressLineDTO addressLineDTO) {
        this.log.debug("Request to partially update AddressLine : {}", addressLineDTO);

        return this.addressLineRepository.findById(addressLineDTO.getInstanceID())
            .map(existingAddressLine -> {
                this.addressLineMapper.partialUpdate(existingAddressLine, addressLineDTO);

                return existingAddressLine;
            })
            .map(this.addressLineRepository::save)
            .map(this.addressLineMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AddressLineDTO> findAll(Pageable pageable) {
        this.log.debug("Request to get all AddressLines");
        return this.addressLineRepository.findAll(pageable).map(this.addressLineMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AddressLineDTO> findOne(Long id) {
        this.log.debug("Request to get AddressLine : {}", id);
        return this.addressLineRepository.findById(id).map(this.addressLineMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        this.log.debug("Request to delete AddressLine : {}", id);
        this.addressLineRepository.deleteById(id);
    }

    /**
     * Search by Criteria
     *
     * @param addressLineRequest
     * @return
     */
    @Override
    public AnnuaireAddressLineResponse searchByCriteria(AnnuaireAddressLineRequest addressLineRequest) {
        boolean searchInTableSiren = searchInTableSiren(addressLineRequest);
        boolean searchInTableSiret = searchInTableSiret(addressLineRequest);
        boolean searchInTableRoutingCode = searchInTableRoutingCode(addressLineRequest);
        boolean searchInTablePlatform = searchInTablePlatform(addressLineRequest);
        AnnuaireAddressLineResponse result = new AnnuaireAddressLineResponse();
        if (!searchInTableSiren && !searchInTableSiret && !searchInTableRoutingCode && !searchInTablePlatform) {
            result = getListByOnlyAddressLineFields(result, addressLineRequest);
        } else {
            result = getListByAllFilters(result, addressLineRequest);
        }

        return result;
    }

    @Override
    public Optional<AnnuaireAddressLineDTO> findByIdentifiantAdressage(
        String identifiantAdressage,
        LocalDate dateObservation,
        List<String> champs,
        List<String> inclure
    ) {
        return this.addressLineRepository.findByIdentifiantAdressage(identifiantAdressage, dateObservation)
            .map(this.annuaireAddressLineMapper::addressLineToAnnuaireAddressLineDTO);
    }

    @Override
    public AnnuaireAddressLineDTO getLigneAnnuaireAdresseLineByInstance(Long idInstance, List<String> champs) {
       //     AnnuaireAddressLineDTO annuaireAddressLineDTO = ppfService.getLigneAnnuaireAdresseLineByInstance(idInstance,champs);
         //compare the response of ppf and local

       if (champs != null && !champs.isEmpty()) {
           return this.addressLineRepository.findByInstanceID(idInstance)
               .map(el-> this.annuaireAddressLineMapper.addressLineToAnnuaireAddressLineDTOWithFields(el,champs)).orElseThrow(() -> new EntityNotFoundException("Address line not found"));
        } else {
           return this.addressLineRepository.findByInstanceID(idInstance)
               .map(this.annuaireAddressLineMapper::addressLineToAnnuaireAddressLineDTO).orElseThrow(() -> new EntityNotFoundException("Address line not found"));
        }

    }

    @Override
    public AnnuaireAddressLineAddResponse patchLigneAnnuaireAdresseLine(Long idInstance, UpdatePatchLigneAnnuaireBody updateBody) {
        AnnuaireAddressLineAddResponse annuaireAddressLineUpdateResponse;
        try {
            // Call the patch method from PPF service
            annuaireAddressLineUpdateResponse = ppfService.patchLigneAnnuaireAdresseLine(idInstance, updateBody);

            if (annuaireAddressLineUpdateResponse != null) {
                // Retrieve existing AddressLineDTO by ID or another identifying field
                AddressLineDTO addressLineDTO = addressLineRepository.findByInstanceID(idInstance).map(this.addressLineMapper::toDto)
                    .orElseThrow(() -> new EntityNotFoundException("Address line not found"));

                Map<String, Object> fieldsToUpdate = updateBody.filterNonNullFields(updateBody);

                if (!fieldsToUpdate.isEmpty()) {
                    fieldsToUpdate.forEach((key, value) -> {
                        switch (key) {
                            case "dateFinEffet":
                                addressLineDTO.setEffectEndDate(LocalDate.parse( (String)value,formatter));
                                break;
                            case "dateDebutEffet":
                                addressLineDTO.setEffectBeginDate(LocalDate.parse( (String)value,formatter));
                                break;
                            case "suffixeAdressage":
                                addressLineDTO.setAddressSuffix((String) value);
                                break;
                            case "matriculePlateforme":
                                addressLineDTO.setFkAddressLinePlatform(platformService.findByMatricule((String) value).orElse(null));
                                break;
                            case "identifiantAdressage":
                                addressLineDTO.setAddressLineID((String) value);
                                break;
                            case "siren":
                                addressLineDTO.setFkAddressLineSiren(sirenService.findBySiern((String) value).orElse(null));
                                break;
                            case "siret":
                                addressLineDTO.setFkAddressLineSiret(siretService.findBySiert((String) value).orElse(null));
                                break;
                            case "dateCreation":
                                addressLineDTO.setCreationDate(LocalDate.parse((String) value, formatter));
                                break;
                            case "creePar":
                                addressLineDTO.setCreationBy((String) value);
                                break;
                            case "modifieePar":
                                addressLineDTO.setModifiedBy((String) value);
                                break;
                            case "dateDerniereModification":
                                addressLineDTO.setLastModificationDate(Instant.now());
                                break;
                            // Add other fields here
                            case "identifiantRoutage":
                                addressLineDTO.setFkAddressLineRoutingCode(routingCodeService.findByRoutingCodeID((String) value).orElse(null));
                                break;
                            case "typeIdentifiantRoutage":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setRoutingCodeType((String) value);
                                }
                                break;
                            case "libelleCodeRoutage":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setRoutingCodeLabel((String) value);
                                }
                                break;
                            case "gestionEngagementJuridique":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setLegalEngagementManagement((Boolean) value);
                                }
                                break;
                            case "etatAdministratif":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setAdministrativeStatus((String) value);
                                }
                                break;
                            case "adresseLigneAdresse1":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null && addressLineDTO.getFkAddressLineRoutingCode().getAddressLine1() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setAddressLine1((String) value);
                                }
                                break;
                            case "ligneAdresse2":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null && addressLineDTO.getFkAddressLineRoutingCode().getAddressLine2() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setAddressLine2((String) value);
                                }
                                break;
                            case "ligneAdresse3":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null && addressLineDTO.getFkAddressLineRoutingCode().getAddressLine3() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setAddressLine3((String) value);
                                }
                                break;
                            case "codePostal":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null && addressLineDTO.getFkAddressLineRoutingCode().getAddressPostalCode() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setAddressPostalCode((String) value);
                                }
                                break;
                            case "subDivisionPays":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null && addressLineDTO.getFkAddressLineRoutingCode().getAddressCountrySubdivision() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setAddressCountrySubdivision((String) value);
                                }
                                break;
                            case "localite":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null && addressLineDTO.getFkAddressLineRoutingCode().getAddressCity() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setAddressCity((String) value);
                                }
                                break;
                            case "codePays":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null && addressLineDTO.getFkAddressLineRoutingCode().getAddressCountryCode() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setAddressCountryCode((String) value);
                                }
                                break;
                            case "libellePays":
                                if (addressLineDTO.getFkAddressLineRoutingCode() != null && addressLineDTO.getFkAddressLineRoutingCode().getAddressCountryLabel() != null) {
                                    addressLineDTO.getFkAddressLineRoutingCode().setAddressCountryLabel((String) value);
                                }
                                break;
                            case "typePlateforme":
                                if (addressLineDTO.getFkAddressLinePlatform() != null) {
                                    addressLineDTO.getFkAddressLinePlatform().setPlatformType((PlatformType) value);
                                }
                                break;
                            case "raisonSocialePlateforme":
                                if (addressLineDTO.getFkAddressLinePlatform() != null) {
                                    addressLineDTO.getFkAddressLinePlatform().setPlatformSiren((String) value);
                                }
                                break;
                            case "nomCommercialPlateforme":
                                if (addressLineDTO.getFkAddressLinePlatform() != null) {
                                    addressLineDTO.getFkAddressLinePlatform().setPlatformCommercialName((String) value);
                                }
                                break;
                            case "contactOuUrlPlateforme":
                                if (addressLineDTO.getFkAddressLinePlatform() != null) {
                                    addressLineDTO.getFkAddressLinePlatform().setPlatformContactOrUrl((String) value);
                                }
                                break;
                            case "statutPlateforme":
                                if (addressLineDTO.getFkAddressLinePlatform() != null) {
                                    addressLineDTO.getFkAddressLinePlatform().setPlatformStatus((String) value);
                                }
                                break;
                            case "raisonSociale":
                                if (addressLineDTO.getFkAddressLineSiren() != null) {
                                    addressLineDTO.getFkAddressLineSiren().setSiren((String) value);
                                }
                                break;
                            case "typeEntite":
                                if (addressLineDTO.getFkAddressLineSiren() != null) {
                                    addressLineDTO.getFkAddressLineSiren().setEntityType((TypeEntiteDestinataire) value);
                                }
                                break;
                            case "denomination":
                                if (addressLineDTO.getFkAddressLineSiret() != null) {
                                    addressLineDTO.getFkAddressLineSiret().setDenomination((String) value);
                                }
                                break;
                            case "typeEtablissement":
                                if (addressLineDTO.getFkAddressLineSiret() != null) {
                                    addressLineDTO.getFkAddressLineSiret().setEstablishmentType((EstablishmentType) value);
                                }
                                break;
                            case "diffusible":
                                if (addressLineDTO.getFkAddressLineSiret() != null) {
                                    addressLineDTO.getFkAddressLineSiret().setDiffusible((Boolean) value);
                                }
                                break;
                            case "moa":
                                if (addressLineDTO.getFkAddressLineSiret() != null && addressLineDTO.getFkAddressLineSiret().getb2gMoa() != null) {
                                    addressLineDTO.getFkAddressLineSiret().setb2gMoa((Boolean) value);
                                }
                                break;
                            case "uniquement":
                                if (addressLineDTO.getFkAddressLineSiret() != null && addressLineDTO.getFkAddressLineSiret().getb2gMoaOnly() != null) {
                                    addressLineDTO.getFkAddressLineSiret().setb2gMoaOnly((Boolean) value);
                                }
                                break;
                            case "gestionStatutMiseEnPaiement":
                                if (addressLineDTO.getFkAddressLineSiret() != null && addressLineDTO.getFkAddressLineSiret().getb2gPaymentStatusManagement() != null) {
                                    addressLineDTO.getFkAddressLineSiret().setb2gPaymentStatusManagement((Boolean) value);
                                }
                                break;
                            case "gestionEngagementJuridiqueOuService":
                                if (addressLineDTO.getFkAddressLineSiret() != null && addressLineDTO.getFkAddressLineSiret().getb2gLegalEngagementManagement() != null) {
                                    addressLineDTO.getFkAddressLineSiret().setb2gLegalEngagementManagement((Boolean) value);
                                }
                                break;
                            case "gestionCodeService":
                                if (addressLineDTO.getFkAddressLineSiret() != null && addressLineDTO.getFkAddressLineSiret().getb2gServiceCodeManagement() != null) {
                                    addressLineDTO.getFkAddressLineSiret().setb2gServiceCodeManagement((Boolean) value);
                                }
                                break;
                            default:
                                throw new IllegalArgumentException("Unknown field: " + key);
                        }
                    });

                    save(addressLineDTO);
                    return annuaireAddressLineUpdateResponse;

                }
                else {
                    throw new BadRequestAlertException("No fields to update", "LigneAnnuaire", "noUpdateFields");
                }

            }

        } catch (Exception e) {
            // Rollback logic or handle any error that occurs during the update
            // add the api to delete or rollback changes if necessary in PPF
        }

        throw new BadRequestAlertException("Unable to update Annuaire Address Line", "AnnuaireAddressLine", "nullResponse");
    }

    private AnnuaireAddressLineResponse getListByAllFilters(
        AnnuaireAddressLineResponse result,
        AnnuaireAddressLineRequest addressLineRequest
    ) {
        AnnuaireAddressLineRequestFiltresDTO addressLineRequestFiltresDTO = addressLineRequest.getFiltres();

        Pageable pageable = null;
        int pageNumber = addressLineRequest.getIgnorer().intValue() / addressLineRequest.getLimite().intValue();
        int elementsToRetrieve =
            addressLineRequest.getLimite().intValue() +
            (addressLineRequest.getIgnorer().intValue() % addressLineRequest.getLimite().intValue());
        int elementIndexInPage = addressLineRequest.getIgnorer().intValue() % addressLineRequest.getLimite().intValue();
        if (ObjectUtils.isEmpty(addressLineRequest.getTris())) {
            pageable = PageRequest.of(pageNumber, elementsToRetrieve, Sort.Direction.DESC, getFiledColumnName(RequestTrisChamp.idInstance));
        } else {
            List<Order> orders = elaborateListOrder(addressLineRequest.getTris());
            Sort sort = Sort.by(orders);
            pageable = PageRequest.of(pageNumber, elementsToRetrieve, sort);
        }

        List<Long> idsList =
            this.addressLineRepository.findAllIdsByAllFilters(
                    addressSuffixeEmptyFilter(addressLineRequestFiltresDTO),
                    addressSuffixeOperatorFilter(addressLineRequestFiltresDTO),
                    addressSuffixeValueFilter(addressLineRequestFiltresDTO),
                    platformTypeEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformTypeOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformTypeValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformIdEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformIdOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformIdValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCompanyNameEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCompanyNameOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCompanyNameValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCommercialNameEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCommercialNameOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    platformCommercialNameValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                    codeRoutageLibelleEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageLibelleOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageLibelleValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageIdentEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageIdentOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageIdentValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageAdrEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageAdrOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageAdrValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutagePostCodeEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutagePostCodeOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutagePostCodeValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageLocaliteEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageLocaliteOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageLocaliteValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageCodePaysEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageCodePaysOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    codeRoutageCodePaysValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                    etablissementSiretEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementSiretOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementSiretValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementDenomEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementDenomOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementDenomValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementAdrEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementAdrOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementAdrValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementPostCodeEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementPostCodeOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementPostCodeValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementLocaliteEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementLocaliteOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementLocaliteValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementCodePaysEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementeCodePaysOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    etablissementCodePaysValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                    uniteLegaleSirenEmptyFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    uniteLegaleSirenOperatorFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    uniteLegaleSirenValueFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    uniteLegaleTypeEntiteEmptyFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    uniteLegaleTypeEntiteOperatorFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    uniteLegaleTypeEntiteValueFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                    pageable
                );
        result.setResultats(
            this.addressLineRepository.findAllById(idsList.subList(elementIndexInPage, idsList.size()))
                .stream()
                .map(this.annuaireAddressLineMapper::addressLineToAnnuaireAddressLineDTO)
                .collect(Collectors.toList())
        );

        result.setNombre_total_resultats(getTotalSize(addressLineRequestFiltresDTO));
        return result;
    }

    private String addressSuffixeValueFilter(AnnuaireAddressLineRequestFiltresDTO annuaireAddressLineRequestFiltresDTO) {
        return (
                !addressSuffixeEmptyFilter(annuaireAddressLineRequestFiltresDTO) &&
                FilterRequestOperator.strict.equals(annuaireAddressLineRequestFiltresDTO.getSuffixeAdressage().getOp())
            )
            ? annuaireAddressLineRequestFiltresDTO.getSuffixeAdressage().getValeur()
            : !addressSuffixeEmptyFilter(annuaireAddressLineRequestFiltresDTO)
                ? addPercentForLike(annuaireAddressLineRequestFiltresDTO.getSuffixeAdressage().getValeur())
                : "";
    }

    private boolean addressSuffixeOperatorFilter(AnnuaireAddressLineRequestFiltresDTO annuaireAddressLineRequestFiltresDTO) {
        return (
            !addressSuffixeEmptyFilter(annuaireAddressLineRequestFiltresDTO) &&
            FilterRequestOperator.strict.equals(annuaireAddressLineRequestFiltresDTO.getSuffixeAdressage().getOp())
        );
    }

    private boolean addressSuffixeEmptyFilter(AnnuaireAddressLineRequestFiltresDTO annuaireAddressLineRequestFiltresDTO) {
        return ObjectUtils.isEmpty(annuaireAddressLineRequestFiltresDTO.getSuffixeAdressage());
    }

    private Long getTotalSize(AnnuaireAddressLineRequestFiltresDTO addressLineRequestFiltresDTO) {
        return this.addressLineRepository.findAllIdsByAllFiltersCount(
                addressSuffixeEmptyFilter(addressLineRequestFiltresDTO),
                addressSuffixeOperatorFilter(addressLineRequestFiltresDTO),
                addressSuffixeValueFilter(addressLineRequestFiltresDTO),
                platformTypeEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformTypeOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformTypeValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformIdEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformIdOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformIdValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCompanyNameEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCompanyNameOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCompanyNameValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCommercialNameEmptyFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCommercialNameOperatorFilter(addressLineRequestFiltresDTO.getPlateforme()),
                platformCommercialNameValueFilter(addressLineRequestFiltresDTO.getPlateforme()),
                codeRoutageLibelleEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageLibelleOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageLibelleValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageIdentEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageIdentOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageIdentValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageAdrEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageAdrOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageAdrValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutagePostCodeEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutagePostCodeOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutagePostCodeValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageLocaliteEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageLocaliteOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageLocaliteValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageCodePaysEmptyFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageCodePaysOperatorFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                codeRoutageCodePaysValueFilter(addressLineRequestFiltresDTO.getCodeRoutage()),
                etablissementSiretEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementSiretOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementSiretValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementDenomEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementDenomOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementDenomValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementAdrEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementAdrOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementAdrValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementPostCodeEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementPostCodeOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementPostCodeValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementLocaliteEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementLocaliteOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementLocaliteValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementCodePaysEmptyFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementeCodePaysOperatorFilter(addressLineRequestFiltresDTO.getEtablissement()),
                etablissementCodePaysValueFilter(addressLineRequestFiltresDTO.getEtablissement()),
                uniteLegaleSirenEmptyFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                uniteLegaleSirenOperatorFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                uniteLegaleSirenValueFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                uniteLegaleTypeEntiteEmptyFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                uniteLegaleTypeEntiteOperatorFilter(addressLineRequestFiltresDTO.getUniteLegale()),
                uniteLegaleTypeEntiteValueFilter(addressLineRequestFiltresDTO.getUniteLegale())
            );
    }

    private List<Order> elaborateListOrder(List<RequestTrisDTO> tris) {
        return tris
            .stream()
            .map(el -> new Order(getDirection(el.getOrdre()), getFiledColumnName(el.getChamp())))
            .collect(Collectors.toList());
    }

    private String getFiledColumnName(RequestTrisChamp requestTrisChamp) {
        if (RequestTrisChamp.idInstance.equals(requestTrisChamp)) {
            return "instance_id";
        } else if (RequestTrisChamp.dateDebutEffet.equals(requestTrisChamp)) {
            return "effect_begin_date";
        } else if (RequestTrisChamp.dateFinEffet.equals(requestTrisChamp)) {
            return "effect_end_date";
        } else if (RequestTrisChamp.suffixeAdressage.equals(requestTrisChamp)) {
            return "address_suffix";
        } else if (RequestTrisChamp.identifiantAdressage.equals(requestTrisChamp)) {
            return "address_line_id";
        } else {
            return "instance_id";
        }
    }

    private Direction getDirection(RequestTrisOrdre requestTrisOrdre) {
        return RequestTrisOrdre.ascendant.equals(requestTrisOrdre) ? Direction.ASC : Direction.DESC;
    }

    private String uniteLegaleTypeEntiteValueFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return (
                uniteLegaleTypeEntiteEmptyFilter(filterUniteLegaleRequestDTO) ||
                ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getTypeEntiteSiren())
            )
            ? ""
            : uniteLegaleTypeEntiteOperatorFilter(filterUniteLegaleRequestDTO)
                ? filterUniteLegaleRequestDTO.getTypeEntiteSiren().getValeur()
                : addPercentForLike(filterUniteLegaleRequestDTO.getTypeEntiteSiren().getValeur());
    }

    private boolean uniteLegaleTypeEntiteOperatorFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return (
            !uniteLegaleTypeEntiteEmptyFilter(filterUniteLegaleRequestDTO) &&
            !ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getTypeEntiteSiren()) &&
            FilterRequestOperator.strict.equals(filterUniteLegaleRequestDTO.getTypeEntiteSiren().getOp())
        );
    }

    private boolean uniteLegaleTypeEntiteEmptyFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return ObjectUtils.isEmpty(filterUniteLegaleRequestDTO) || ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getTypeEntiteSiren());
    }

    private String uniteLegaleSirenValueFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return uniteLegaleSirenEmptyFilter(filterUniteLegaleRequestDTO) || ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getSiren())
            ? ""
            : uniteLegaleSirenOperatorFilter(filterUniteLegaleRequestDTO)
                ? filterUniteLegaleRequestDTO.getSiren().getValeur()
                : addPercentForLike(filterUniteLegaleRequestDTO.getSiren().getValeur());
    }

    private boolean uniteLegaleSirenOperatorFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return (
            !uniteLegaleSirenEmptyFilter(filterUniteLegaleRequestDTO) &&
            !ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getSiren()) &&
            FilterRequestOperator.strict.equals(filterUniteLegaleRequestDTO.getSiren().getOp())
        );
    }

    private boolean uniteLegaleSirenEmptyFilter(FilterUniteLegaleRequestDTO filterUniteLegaleRequestDTO) {
        return ObjectUtils.isEmpty(filterUniteLegaleRequestDTO) || ObjectUtils.isEmpty(filterUniteLegaleRequestDTO.getSiren());
    }

    private String etablissementCodePaysValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
                etablissementCodePaysEmptyFilter(filterEtablissementRequestDTO) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret())
            )
            ? ""
            : etablissementeCodePaysOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret().getValeur());
    }

    private boolean etablissementeCodePaysOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementCodePaysEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret().getOp())
        );
    }

    private boolean etablissementCodePaysEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterEtablissementRequestDTO) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePaysSiret())
        );
    }

    private String etablissementLocaliteValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
                etablissementLocaliteEmptyFilter(filterEtablissementRequestDTO) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret())
            )
            ? ""
            : etablissementLocaliteOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret().getValeur());
    }

    private boolean etablissementLocaliteOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementLocaliteEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret().getOp())
        );
    }

    private boolean etablissementLocaliteEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterEtablissementRequestDTO) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLocaliteSiret())
        );
    }

    private String etablissementPostCodeValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
                etablissementPostCodeEmptyFilter(filterEtablissementRequestDTO) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret())
            )
            ? ""
            : etablissementPostCodeOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret().getValeur());
    }

    private boolean etablissementPostCodeOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementPostCodeEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret().getOp())
        );
    }

    private boolean etablissementPostCodeEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterEtablissementRequestDTO) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getCodePostalSiret())
        );
    }

    private String etablissementAdrValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
                etablissementAdrEmptyFilter(filterEtablissementRequestDTO) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret())
            )
            ? ""
            : etablissementAdrOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret().getValeur());
    }

    private boolean etablissementAdrOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementAdrEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret().getOp())
        );
    }

    private boolean etablissementAdrEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterEtablissementRequestDTO) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret()) ||
            ObjectUtils.isEmpty(filterEtablissementRequestDTO.getAdresseSiret().getLignesAdresseSiret())
        );
    }

    private String etablissementDenomValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
                etablissementDenomEmptyFilter(filterEtablissementRequestDTO) ||
                ObjectUtils.isEmpty(filterEtablissementRequestDTO.getDenominationSiret())
            )
            ? ""
            : etablissementDenomOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getDenominationSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getDenominationSiret().getValeur());
    }

    private boolean etablissementDenomOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementDenomEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getDenominationSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getDenominationSiret().getOp())
        );
    }

    private boolean etablissementDenomEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterEtablissementRequestDTO) || ObjectUtils.isEmpty(filterEtablissementRequestDTO.getDenominationSiret())
        );
    }

    private String etablissementSiretValueFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return etablissementSiretEmptyFilter(filterEtablissementRequestDTO) || ObjectUtils.isEmpty(filterEtablissementRequestDTO.getSiret())
            ? ""
            : etablissementSiretOperatorFilter(filterEtablissementRequestDTO)
                ? filterEtablissementRequestDTO.getSiret().getValeur()
                : addPercentForLike(filterEtablissementRequestDTO.getSiret().getValeur());
    }

    private boolean etablissementSiretOperatorFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return (
            !etablissementSiretEmptyFilter(filterEtablissementRequestDTO) &&
            !ObjectUtils.isEmpty(filterEtablissementRequestDTO.getSiret()) &&
            FilterRequestOperator.strict.equals(filterEtablissementRequestDTO.getSiret().getOp())
        );
    }

    private boolean etablissementSiretEmptyFilter(FilterEtablissementRequestDTO filterEtablissementRequestDTO) {
        return ObjectUtils.isEmpty(filterEtablissementRequestDTO) || ObjectUtils.isEmpty(filterEtablissementRequestDTO.getSiret());
    }

    private String codeRoutageCodePaysValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutageCodePaysEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage())
            )
            ? ""
            : codeRoutageCodePaysOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage().getValeur());
    }

    private boolean codeRoutageCodePaysOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutageCodePaysEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage().getOp())
        );
    }

    private boolean codeRoutageCodePaysEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePaysCodeRoutage())
        );
    }

    private String codeRoutageLocaliteValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutageLocaliteEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage())
            )
            ? ""
            : codeRoutageLocaliteOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage().getValeur());
    }

    private boolean codeRoutageLocaliteOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutageLocaliteEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage().getOp())
        );
    }

    private boolean codeRoutageLocaliteEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLocaliteCodeRoutage())
        );
    }

    private String codeRoutagePostCodeValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutagePostCodeEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage())
            )
            ? ""
            : codeRoutagePostCodeOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage().getValeur());
    }

    private boolean codeRoutagePostCodeOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutagePostCodeEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage().getOp())
        );
    }

    private boolean codeRoutagePostCodeEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getCodePostalCodeRoutage())
        );
    }

    private String codeRoutageAdrValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutageAdrEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage())
            )
            ? ""
            : codeRoutageAdrOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage().getValeur());
    }

    private boolean codeRoutageAdrOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutageAdrEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage().getOp())
        );
    }

    private boolean codeRoutageAdrEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage()) ||
            ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getAdresseCodeRoutage().getLignesAdresseCodeRoutage())
        );
    }

    private String codeRoutageIdentValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutageIdentEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getIdentifiantRoutage())
            )
            ? ""
            : codeRoutageIdentOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getIdentifiantRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getIdentifiantRoutage().getValeur());
    }

    private boolean codeRoutageIdentOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutageIdentEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getIdentifiantRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getIdentifiantRoutage().getOp())
        );
    }

    private boolean codeRoutageIdentEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) || ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getIdentifiantRoutage());
    }

    private String codeRoutageLibelleValueFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
                codeRoutageLibelleEmptyFilter(filterCodeRoutageRequestDTO) ||
                ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getLibelleCodeRoutage())
            )
            ? ""
            : codeRoutageLibelleOperatorFilter(filterCodeRoutageRequestDTO)
                ? filterCodeRoutageRequestDTO.getLibelleCodeRoutage().getValeur()
                : addPercentForLike(filterCodeRoutageRequestDTO.getLibelleCodeRoutage().getValeur());
    }

    private boolean codeRoutageLibelleOperatorFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return (
            !codeRoutageLibelleEmptyFilter(filterCodeRoutageRequestDTO) &&
            !ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getLibelleCodeRoutage()) &&
            FilterRequestOperator.strict.equals(filterCodeRoutageRequestDTO.getLibelleCodeRoutage().getOp())
        );
    }

    private boolean codeRoutageLibelleEmptyFilter(FilterCodeRoutageRequestDTO filterCodeRoutageRequestDTO) {
        return ObjectUtils.isEmpty(filterCodeRoutageRequestDTO) || ObjectUtils.isEmpty(filterCodeRoutageRequestDTO.getLibelleCodeRoutage());
    }

    private String platformCommercialNameValueFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
                platformTypeEmptyFilter(filterPlateformeRequestDTO) ||
                ObjectUtils.isEmpty(filterPlateformeRequestDTO.getNomCommercialPlateforme())
            )
            ? ""
            : platformCommercialNameOperatorFilter(filterPlateformeRequestDTO)
                ? filterPlateformeRequestDTO.getNomCommercialPlateforme().getValeur()
                : addPercentForLike(filterPlateformeRequestDTO.getNomCommercialPlateforme().getValeur());
    }

    private boolean platformCommercialNameOperatorFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            !platformTypeEmptyFilter(filterPlateformeRequestDTO) &&
            !ObjectUtils.isEmpty(filterPlateformeRequestDTO.getNomCommercialPlateforme()) &&
            FilterRequestOperator.strict.equals(filterPlateformeRequestDTO.getNomCommercialPlateforme().getOp())
        );
    }

    private boolean platformCommercialNameEmptyFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterPlateformeRequestDTO) || ObjectUtils.isEmpty(filterPlateformeRequestDTO.getNomCommercialPlateforme())
        );
    }

    private String platformCompanyNameValueFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
                platformTypeEmptyFilter(filterPlateformeRequestDTO) ||
                ObjectUtils.isEmpty(filterPlateformeRequestDTO.getRaisonSocialePlateforme())
            )
            ? ""
            : platformCompanyNameOperatorFilter(filterPlateformeRequestDTO)
                ? filterPlateformeRequestDTO.getRaisonSocialePlateforme().getValeur()
                : addPercentForLike(filterPlateformeRequestDTO.getRaisonSocialePlateforme().getValeur());
    }

    private boolean platformCompanyNameOperatorFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            !platformTypeEmptyFilter(filterPlateformeRequestDTO) &&
            !ObjectUtils.isEmpty(filterPlateformeRequestDTO.getRaisonSocialePlateforme()) &&
            FilterRequestOperator.strict.equals(filterPlateformeRequestDTO.getRaisonSocialePlateforme().getOp())
        );
    }

    private boolean platformCompanyNameEmptyFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            ObjectUtils.isEmpty(filterPlateformeRequestDTO) || ObjectUtils.isEmpty(filterPlateformeRequestDTO.getRaisonSocialePlateforme())
        );
    }

    private String platformIdValueFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
                platformTypeEmptyFilter(filterPlateformeRequestDTO) ||
                ObjectUtils.isEmpty(filterPlateformeRequestDTO.getMatriculePlateforme())
            )
            ? ""
            : platformIdOperatorFilter(filterPlateformeRequestDTO)
                ? filterPlateformeRequestDTO.getMatriculePlateforme().getValeur()
                : addPercentForLike(filterPlateformeRequestDTO.getMatriculePlateforme().getValeur());
    }

    private boolean platformIdOperatorFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            !platformTypeEmptyFilter(filterPlateformeRequestDTO) &&
            !ObjectUtils.isEmpty(filterPlateformeRequestDTO.getMatriculePlateforme()) &&
            FilterRequestOperator.strict.equals(filterPlateformeRequestDTO.getMatriculePlateforme().getOp())
        );
    }

    private boolean platformIdEmptyFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return ObjectUtils.isEmpty(filterPlateformeRequestDTO) || ObjectUtils.isEmpty(filterPlateformeRequestDTO.getMatriculePlateforme());
    }

    private String platformTypeValueFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return platformTypeEmptyFilter(filterPlateformeRequestDTO) || ObjectUtils.isEmpty(filterPlateformeRequestDTO.getTypePlateforme())
            ? ""
            : platformTypeOperatorFilter(filterPlateformeRequestDTO)
                ? filterPlateformeRequestDTO.getTypePlateforme().getValeur()
                : addPercentForLike(filterPlateformeRequestDTO.getTypePlateforme().getValeur());
    }

    private boolean platformTypeOperatorFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return (
            !platformTypeEmptyFilter(filterPlateformeRequestDTO) &&
            !ObjectUtils.isEmpty(filterPlateformeRequestDTO.getTypePlateforme()) &&
            FilterRequestOperator.strict.equals(filterPlateformeRequestDTO.getTypePlateforme().getOp())
        );
    }

    private boolean platformTypeEmptyFilter(FilterPlateformeRequestDTO filterPlateformeRequestDTO) {
        return ObjectUtils.isEmpty(filterPlateformeRequestDTO) || ObjectUtils.isEmpty(filterPlateformeRequestDTO.getTypePlateforme());
    }

    private AnnuaireAddressLineResponse getListByOnlyAddressLineFields(
        AnnuaireAddressLineResponse result,
        AnnuaireAddressLineRequest addressLineRequest
    ) {
        AnnuaireAddressLineRequestFiltresDTO addressLineRequestFiltresDTO = addressLineRequest.getFiltres();

        result.setResultats(
            this.addressLineRepository.findAllById(
                    this.addressLineRepository.findAllIdByJustFields(
                            ObjectUtils.isEmpty(addressLineRequestFiltresDTO.getSuffixeAdressage()),
                            FilterRequestOperator.strict.equals(addressLineRequestFiltresDTO.getSuffixeAdressage().getOp()),
                            FilterRequestOperator.strict.equals(addressLineRequestFiltresDTO.getSuffixeAdressage().getOp())
                                ? addressLineRequestFiltresDTO.getSuffixeAdressage().getValeur()
                                : addPercentForLike(addressLineRequestFiltresDTO.getSuffixeAdressage().getValeur()),
                            addressLineRequest.getLimite(),
                            addressLineRequest.getIgnorer()
                        )
                )
                .stream()
                .map(this.annuaireAddressLineMapper::addressLineToAnnuaireAddressLineDTO)
                .collect(Collectors.toList())
        );
        Long total =
            this.addressLineRepository.findAllIdByJustFieldsCount(
                    ObjectUtils.isEmpty(addressLineRequestFiltresDTO.getSuffixeAdressage()),
                    FilterRequestOperator.strict.equals(addressLineRequestFiltresDTO.getSuffixeAdressage().getOp()),
                    FilterRequestOperator.strict.equals(addressLineRequestFiltresDTO.getSuffixeAdressage().getOp())
                        ? addressLineRequestFiltresDTO.getSuffixeAdressage().getValeur()
                        : addPercentForLike(addressLineRequestFiltresDTO.getSuffixeAdressage().getValeur())
                );
        result.setNombre_total_resultats(total != null ? total : 0);
        return result;
    }

    private boolean searchInTablePlatform(AnnuaireAddressLineRequest addressLineRequest) {
        return (
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres()) &&
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getPlateforme()) &&
            (
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getPlateforme().getTypePlateforme()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getPlateforme().getMatriculePlateforme()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getPlateforme().getRaisonSocialePlateforme()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getPlateforme().getNomCommercialPlateforme())
            )
        );
    }

    private boolean searchInTableRoutingCode(AnnuaireAddressLineRequest addressLineRequest) {
        return (
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres()) &&
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getCodeRoutage()) &&
            (
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getCodeRoutage().getLibelleCodeRoutage()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getCodeRoutage().getIdentifiantRoutage()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getCodeRoutage().getAdresseCodeRoutage()) &&
                (
                    !ObjectUtils.isEmpty(
                        addressLineRequest.getFiltres().getCodeRoutage().getAdresseCodeRoutage().getLignesAdresseCodeRoutage()
                    ) ||
                    !ObjectUtils.isEmpty(
                        addressLineRequest.getFiltres().getCodeRoutage().getAdresseCodeRoutage().getCodePostalCodeRoutage()
                    ) ||
                    !ObjectUtils.isEmpty(
                        addressLineRequest.getFiltres().getCodeRoutage().getAdresseCodeRoutage().getLocaliteCodeRoutage()
                    ) ||
                    !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getCodeRoutage().getAdresseCodeRoutage().getCodePaysCodeRoutage())
                )
            )
        );
    }

    private boolean searchInTableSiret(AnnuaireAddressLineRequest addressLineRequest) {
        return (
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres()) &&
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement()) &&
            (
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getSiret()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getDenominationSiret()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getAdresseSiret()) &&
                (
                    !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getAdresseSiret().getLignesAdresseSiret()) ||
                    !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getAdresseSiret().getCodePaysSiret()) ||
                    !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getAdresseSiret().getLocaliteSiret()) ||
                    !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getEtablissement().getAdresseSiret().getCodePaysSiret())
                )
            )
        );
    }

    private boolean searchInTableSiren(AnnuaireAddressLineRequest addressLineRequest) {
        return (
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres()) &&
            !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getUniteLegale()) &&
            (
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getUniteLegale().getSiren()) ||
                !ObjectUtils.isEmpty(addressLineRequest.getFiltres().getUniteLegale().getTypeEntiteSiren())
            )
        );
    }

    private String addPercentForLike(String value) {
        if (ObjectUtils.isEmpty(value)) {
            return value;
        } else {
            return "%" + value + "%";
        }
    }
}

package com.generix.legalreferential.web.rest.annuairepublic.v2.impl;

import static com.generix.legalreferential.shared.Constants.DEFAULT_IGNORER;
import static com.generix.legalreferential.shared.Constants.DEFAULT_LIMITE;
import static org.springframework.http.HttpHeaders.CONTENT_LANGUAGE;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.request.*;
import com.generix.legalreferential.dtov2.response.*;
import com.generix.legalreferential.dtov2.search.SearchLigneAnnuaire;
import com.generix.legalreferential.servicev2.IAddressLineServiceV2;
import com.generix.legalreferential.web.rest.annuairepublic.v2.LigneAnnuaireApi;
import java.time.LocalDate;
import java.util.*;
import org.slf4j.*;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LigneAnnuaireController implements LigneAnnuaireApi {

    private final IAddressLineServiceV2 addressLineServiceV2;
    private final Logger log = LoggerFactory.getLogger(LigneAnnuaireController.class);

    public LigneAnnuaireController(IAddressLineServiceV2 addressLineServiceV2) {
        this.addressLineServiceV2 = addressLineServiceV2;
    }

    @PreAuthorize("hasAnyAuthority('LEGALREF_READ_GRANTED', 'LEGALREF_READ_RESTRICTED')")
    @Override
    public ResponseEntity<InlineResponse200> getLigneAnnuaireByCode(
        String identifiantAdressage,
        String acceptLanguage,
        LocalDate dateObservation,
        List<AddressLineInclureFields> inclure,
        List<ChampLigneAnnuaire> champs
    ) {
        InlineResponse200 response = addressLineServiceV2.findLigneAnnuaireByIdentifiantAdressage(
            identifiantAdressage,
            dateObservation,
            champs,
            inclure
        );
        return ResponseEntity.ok().header(CONTENT_LANGUAGE, acceptLanguage).body(response);
    }

    @PreAuthorize("hasAnyAuthority('LEGALREF_DELETE_GRANTED', 'LEGALREF_READ_RESTRICTED')")
    @Override
    public ResponseEntity<Void> deleteLigneAnnuaireByIdInstance(
        Integer idInstance,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        requestId = UUID.fromString(RequestIdAspect.getRequestId());
        log.debug("REST request to delete Address Line with requestId {}: and instanceId :{}", requestId, idInstance);
        addressLineServiceV2.deleteAnnuaireAddresseLine(idInstance, requestId, acceptLanguage, ppFRattachements);
        log.info("Annuaire address line deleted successfully.");
        return ResponseEntity.noContent().header(CONTENT_LANGUAGE, acceptLanguage).build();
    }

    @PreAuthorize("hasAnyAuthority('LEGALREF_READ_GRANTED' , 'LEGALREF_READ_RESTRICTED')")
    @Override
    public ResponseEntity<LigneAnnuairePayloadHisto> getLigneAnnuaireByIdInstance(
        Integer idInstance,
        UUID requestId,
        String acceptLanguage,
        List<ChampLigneAnnuaire> champs
    ) {
        LigneAnnuairePayloadHisto response = addressLineServiceV2.findLigneAnnuaireByInstanceId(
            idInstance,
            requestId,
            acceptLanguage,
            champs
        );
        return ResponseEntity.ok().header(CONTENT_LANGUAGE, acceptLanguage).body(response);
    }

    @PreAuthorize("hasAnyAuthority('LEGALREF_UPDATE_GRANTED' ,'LEGALREF_UPDATE_RESTRICTED')")
    @Override
    public ResponseEntity<LigneAnnuairePost201Response> patchLigneAnnuaireByIdInstance(
        Integer idInstance,
        UpdatePatchLigneAnnuaireBody updatePatchLigneAnnuaireBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        LigneAnnuairePost201Response response = addressLineServiceV2.patchAnnuaireAdresseLine(
            idInstance,
            updatePatchLigneAnnuaireBody,
            requestId,
            acceptLanguage,
            ppFRattachements
        );
        return ResponseEntity.ok().header(CONTENT_LANGUAGE, acceptLanguage).body(response);
    }

    @PreAuthorize("hasAnyAuthority('LEGALREF_CREATE_GRANTED')")
    @Override
    public ResponseEntity<LigneAnnuairePost201Response> createLigneAnnuaire(
        CreateLigneAnnuaireBody createLigneAnnuaireBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        requestId = UUID.fromString(RequestIdAspect.getRequestId());
        log.debug("REST request to create new Address Line with requestId {}", requestId);

        addressLineServiceV2.validateRequestForAdresseLine(
            createLigneAnnuaireBody.getInformationAdressage().getSiren(),
            createLigneAnnuaireBody.getInformationAdressage().getSiret(),
            createLigneAnnuaireBody.getInformationAdressage().getIdentifiantRoutage(),
            createLigneAnnuaireBody.getInformationAdressage().getMatriculePlateforme(),
            createLigneAnnuaireBody.getInformationAdressage().getSuffixeAdressage(),
            createLigneAnnuaireBody.getPeriodeEffet().getDateDebutEffet().toString(),
            createLigneAnnuaireBody.getPeriodeEffet().getDateFinEffet().isPresent()
                ? createLigneAnnuaireBody.getPeriodeEffet().getDateFinEffet().get().toString()
                : null,
            Boolean.TRUE,
            Boolean.FALSE
        );

        LigneAnnuairePost201Response response = addressLineServiceV2.CreateligneAnnuaire(
            createLigneAnnuaireBody,
            requestId,
            acceptLanguage,
            ppFRattachements
        );
        return ResponseEntity.ok().header(CONTENT_LANGUAGE, acceptLanguage).body(response);
    }

    @PreAuthorize("hasAnyAuthority('LEGALREF_UPDATE_GRANTED'  ,'LEGALREF_UPDATE_RESTRICTED')")
    @Override
    public ResponseEntity<LigneAnnuairePost201Response> putLigneAnnuaireByIdInstance(
        Integer idInstance,
        UpdatePutLigneAnnuaireBody updatePutLigneAnnuaireBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        LigneAnnuairePost201Response response = addressLineServiceV2.PutligneAnnuaireByIdInstanceid(
            idInstance,
            updatePutLigneAnnuaireBody,
            requestId,
            acceptLanguage,
            ppFRattachements
        );
        return ResponseEntity.ok().header(CONTENT_LANGUAGE, acceptLanguage).body(response);
    }

    @Override
    public ResponseEntity<LigneAnnuaireRecherchePost200Response> searchLigneAnnuaire(
        String acceptLanguage,
        SearchLigneAnnuaire searchLigneAnnuaire
    ) {
        if (searchLigneAnnuaire.getLimite() == null) {
            searchLigneAnnuaire.setLimite(DEFAULT_LIMITE);
        }

        if (searchLigneAnnuaire.getIgnorer() == null) {
            searchLigneAnnuaire.setIgnorer(DEFAULT_IGNORER);
        }

        LigneAnnuaireRecherchePost200Response response = addressLineServiceV2.searchLigneAnnuaire(acceptLanguage, searchLigneAnnuaire);

        if (response.getNombreTotalResultats() == 0) {
            return responseWithLanguage(acceptLanguage, HttpStatus.NO_CONTENT).build();
        } else if ((searchLigneAnnuaire.getIgnorer() + searchLigneAnnuaire.getLimite()) < response.getNombreTotalResultats()) {
            return responseWithLanguage(acceptLanguage, HttpStatus.PARTIAL_CONTENT).body(response);
        } else {
            return responseWithLanguage(acceptLanguage, HttpStatus.OK).body(response);
        }
    }

    private ResponseEntity.BodyBuilder responseWithLanguage(String language, HttpStatus status) {
        return ResponseEntity.status(status).header(HttpHeaders.CONTENT_LANGUAGE, language != null ? language : "fr");
    }
}

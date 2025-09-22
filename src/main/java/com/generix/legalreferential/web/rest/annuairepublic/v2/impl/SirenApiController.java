package com.generix.legalreferential.web.rest.annuairepublic.v2.impl;

import com.generix.legalreferential.dtov2.annuaire.UniteLegalePayloadHisto;
import com.generix.legalreferential.dtov2.enumeration.ChampSiren;
import com.generix.legalreferential.dtov2.search.*;
import com.generix.legalreferential.servicev2.ISirenServiceV2;
import com.generix.legalreferential.web.rest.AnnuaireResponseUtil;
import com.generix.legalreferential.web.rest.annuairepublic.v2.SirenApi;
import java.util.*;
import org.slf4j.*;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SirenApiController implements SirenApi {

    private final Logger log = LoggerFactory.getLogger(SirenApiController.class);
    private final ISirenServiceV2 sirenService;

    public SirenApiController(ISirenServiceV2 sirenService) {
        this.sirenService = sirenService;
    }

    /**
     * POST /siren/recherche : Rechercher un siren (unité légale) Recherche multi-critères
     * d’entreprises.
     *
     * @param acceptLanguage Indique la langue dans laquelle la ressource est demandée. (optional,
     *                       default to fr)
     * @param searchSiren    (optional)
     * @return Retourne une entreprise ou plusieurs. (status code 200) or Requête traitée avec succès
     * mais pas d&#39;information à renvoyer. (status code 204) or Requête traitée sans erreur, mais
     * dont le volume d’information renvoyée a été réduit. (status code 206) or Mauvaise requête. La
     * requête est invalide ou ne peut aboutir. (status code 400) or Non autorisé. La requête
     * nécessite l&#39;authentification de l&#39;utilisateur. (status code 401) or Non autorisé. Le
     * serveur a compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code
     * 403) or Non trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404) or
     * Délai de la requête dépassé. (status code 408) or Erreur de validation des données. (status
     * code 422) or Le client a émis trop d&#39;appels dans un délai donné. (status code 429) or
     * Erreur interne du serveur. (status code 500) or Non implémenté. (status code 501) or Service
     * indisponible. (status code 503) or Une erreur est survenue - Voir le code de statut et la
     * réponse json pour plus d’information. (status code 200)
     */
    @PreAuthorize("hasAnyAuthority('LEGALREF_CUSTOMER', 'LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
    @Override
    public ResponseEntity<SirenRecherchePost200Response> sirenRecherchePost(String acceptLanguage, SearchSiren searchSiren) {
        log.debug("REST request to search SIREN with acceptLanguage: {} and search criteria: {}", acceptLanguage, searchSiren);

        SirenRecherchePost200Response response = this.sirenService.searchByCriteria(searchSiren);

        int limite = searchSiren.getLimite() != null ? searchSiren.getLimite() : Integer.MAX_VALUE;
        int offset = searchSiren.getIgnorer() != null ? searchSiren.getIgnorer() : 0;

        if (response.getNombreTotalResultats() == 0) {
            return responseWithLanguage(acceptLanguage, HttpStatus.NO_CONTENT).build();
        } else if ((offset + limite) < response.getNombreTotalResultats()) {
            return responseWithLanguage(acceptLanguage, HttpStatus.PARTIAL_CONTENT).body(response);
        } else {
            return responseWithLanguage(acceptLanguage, HttpStatus.OK).body(response);
        }
    }

    /**
     * GET /siren/code-insee:{siren} : Consulter un siren (unité légale) par SIREN Retourne le détail
     * d’une entreprise (unité légale) identifiée par le SIREN passé en paramètre.
     *
     * @param siren           Correspond au numéro SIREN d’une unité légale. (required)
     * @param acceptLanguage  Indique la langue dans laquelle la ressource est demandée. (optional,
     *                        default to fr)
     * @param dateObservation Lorsque la date d&#39;observation est indiquée, ce sont les informations
     *                        en vigueur à cette date qui sont retournées. Lorsque qu&#39;elle ne
     *                        l&#39;est pas, ce sont les informations en vigueur à la date courante.
     *                        (optional)
     * @param champs          Champs de la ressource Siren. (optional)
     * @return Retourne une entreprise. (status code 200) or Mauvaise requête. La requête est invalide
     * ou ne peut aboutir. (status code 400) or Non autorisé. La requête nécessite
     * l&#39;authentification de l&#39;utilisateur. (status code 401) or Non autorisé. Le serveur a
     * compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code 403) or
     * Non trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404) or Délai de la
     * requête dépassé. (status code 408) or Erreur de validation des données. (status code 422) or Le
     * client a émis trop d&#39;appels dans un délai donné. (status code 429) or Erreur interne du
     * serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible.
     * (status code 503) or Une erreur est survenue - Voir le code de statut et la réponse json pour
     * plus d’information. (status code 200)
     */
    @PreAuthorize("hasAnyAuthority('LEGALREF_CUSTOMER', 'LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
    @Override
    public ResponseEntity<UniteLegalePayloadHisto> sirenCodeInseesirenGet(
        String siren,
        String acceptLanguage,
        Date dateObservation,
        List<ChampSiren> champs
    ) {
        if (dateObservation == null) {
            dateObservation = new Date();
        }
        this.log.debug(
                "REST request to retrieve Siren by siren: {} with acceptLanguage: {} , dateObservation: {},",
                siren,
                acceptLanguage,
                dateObservation
            );
        Optional<UniteLegalePayloadHisto> sirenDTO = this.sirenService.findByCodeInseeAndEnvigueur(siren, dateObservation, champs);
        return AnnuaireResponseUtil.wrapOrNotFound(sirenDTO, acceptLanguage);
    }

    /**
     * GET /siren/id-instance:{id-instance} : Consulter un siren (unité légale) par id-instance
     * Retourne le détail d’une entreprise (unité légale) identifiée par l&#39;id-instance passé en
     * paramètre.
     *
     * @param idInstance     Correspond a l&#39;id instance d’une unité légale. (required)
     * @param acceptLanguage Indique la langue dans laquelle la ressource est demandée. (optional,
     *                       default to fr)
     * @param champs         Champs de la ressource Siren. (optional)
     * @return Retourne un code routage. (status code 200) or Mauvaise requête. La requête est
     * invalide ou ne peut aboutir. (status code 400) or Non autorisé. La requête nécessite
     * l&#39;authentification de l&#39;utilisateur. (status code 401) or Non autorisé. Le serveur a
     * compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code 403) or
     * Non trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404) or Délai de la
     * requête dépassé. (status code 408) or Erreur de validation des données. (status code 422) or Le
     * client a émis trop d&#39;appels dans un délai donné. (status code 429) or Erreur interne du
     * serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible.
     * (status code 503) or Une erreur est survenue - Voir le code de statut et la réponse json pour
     * plus d’information. (status code 200)
     */
    @PreAuthorize("hasAnyAuthority('LEGALREF_CUSTOMER', 'LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
    @Override
    public ResponseEntity<UniteLegalePayloadHisto> sirenIdInstanceidInstanceGet(
        Integer idInstance,
        String acceptLanguage,
        List<ChampSiren> champs
    ) {
        this.log.debug(
                "REST request to retrieve Siren by id-instance: {} with acceptLanguage: {} , champs: [{}]",
                idInstance,
                acceptLanguage,
                champs
            );
        Optional<UniteLegalePayloadHisto> sirenDTO = this.sirenService.findByIdInstance(idInstance, champs);
        return AnnuaireResponseUtil.wrapOrNotFound(sirenDTO, acceptLanguage);
    }

    private ResponseEntity.BodyBuilder responseWithLanguage(String language, HttpStatus status) {
        return ResponseEntity.status(status).header(HttpHeaders.CONTENT_LANGUAGE, language != null ? language : "fr");
    }
}

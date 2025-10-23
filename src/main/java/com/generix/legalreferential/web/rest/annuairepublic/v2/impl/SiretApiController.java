package com.generix.legalreferential.web.rest.annuairepublic.v2.impl;

import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.ChampSiret;
import com.generix.legalreferential.dtov2.response.SiretRecherchePost200Response;
import com.generix.legalreferential.dtov2.search.SearchSiret;
import com.generix.legalreferential.service.dto.custom.enumeration.SirenInclureInSiret;
import com.generix.legalreferential.servicev2.ISiretServiceV2;
import com.generix.legalreferential.web.rest.AnnuaireResponseUtil;
import com.generix.legalreferential.web.rest.annuairepublic.v2.SiretApi;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import java.util.*;
import java.util.stream.Collectors;
import org.slf4j.*;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SiretApiController implements SiretApi {

    private final Logger log = LoggerFactory.getLogger(SiretApiController.class);
    private final ISiretServiceV2 siretService;

    public SiretApiController(ISiretServiceV2 siretService) {
        this.siretService = siretService;
    }

    /**
     * GET /siret/id-instance:{id-instance} : Consulter un siret (établissement) par id-instance
     * Retourne le détail d’une entreprise selon un id-instance.
     *
     * @param idInstance     Correspond a l'id instance d’une unité légale. (required)
     * @param acceptLanguage Indique la langue dans laquelle la ressource est demandée. (optional,
     *                       default to fr)
     * @param champs         Champs de la ressource Siret. (optional)
     * @return Retourne un code routage. (status code 200) or Mauvaise requête. La requête est
     * invalide ou ne peut aboutir. (status code 400) or Non autorisé. La requête nécessite
     * l'authentification de l'utilisateur. (status code 401) or Non autorisé. Le serveur a
     * compris la requête mais la refuse ou l'accès n'est pas autorisé. (status code 403) or
     * Non trouvée. Il n'y a pas de ressource à l'URI donnée. (status code 404) or Délai de la
     * requête dépassé. (status code 408) or Erreur de validation des données. (status code 422) or Le
     * client a émis trop d'appels dans un délai donné. (status code 429) or Erreur interne du
     * serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible.
     * (status code 503) or Une erreur est survenue - Voir le code de statut et la réponse json pour
     * plus d’information. (status code 200)
     */
    @Override
    @PreAuthorize("hasAnyAuthority('LEGALREF_CUSTOMER', 'LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
    public ResponseEntity<EtablissementPayloadHisto> siretIdInstanceidInstanceGet(
        Integer idInstance,
        String acceptLanguage,
        List<ChampSiret> champs
    ) {
        this.log.debug(
                "REST request to retrieve Siret by instanceID: {} with acceptLanguage: {}, champs: [{}]",
                idInstance,
                acceptLanguage,
                champs
            );

        Optional<EtablissementPayloadHisto> siretDTO = this.siretService.findByIdInstance(idInstance, champs);
        return AnnuaireResponseUtil.wrapOrNotFound(siretDTO, acceptLanguage);
    }

    /**
     * GET /siret/code-insee:{siret} : Consulter un siret (établissement) par SIRET Retourne le détail
     * d’un établissement selon un SIRET.
     *
     * @param siret           Correspond au numéro SIRET d’un établissement. (required)
     * @param acceptLanguage  Indique la langue dans laquelle la ressource est demandée. (optional,
     *                        default to fr)
     * @param dateObservation Lorsque la date d'observation est indiquée, ce sont les informations
     *                        en vigueur à cette date qui sont retournées. Lorsque qu'elle ne
     *                        l'est pas, ce sont les informations en vigueur à la date courante.
     *                        (optional)
     * @param champs          Champs de la ressource Siret. (optional)
     * @param inclure         Relations à inclure dans la réponse. (optional)
     * @return Retourne un établissement. (status code 200) or Mauvaise requête. La requête est
     * invalide ou ne peut aboutir. (status code 400) or Non autorisé. La requête nécessite
     * l'authentification de l'utilisateur. (status code 401) or Non autorisé. Le serveur a
     * compris la requête mais la refuse ou l'accès n'est pas autorisé. (status code 403) or
     * Non trouvée. Il n'y a pas de ressource à l'URI donnée. (status code 404) or Délai de la
     * requête dépassé. (status code 408) or Erreur de validation des données. (status code 422) or Le
     * client a émis trop d'appels dans un délai donné. (status code 429) or Erreur interne du
     * serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible.
     * (status code 503) or Une erreur est survenue - Voir le code de statut et la réponse json pour
     * plus d’information. (status code 200)
     */
    @PreAuthorize("hasAnyAuthority('LEGALREF_CUSTOMER', 'LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
    @Override
    public ResponseEntity<EtablissementPayloadHistoUle> siretCodeInseesiretGet(
        String siret,
        String acceptLanguage,
        Date dateObservation,
        List<ChampSiret> champs,
        List<String> inclure
    ) {
        if (dateObservation == null) {
            dateObservation = new Date();
        }
        this.log.debug(
                "REST request to retrieve SIRET details with siret {}, acceptLanguage: {},dateObservation: {},champs: [{}],inclure: [{}]",
                siret,
                acceptLanguage,
                dateObservation,
                champs,
                inclure
            );
        if (inclure != null && !inclure.isEmpty()) {
            List<String> listAllFields = Arrays.stream(SirenInclureInSiret.values()).map(Enum::toString).collect(Collectors.toList());
            if (!inclure.stream().filter(el -> !el.isEmpty() && !listAllFields.contains(el)).collect(Collectors.toList()).isEmpty()) {
                throw new BadRequestAlertException("One or More Champs is not defined", "Siret", "inclure");
            }
        }

        Optional<EtablissementPayloadHistoUle> siretDTO =
            this.siretService.findByCodeInseeAndEnvigueur(siret, dateObservation, champs, inclure);
        return AnnuaireResponseUtil.wrapOrNotFound(siretDTO, acceptLanguage);
    }

    /**
     * POST /siret/recherche : Rechercher un siret (établissement) Recherche multi-critères
     * d’établissements.
     *
     * @param acceptLanguage Indique la langue dans laquelle la ressource est demandée. (optional,
     *                       default to fr)
     * @param searchSiret    (optional)
     * @return Retourne un établissement tel que celui-ci est défini à une date d'observation
     * donnée ou tel qu'il est défini à la date courante si la date la date d'observation
     * n'est pas précisée. (status code 200) or Requête traitée avec succès mais pas
     * d'information à renvoyer. (status code 204) or Requête traitée sans erreur, mais dont le
     * volume d’information renvoyée a été réduit. (status code 206) or Mauvaise requête. La requête
     * est invalide ou ne peut aboutir. (status code 400) or Non autorisé. La requête nécessite
     * l'authentification de l'utilisateur. (status code 401) or Non autorisé. Le serveur a
     * compris la requête mais la refuse ou l'accès n'est pas autorisé. (status code 403) or
     * Non trouvée. Il n'y a pas de ressource à l'URI donnée. (status code 404) or Délai de la
     * requête dépassé. (status code 408) or Erreur de validation des données. (status code 422) or Le
     * client a émis trop d'appels dans un délai donné. (status code 429) or Erreur interne du
     * serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible.
     * (status code 503) or Une erreur est survenue - Voir le code de statut et la réponse json pour
     * plus d’information. (status code 200)
     */
    @Override
    public ResponseEntity<SiretRecherchePost200Response> siretRecherchePost(String acceptLanguage, SearchSiret searchSiret) {
        log.debug("REST request to search SIRET with acceptLanguage {}: search criteria {}", acceptLanguage, searchSiret);
        SiretRecherchePost200Response response = siretService.searchByCriteria(searchSiret);

        int total = response.getNombreTotalResultats();
        int offset = Optional.ofNullable(searchSiret.getIgnorer()).orElse(0);
        int limit = Optional.ofNullable(searchSiret.getLimite()).orElse(Integer.MAX_VALUE);

        HttpStatus status = (offset + limit < total) ? HttpStatus.PARTIAL_CONTENT : HttpStatus.OK;
        if (total == 0) {
            return responseWithLanguage(acceptLanguage, HttpStatus.NO_CONTENT).build();
        }
        return responseWithLanguage(acceptLanguage, status).body(response);
    }

    private ResponseEntity.BodyBuilder responseWithLanguage(String language, HttpStatus status) {
        return ResponseEntity.status(status).header(HttpHeaders.CONTENT_LANGUAGE, language != null ? language : "fr");
    }
}

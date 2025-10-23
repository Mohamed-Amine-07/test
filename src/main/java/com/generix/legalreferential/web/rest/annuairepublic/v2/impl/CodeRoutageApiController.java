package com.generix.legalreferential.web.rest.annuairepublic.v2.impl;

import static com.generix.legalreferential.shared.Constants.DEFAULT_LIMITE;
import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE;

import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.ChampCodeRoutage;
import com.generix.legalreferential.dtov2.request.*;
import com.generix.legalreferential.dtov2.response.*;
import com.generix.legalreferential.dtov2.search.SearchCodeRoutage;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.IRoutingCodeServiceV2;
import com.generix.legalreferential.web.rest.annuairepublic.v2.CodeRoutageApi;
import java.util.*;
import org.slf4j.*;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;
import org.zalando.problem.Status;

@RestController
public class CodeRoutageApiController implements CodeRoutageApi {

    private static final String ENTITY_NAME = "routingCode";
    private final Logger log = LoggerFactory.getLogger(CodeRoutageApiController.class);
    private final IRoutingCodeServiceV2 routingCodeService;

    public CodeRoutageApiController(IRoutingCodeServiceV2 routingCodeService) {
        this.routingCodeService = routingCodeService;
    }

    /**
     * GET /code-routage/id-instance:{id-instance} : Consulter un code routage par id-instance
     * Récupérer les données du Code Routage correspondante à l’id Instance.
     *
     * @param idInstance     Correspond a l&#39;id instance d’une unité légale. (required)
     * @param requestId      Header parameter used to correlate logs from several components
     *                       (optional)
     * @param acceptLanguage Indique la langue dans laquelle la ressource est demandée. (optional,
     *                       default to fr)
     * @param champs         Champs de la ressource code-routage. (optional)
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
    public ResponseEntity<CodeRoutagePayloadHisto> codeRoutageIdInstanceidInstanceGet(
        Integer idInstance,
        UUID requestId,
        String acceptLanguage,
        List<ChampCodeRoutage> champs
    ) {
        log.debug("REST request to search Routing code with requestId {}: and InstanceID : {}", requestId, idInstance);
        CodeRoutagePayloadHisto codeRoutagePayloadHisto = routingCodeService.getCodeRoutageByIdInstance(idInstance, champs);

        if (codeRoutagePayloadHisto == null) {
            return responseWithLanguage(acceptLanguage, HttpStatus.NOT_FOUND).build();
        }

        return responseWithLanguage(acceptLanguage, HttpStatus.OK).body(codeRoutagePayloadHisto);
    }

    /**
     * PATCH /code-routage/id-instance:{id-instance} : Modifier un code-routage pour une établissement
     * Modifier un code routage privée.
     *
     * @param idInstance                 Correspond a l&#39;id instance d’une unité légale.
     *                                   (required)
     * @param updatePatchCodeRoutageBody (required)
     * @param requestId                  Header parameter used to correlate logs from several
     *                                   components (optional)
     * @param acceptLanguage             Indique la langue dans laquelle la ressource est demandée.
     *                                   (optional, default to fr)
     * @param ppFRattachements           Indique les rattachements actifs de l&#39;utilisateur au
     *                                   format SIREN/SIRET/Service. Seul le SIREN est obligatoire.
     *                                   (optional)
     * @return Succès de la demande. (status code 200) or Requête traitée sans erreur, mais dont le
     * volume d’information renvoyée a été réduit. (status code 206) or Mauvaise requête. La requête
     * est invalide ou ne peut aboutir. (status code 400) or Non autorisé. La requête nécessite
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
    public ResponseEntity<CodeRoutagePost201Response> codeRoutageIdInstanceidInstancePatch(
        Integer idInstance,
        UpdatePatchCodeRoutageBody updatePatchCodeRoutageBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        log.debug(
            "REST request to update routing code: with requestId {},  instanceId : {} and updated Routing Code : {}",
            requestId,
            idInstance,
            updatePatchCodeRoutageBody
        );

        CodeRoutagePost201Response patchCodeRoutage = routingCodeService.patchCodeRoutage(
            acceptLanguage,
            idInstance,
            updatePatchCodeRoutageBody,
            ppFRattachements
        );

        return responseWithLanguage(acceptLanguage, HttpStatus.OK).body(patchCodeRoutage);
    }

    /**
     * PUT /code-routage/id-instance:{id-instance} : Modifier un code-routage pour une établissement.
     * Modifier un code routage privée.
     *
     * @param idInstance               Correspond a l&#39;id instance d’une unité légale. (required)
     * @param updatePutCodeRoutageBody (required)
     * @param requestId                Header parameter used to correlate logs from several components
     *                                 (optional)
     * @param acceptLanguage           Indique la langue dans laquelle la ressource est demandée.
     *                                 (optional, default to fr)
     * @param ppFRattachements         Indique les rattachements actifs de l&#39;utilisateur au format
     *                                 SIREN/SIRET/Service. Seul le SIREN est obligatoire. (optional)
     * @return Succès de la demande. (status code 200) or Requête traitée sans erreur, mais dont le
     * volume d’information renvoyée a été réduit. (status code 206) or Mauvaise requête. La requête
     * est invalide ou ne peut aboutir. (status code 400) or Non autorisé. La requête nécessite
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
    public ResponseEntity<CodeRoutagePost201Response> codeRoutageIdInstanceidInstancePut(
        Integer idInstance,
        UpdatePutCodeRoutageBody updatePutCodeRoutageBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        log.debug(
            "REST request to update routing code: with requestId {},  instanceId : {} and updated Routing Code : {}",
            requestId,
            idInstance,
            updatePutCodeRoutageBody
        );

        if (!updatePutCodeRoutageBody.getTypeIdentifiantRoutage().equals(TYPE_IDENTIFIANT_ROUTAGE_CODE)) {
            throw new AnnuaireException(
                "Type Identifiant Routage doit être toujous " + TYPE_IDENTIFIANT_ROUTAGE_CODE,
                "Routing Code",
                "TypeIdentifiantRoutage",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        CodeRoutagePost201Response updatedCodeRoutage = routingCodeService.updateCodeRoutage(
            acceptLanguage,
            idInstance,
            updatePutCodeRoutageBody,
            ppFRattachements
        );

        return responseWithLanguage(acceptLanguage, HttpStatus.OK).body(updatedCodeRoutage);
    }

    /**
     * POST /code-routage : Créer un code routage Création d&#39;un code routage.
     *
     * @param createCodeRoutageBody Données de création du code routage. (required)
     * @param requestId             Header parameter used to correlate logs from several components
     *                              (optional)
     * @param acceptLanguage        Indique la langue dans laquelle la ressource est demandée.
     *                              (optional, default to fr)
     * @param ppFRattachements      Indique les rattachements actifs de l&#39;utilisateur au format
     *                              SIREN/SIRET/Service. Seul le SIREN est obligatoire. (optional)
     * @return Une nouvelle ressource a été créée. (status code 201) or Mauvaise requête. La requête
     * est invalide ou ne peut aboutir. (status code 400) or Non autorisé. La requête nécessite
     * l&#39;authentification de l&#39;utilisateur. (status code 401) or Non autorisé. Le serveur a
     * compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code 403) or
     * Non trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404) or Délai de la
     * requête dépassé. (status code 408) or Erreur de validation des données. (status code 422) or Le
     * client a émis trop d&#39;appels dans un délai donné. (status code 429) or Erreur interne du
     * serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible.
     * (status code 503) or Une erreur est survenue - Voir le code de statut et la réponse json pour
     * plus d’information. (status code 200)
     */
    @Override
    public ResponseEntity<CodeRoutagePost201Response> codeRoutagePost(
        CreateCodeRoutageBody createCodeRoutageBody,
        UUID requestId,
        String acceptLanguage,
        List<String> ppFRattachements
    ) {
        log.debug("REST request to create Routing Code With createCodeRoutageBody {}: {}", requestId, createCodeRoutageBody);

        // Upsert policy for v2:
        // - If an existing entry is ACTIVE (A): return 422 "already exists" (do not update)
        // - If existing is INACTIVE (I) and request asks for A: update existing to A
        // - Otherwise: return 422 "already exists" (keep old behavior)
        Optional<CodeRoutageExistingInfo> existingInfo = routingCodeService.findExistingInfoByIdentifiantRoutageAndSiret(
            createCodeRoutageBody.getIdentifiantRoutage(),
            createCodeRoutageBody.getSiret()
        );

        return existingInfo
            .map(info -> {
                boolean existsIsActive = "A".equalsIgnoreCase(info.getAdministrativeStatus());
                boolean requestedIsActive =
                    createCodeRoutageBody.getEtatAdministratif() != null &&
                    com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage.A.equals(
                        createCodeRoutageBody.getEtatAdministratif()
                    );

                if (existsIsActive || !requestedIsActive) {
                    throw new AnnuaireException(
                        "Code de routage déjà existant pour cet identifiant et ce SIRET.",
                        ENTITY_NAME,
                        "ROUTING_CODE_ALREADY_EXISTS",
                        Status.UNPROCESSABLE_ENTITY
                    );
                }

                // existing is I and requested A -> update allowed
                Integer idInstance = info.getIdInstance();
                UpdatePutCodeRoutageBody updateBody = new UpdatePutCodeRoutageBody()
                    .libelleCodeRoutage(createCodeRoutageBody.getLibelleCodeRoutage())
                    .etatAdministratif(createCodeRoutageBody.getEtatAdministratif())
                    .adresse(createCodeRoutageBody.getAdresse())
                    .typeIdentifiantRoutage(
                        createCodeRoutageBody.getTypeIdentifiantRoutage() != null
                            ? createCodeRoutageBody.getTypeIdentifiantRoutage()
                            : TYPE_IDENTIFIANT_ROUTAGE_CODE
                    );
                log.debug(
                    "Existing Routing Code found for identifiantRoutage='{}' and siret='{}'. Updating instance {} to A.",
                    createCodeRoutageBody.getIdentifiantRoutage(),
                    createCodeRoutageBody.getSiret(),
                    idInstance
                );
                CodeRoutagePost201Response updated = routingCodeService.updateCodeRoutage(
                    acceptLanguage,
                    idInstance,
                    updateBody,
                    ppFRattachements
                );
                return responseWithLanguage(acceptLanguage, HttpStatus.OK).body(updated);
            })
            .orElseGet(() -> {
                routingCodeService.validateRequestRoutingcode(
                    createCodeRoutageBody.getSiret(),
                    createCodeRoutageBody.getTypeIdentifiantRoutage(),
                    createCodeRoutageBody.getIdentifiantRoutage(),
                    false,
                    null
                );
                CodeRoutagePost201Response response = routingCodeService.createAnnuaireCodeRoutage(acceptLanguage, createCodeRoutageBody);
                return responseWithLanguage(acceptLanguage, HttpStatus.CREATED).body(response);
            });
    }

    /**
     * POST /code-routage/recherche : Rechercher un code-routage Rechercher les codes routage
     * satisfaisant à l&#39;ensemble des critères passés en paramètre et retourne les codes routage au
     * format souhaité.
     *
     * @param searchCodeRoutage (required)
     * @param acceptLanguage    Indique la langue dans laquelle la ressource est demandée. (optional,
     *                          default to fr)
     * @return Retourne la ou les code(s) routage correspondant(s) aux critère de recherche. (status
     * code 200) or Requête traitée avec succès mais pas d&#39;information à renvoyer. (status code
     * 204) or Requête traitée sans erreur, mais dont le volume d’information renvoyée a été réduit.
     * (status code 206) or Mauvaise requête. La requête est invalide ou ne peut aboutir. (status code
     * 400) or Non autorisé. La requête nécessite l&#39;authentification de l&#39;utilisateur. (status
     * code 401) or Non autorisé. Le serveur a compris la requête mais la refuse ou l&#39;accès
     * n&#39;est pas autorisé. (status code 403) or Non trouvée. Il n&#39;y a pas de ressource à
     * l&#39;URI donnée. (status code 404) or Délai de la requête dépassé. (status code 408) or Erreur
     * de validation des données. (status code 422) or Le client a émis trop d&#39;appels dans un
     * délai donné. (status code 429) or Erreur interne du serveur. (status code 500) or Non
     * implémenté. (status code 501) or Service indisponible. (status code 503) or Une erreur est
     * survenue - Voir le code de statut et la réponse json pour plus d’information. (status code
     * 200)
     */
    @PreAuthorize("hasAnyAuthority('LEGALREF_CUSTOMER', 'LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
    @Override
    public ResponseEntity<CodeRoutageRecherchePost200Response> codeRoutageRecherchePost(
        SearchCodeRoutage searchCodeRoutage,
        String acceptLanguage
    ) {
        log.debug("REST request to search code routage: {} with acceptLanguage {}", searchCodeRoutage, acceptLanguage);

        CodeRoutageRecherchePost200Response response = routingCodeService.searchByCriteria(searchCodeRoutage);

        if (response.getNombreTotalResultats() == 0) {
            return responseWithLanguage(acceptLanguage, HttpStatus.NO_CONTENT).build();
        }
        Integer limite = searchCodeRoutage.getLimite() != null ? searchCodeRoutage.getLimite() : DEFAULT_LIMITE;
        if (response.getNombreTotalResultats() <= limite) {
            return responseWithLanguage(acceptLanguage, HttpStatus.OK).body(response);
        } else {
            return responseWithLanguage(acceptLanguage, HttpStatus.PARTIAL_CONTENT).body(response);
        }
    }

    /**
     * GET /code-routage/siret:{siret}/code:{identifiant-routage} : Consulter un code-routage par
     * SIRET et identifiant-routage Récupérer les données du Code Routage correspondante à
     * l’identifiant passé en paramètres.
     *
     * @param siret              Correspond au numéro SIRET d’un établissement. (required)
     * @param identifiantRoutage Correspond à l&#39;identifiant routage d&#39;un code routage.
     *                           (required)
     * @param acceptLanguage     Indique la langue dans laquelle la ressource est demandée. (optional,
     *                           default to fr)
     * @param dateObservation    Lorsque la date d&#39;observation est indiquée, ce sont les
     *                           informations en vigueur à cette date qui sont retournées. Lorsque
     *                           qu&#39;elle ne l&#39;est pas, ce sont les informations en vigueur à
     *                           la date courante. (optional)
     * @param inclure            Relations à inclure dans la réponse. (optional)
     * @param champs             Champs de la ressource code-routage. (optional)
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
    public ResponseEntity<CodeRoutagePayloadHistoUleEta> codeRoutageSiretsiretCodeidentifiantRoutageGet(
        String siret,
        String identifiantRoutage,
        String acceptLanguage,
        Date dateObservation,
        List<String> inclure,
        List<ChampCodeRoutage> champs
    ) {
        this.log.debug(
                "REST request codeRoutageSiretsiretCodeidentifiantRoutageGet by identifiant-routage and siret:{}, {},{}, {}, {}",
                siret,
                identifiantRoutage,
                dateObservation,
                inclure,
                champs
            );

        CodeRoutagePayloadHistoUleEta routingCodeDto =
            this.routingCodeService.findByIdentifiantRoutageAndSiret(siret, identifiantRoutage, dateObservation, champs, inclure).orElse(
                    null
                );

        if (routingCodeDto == null) {
            return responseWithLanguage(acceptLanguage, HttpStatus.NOT_FOUND).build();
        }

        return responseWithLanguage(acceptLanguage, HttpStatus.OK).body(routingCodeDto);
    }

    private ResponseEntity.BodyBuilder responseWithLanguage(String language, HttpStatus status) {
        return ResponseEntity.status(status).header(HttpHeaders.CONTENT_LANGUAGE, language != null ? language : "fr");
    }
}

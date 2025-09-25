package com.generix.legalreferential.web.rest.annuairepublic.v2.impl;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.dtov2.annuaire.BatchImport;
import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.request.LignesAnnuaireEtCodesRoutageIdRequeteGetRequest;
import com.generix.legalreferential.dtov2.response.LignesAnnuaireEtCodesRoutageGet202Response;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.IExtentionFlux13ServiceV2;
import com.generix.legalreferential.web.rest.annuairepublic.v2.ExtentionFlux13Api;
import java.util.List;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;
import org.zalando.problem.Status;

@RestController
public class ExtentionFlux13ApiController implements ExtentionFlux13Api {

    private final Logger log = LoggerFactory.getLogger(ExtentionFlux13ApiController.class);
    private final IExtentionFlux13ServiceV2 extentionFlux13Service;

    public ExtentionFlux13ApiController(IExtentionFlux13ServiceV2 extentionFlux13Service) {
        this.extentionFlux13Service = extentionFlux13Service;
    }

    /**
     * GET /lignes-annuaire-et-codes-routage : Recherche requetes basées sur le siren demandeur
     *
     * @param siren     (required)
     * @param requestId Header parameter used to correlate logs from several components (optional)
     * @param dateDebut (optional)
     * @param dateFin   (optional)
     * @return Résultat de recherche de demandes d&#39;insertion par lot (status code 200) or Mauvaise requête. La requête est invalide ou
     *     ne peut aboutir. (status code 400) or Non autorisé. La requête nécessite l&#39;authentification de l&#39;utilisateur. (status
     *     code 401) or Non autorisé. Le serveur a compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code
     *     403) or Non trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404) or Délai de la requête dépassé. (status
     *     code 408) or Erreur de validation des données. (status code 422) or Le client a émis trop d&#39;appels dans un délai donné.
     *     (status code 429) or Erreur interne du serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible.
     *     (status code 503) or Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information. (status code
     *     200)
     */
    @PreAuthorize("hasAnyAuthority('LEGALREF_CUSTOMER', 'LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
    public ResponseEntity<List<BatchImport>> lignesAnnuaireEtCodesRoutageGet(
        String siren,
        String dateDebut,
        String dateFin,
        UUID requestId
    ) {
        requestId = UUID.fromString(RequestIdAspect.getRequestId());
        log.info("REST request to search for tracking requests with requestId: {}", requestId);

        List<BatchImport> batchImportList = extentionFlux13Service.getBySirenAndDatesRange(siren, dateDebut, dateFin);

        log.info("REST request to search for tracking requests with requestId: {} is done successfully", requestId);

        return ResponseEntity.status(HttpStatus.OK).body(batchImportList);
    }

    /**
     * GET /lignes-annuaire-et-codes-routage/{id-requete} : Detail d&#39;une demande d&#39;insertion par lot
     *
     * @param idRequete (required)
     * @param requestId Header parameter used to correlate logs from several components (optional)
     * @return Detail d&#39;une demande d&#39;insertion par lot (status code 200) or Mauvaise requête. La requête est invalide ou ne peut
     *     aboutir. (status code 400) or Non autorisé. La requête nécessite l&#39;authentification de l&#39;utilisateur. (status code 401)
     *     or Non autorisé. Le serveur a compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code 403) or Non
     *     trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404) or Délai de la requête dépassé. (status code 408) or
     *     Erreur de validation des données. (status code 422) or Le client a émis trop d&#39;appels dans un délai donné. (status code 429)
     *     or Erreur interne du serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible. (status code 503)
     *     or Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information. (status code 200)
     */
    @PreAuthorize("hasAnyAuthority('LEGALREF_CUSTOMER', 'LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
    public ResponseEntity<BatchImport> lignesAnnuaireEtCodesRoutageIdRequeteGet(UUID idRequete, UUID requestId) {
        requestId = UUID.fromString(RequestIdAspect.getRequestId());
        log.info("REST request to search for specific tracking request with requestId: {}", requestId);

        BatchImport batchImport = extentionFlux13Service.getByEdiRequestId(idRequete);

        log.info("REST request to search for specific tracking requess with requestId: {} is done successfully", requestId);

        return ResponseEntity.status(HttpStatus.OK).body(batchImport);
    }

    /**
     * PATCH /lignes-annuaire-et-codes-routage/{id-requete} : Actualisation du dépôt client par le PPF uniquement.   - Des droits différents
     * sont necessaires pour cette operation.
     *
     * @param idRequete              (required)
     * @param requestId              Header parameter used to correlate logs from several components (optional)
     * @param updateStatusRequestDTO
     * @return OK - Operation succeeded (status code 200) or Mauvaise requête. La requête est invalide ou ne peut aboutir. (status code 400)
     *     or Non autorisé. La requête nécessite l&#39;authentification de l&#39;utilisateur. (status code 401) or Non autorisé. Le serveur
     *     a compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code 403) or Non trouvée. Il n&#39;y a pas de
     *     ressource à l&#39;URI donnée. (status code 404) or Délai de la requête dépassé. (status code 408) or Erreur de validation des
     *     données. (status code 422) or Le client a émis trop d&#39;appels dans un délai donné. (status code 429) or Erreur interne du
     *     serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible. (status code 503) or Une erreur est
     *     survenue - Voir le code de statut et la réponse json pour plus d’information. (status code 200)
     */
    @PreAuthorize("hasAnyAuthority('LEGALREF_ADMIN', 'LEGALREF_SYNCHRONIZER')")
    public ResponseEntity<Void> lignesAnnuaireEtCodesRoutageIdRequetePatch(
        UUID idRequete,
        UUID requestId,
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest updateStatusRequestDTO
    ) {
        requestId = UUID.fromString(RequestIdAspect.getRequestId());
        log.info(
            "REST request to update status for multiple routing codes and address lines deposit request with requestId: {}",
            requestId
        );

        if (updateStatusRequestDTO == null) {
            throw new AnnuaireException(
                "Flux 13 error: LignesAnnuaireEtCodesRoutageIdRequeteGetRequest is mandatory",
                "Flux13",
                "Flux13BodyError",
                Status.BAD_REQUEST
            );
        }

        extentionFlux13Service.updateStatus(idRequete, updateStatusRequestDTO);

        log.info("Status update successful for multiple routing codes and address lines deposit request with requestId: {}", requestId);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    /**
     * POST /lignes-annuaire-et-codes-routage : Dépot multiple de codes routages et de lignes d&#39;annuaire
     *
     * @param requestId          Header parameter used to correlate logs from several components (optional)
     * @param sirenDemandeur     (optional)
     * @param batchImportContent Insertion par lot de codes routage et lignes d&#39;adressage (optional)
     * @return Reponse a une demande d&#39;insertion par lot (status code 202) or Mauvaise requête. La requête est invalide ou ne peut
     *     aboutir. (status code 400) or Non autorisé. La requête nécessite l&#39;authentification de l&#39;utilisateur. (status code 401)
     *     or Non autorisé. Le serveur a compris la requête mais la refuse ou l&#39;accès n&#39;est pas autorisé. (status code 403) or Non
     *     trouvée. Il n&#39;y a pas de ressource à l&#39;URI donnée. (status code 404) or Délai de la requête dépassé. (status code 408) or
     *     Erreur de validation des données. (status code 422) or Le client a émis trop d&#39;appels dans un délai donné. (status code 429)
     *     or Erreur interne du serveur. (status code 500) or Non implémenté. (status code 501) or Service indisponible. (status code 503)
     *     or Une erreur est survenue - Voir le code de statut et la réponse json pour plus d’information. (status code 200)
     */
    @PreAuthorize("hasAnyAuthority('LEGALREF_CUSTOMER', 'LEGALREF_ADMIN', 'LEGALREF_BUSINESS')")
    public ResponseEntity<LignesAnnuaireEtCodesRoutageGet202Response> lignesAnnuaireEtCodesRoutagePost(
        String sirenDemandeur,
        UUID requestId,
        BatchImportContent batchImportContent
    ) {
        requestId = UUID.fromString(RequestIdAspect.getRequestId());
        log.info("REST request to generate an xml file with multiple routing codes and address lines with requestId: {}", requestId);

        LignesAnnuaireEtCodesRoutageGet202Response response = extentionFlux13Service.actualisationAnnuaire(
            batchImportContent,
            sirenDemandeur
        );

        log.info(
            "✅ REST request to generate an xml file with multiple routing codes and address lines with requestId: {} has been done successfully",
            requestId
        );

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }
}

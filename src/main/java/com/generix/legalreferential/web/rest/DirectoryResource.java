package com.generix.legalreferential.web.rest;

import com.generix.legalreferential.domain.enumeration.FormatFile;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.service.CustomAddressLineQueryService;
import com.generix.legalreferential.service.criteria.CustomAddressLineCriteria;
import com.generix.legalreferential.service.dto.custom.BodyRequestAnnuaire;
import com.generix.legalreferential.service.dto.custom.CustomAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.CustomAddressLineDTOList;
import com.generix.legalreferential.service.pageable.AddressLineQueryResult;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import com.generix.legalreferential.web.rest.pageable.OffsetBasedPageRequest;
import com.thoughtworks.xstream.XStream;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Calendar;
import java.util.Optional;
import java.util.stream.Collectors;
import org.apache.commons.lang3.ObjectUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tech.jhipster.web.util.ResponseUtil;

@RestController
@RequestMapping("/api/v1/ligne-annuaire")
@Tag(name = "annuaires-adresse", description = "Recherche des lignes d'annuaires selon des paramètres")
public class DirectoryResource {

    private final Logger log = LoggerFactory.getLogger(DirectoryResource.class);

    private final CustomAddressLineQueryService customAddressLineQueryService;

    public DirectoryResource(CustomAddressLineQueryService customAddressLineQueryService) {
        this.customAddressLineQueryService = customAddressLineQueryService;
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Consulter une ligne d’adressage dans l’Annuaire.",
        description = "Récupérer les données de la ligne d’adressage correspondante à l’identifiant passé en paramètres."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Successful operation",
                content = @Content(mediaType = "application/json", schema = @Schema(implementation = CustomAddressLineDTO.class))
            ),
            @ApiResponse(responseCode = "400", description = "Params error", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "403", description = "Forbidden", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "404", description = "Not found", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(mediaType = "application/json")),
        }
    )
    @PreAuthorize("hasAnyAuthority('LEGALREF_READ_GRANTED', 'LEGALREF_READ_RESTRICTED')")
    public ResponseEntity<CustomAddressLineDTO> getAddressLine(
        @Parameter(description = "Correspond à l’id d’une ligne d’adressage.<br> Example: dcsc456sdcsdcs556") @PathVariable String id
    ) {
        log.debug("REST request to get Ligne d'annuaire : {}", id);
        Optional<CustomAddressLineDTO> addressLineDTO = customAddressLineQueryService.findByAddressCode(id);
        return ResponseUtil.wrapOrNotFound(addressLineDTO);
    }

    @PostMapping("/recherche")
    @Operation(
        summary = "Recherche des lignes d’adressage dans l’annuaire.",
        description = "Rechercher des lignes d’adressage selon différents critères et retourne les lignes d’adressage au format souhaité."
    )
    @ApiResponses(
        value = {
            @ApiResponse(
                responseCode = "200",
                description = "Successful operation",
                content = @Content(schema = @Schema(implementation = CustomAddressLineDTO.class))
            ),
            @ApiResponse(responseCode = "400", description = "Params error", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "403", description = "Forbidden", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "404", description = "Not found", content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(mediaType = "application/json")),
        }
    )
    @PreAuthorize("hasAnyAuthority('LEGALREF_READ_GRANTED', 'LEGALREF_READ_RESTRICTED')")
    public ResponseEntity searchAddressDetails(
        @Parameter(
            description = "Correspond au format souhaité du fichier de retour contenant les résultats de recherche. Les valeurs possibles sont CSV, XML. Si le paramètre n’est pas défini, vide ou contient une valeur différentes des valeurs possibles indiquées ci-dessous, le résultat de recherche est retourné au format JSON.\n" +
            " Available values : CSV, XML <br> Example: JSON"
        ) @RequestParam(value = "format", defaultValue = "JSON") FormatFile formatFile,
        @Parameter(
            description = "Correspond au numéro SIREN de la ligne d’adressage recherchée. Mode de recherche « stricte ». <br> Example: 702042755"
        ) @RequestParam(value = "siren-destinataire", required = false) String sirenDestinataire,
        @Parameter(
            description = "Correspond à la raison sociale du destinataire de factures ayant définie la ou les lignes d’adressage recherchées. Mode de recherche « contient ».<br> Example: Boulangerie Pascale"
        ) @RequestParam(value = "raison-sociale-destinataire", required = false) String raisonSocialeDestinataire,
        @Parameter(
            description = "Correspond au type de la structure destinataire ayant définie la ou les lignes d’adressage recherchées. Mode de recherche « stricte ».<br> Example: Privée assujettie"
        ) @RequestParam(value = "type-entite-destinataire", required = false) TypeEntiteDestinataire typeEntiteDestinataire,
        @Parameter(
            description = "Correspond au numéro SIRET du destinataire de factures. Mode de recherche « stricte ».<br> Example: 70204275500240"
        ) @RequestParam(value = "siret-destinataire", required = false) String siretDestinataire,
        @Parameter(
            description = "Correspond au code routage du destinataire de factures. Un code routage peut être un code service, un code GLN, un code ODETTE ou un code de gestion interne utilisé par le destinataire. Mode de recherche « stricte » ou « contient » selon le paramètre en entrée.<br> Example: 123"
        ) @RequestParam(value = "code-routage-destinataire", required = false) String codeRoutageDestinataire,
        @Parameter(
            description = "Définit si la recherche sur le critère code routage doit se faire de manière « stricte » ou de manière « contient ». Default= True<br> Example: true"
        ) @RequestParam(value = "est-rech-code-routage-stricte", defaultValue = "true") Boolean stricteRecherche,
        @Parameter(
            description = "Correspond au libellé du code routage du destinataire de factures. Mode de recherche « contient ».<br> Example: Libellé code routage"
        ) @RequestParam(value = "libelle-code-routage-destinataire", required = false) String libelleCodeRoutageDestinataire,
        @Parameter(
            description = "Correspond à l’adresse postale du destinataire de factures. Mode de recherche « contient ».<br> Example: 16 BIS RUE HENRI BARBUSSE"
        ) @RequestParam(value = "libelle-adresse", required = false) String libelleAdresse,
        @Parameter(
            description = "Correspond au code postal du destinataire de factures. Mode de recherche « contient »<br> Example: 38100"
        ) @RequestParam(value = "code-postal", required = false) String codePostal,
        @Parameter(
            description = "Correspond à la commune du destinataire de factures Mode de recherche « contient »<br> Example: Grenoble"
        ) @RequestParam(value = "libelle-commune", required = false) String libelleCommune,
        @Parameter(
            description = "Correspond au pays du destinataire de factures. Mode de recherche « contient »<br> Example: France"
        ) @RequestParam(value = "libelle-pays", required = false) String libellePays,
        @RequestBody(required = false) BodyRequestAnnuaire bodyRequestAnnuaire
    ) {
        log.debug(
            "REST request to get ligne-annuaire by criteria: [{}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}]",
            formatFile,
            sirenDestinataire,
            raisonSocialeDestinataire,
            typeEntiteDestinataire,
            siretDestinataire,
            codeRoutageDestinataire,
            stricteRecherche,
            libelleCodeRoutageDestinataire,
            libelleAdresse,
            codePostal,
            libelleCommune,
            libellePays
        );
        if (
            ObjectUtils.isEmpty(sirenDestinataire) &&
            ObjectUtils.isEmpty(raisonSocialeDestinataire) &&
            ObjectUtils.isEmpty(typeEntiteDestinataire) &&
            ObjectUtils.isEmpty(siretDestinataire) &&
            ObjectUtils.isEmpty(codeRoutageDestinataire) &&
            ObjectUtils.isEmpty(libelleCodeRoutageDestinataire) &&
            ObjectUtils.isEmpty(libelleAdresse) &&
            ObjectUtils.isEmpty(codePostal) &&
            ObjectUtils.isEmpty(libelleCommune) &&
            ObjectUtils.isEmpty(libellePays)
        ) {
            throw new BadRequestAlertException("Min. one criteria is mandatory", "CustomAddressLineDTO", "criteria");
        }
        if (bodyRequestAnnuaire == null) {
            bodyRequestAnnuaire = new BodyRequestAnnuaire();
        }
        OffsetBasedPageRequest pageable = new OffsetBasedPageRequest(bodyRequestAnnuaire.getOffset(), bodyRequestAnnuaire.getLimit());

        CustomAddressLineCriteria criteria = new CustomAddressLineCriteria(
            formatFile,
            sirenDestinataire,
            raisonSocialeDestinataire,
            typeEntiteDestinataire,
            siretDestinataire,
            codeRoutageDestinataire,
            stricteRecherche,
            libelleCodeRoutageDestinataire,
            libelleAdresse,
            codePostal,
            libelleCommune,
            libellePays
        );

        AddressLineQueryResult page = customAddressLineQueryService.findByCriteria(criteria, pageable);
        if (formatFile.CSV.equals(formatFile)) {
            String headerCsv = CustomAddressLineDTO.headerCsvRow();
            String recordAsCsv = page
                .getResultData()
                .stream()
                .map(CustomAddressLineDTO::toCsvRow)
                .collect(Collectors.joining(System.getProperty("line.separator")));

            String fileName = "annuaire" + Calendar.getInstance().getTimeInMillis() + ".csv";
            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "attachment; filename=" + fileName);
            return ResponseEntity
                .ok()
                .contentType(MediaType.TEXT_PLAIN)
                .headers(headers)
                .body(headerCsv + System.getProperty("line.separator") + recordAsCsv);
        } else if (formatFile.XML.equals(formatFile)) {
            XStream xstream = new XStream();
            xstream.alias("ligne-annuaire", CustomAddressLineDTO.class);
            xstream.alias("lignes-annuaires", CustomAddressLineDTOList.class);
            xstream.addImplicitCollection(CustomAddressLineDTOList.class, "listAddress");
            CustomAddressLineDTOList listAddress = new CustomAddressLineDTOList();
            listAddress.addAll(page.getResultData());
            String xml = xstream.toXML(listAddress);

            String fileName = "annuaires" + Calendar.getInstance().getTimeInMillis() + ".xml";
            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "attachment; filename=" + fileName);

            return ResponseEntity.ok().contentType(MediaType.APPLICATION_XML).headers(headers).body(xml);
        } else {
            HttpHeaders headers = new HttpHeaders();
            headers.add("X-Total-Count", Long.toString(page.getTotalRecords()));
            return ResponseEntity.ok().headers(headers).body(page.getResultData());
        }
    }
}

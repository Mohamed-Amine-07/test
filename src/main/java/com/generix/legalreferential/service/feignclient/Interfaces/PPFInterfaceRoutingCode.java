package com.generix.legalreferential.service.feignclient.Interfaces;

import com.generix.legalreferential.client.FeignConfiguration;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireRoutingCodeWithSirenAndSiret;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireRoutingCodeFiltresDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageUpdateRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireCodeRoutageResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireRoutingCodeResponse;
import java.time.LocalDate;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "PPF-apis-RoutingCode", url = "${application.ppf.base-url}", configuration = FeignConfiguration.class)
public interface PPFInterfaceRoutingCode {
    @PostMapping("/v1/code-routage")
    ResponseEntity<AnnuaireCodeRoutageResponse> createCodeRoutage(
        @RequestHeader("Accept-Language") String language,
        @RequestHeader("PPF-Rattachements") List<String> rattachements,
        @RequestBody AnnuaireCodeRoutageRequest request
    );

    @GetMapping("/v1/code-routage/id-instance:{id-instance}")
    AnnuaireCodeRoutageRequest getCodeRoutageByIdInstance(
        @RequestHeader("Accept-Language") String language,
        @PathVariable("id-instance") Long idInstance,
        @RequestParam("champs") List<String> champs
    );

    @PutMapping("/v1/code-routage/code-routage/{id-instance}")
    ResponseEntity<AnnuaireCodeRoutageResponse> updatePutCodeRoutage(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireCodeRoutageUpdateRequest updateBody
    );

    @PatchMapping("/v1/code-routage/code-routage/{id-instance}")
    ResponseEntity<AnnuaireCodeRoutageResponse> updatePatchCodeRoutage(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireCodeRoutageUpdateRequest updateBody
    );

    @GetMapping("/v1/code-routage/siret:{siret}/code:{identifiant-routage}")
    AnnuaireRoutingCodeWithSirenAndSiret getRoutingCodeByIdentAndSiret(
        @PathVariable("siret") String siret,
        @PathVariable("identifiant-routage") String identifiantRoutage,
        @RequestParam("dateObservation") LocalDate dateObservation,
        @RequestParam("inclure") List<String> inclure,
        @RequestParam("champs") List<String> champs
    );

    @PostMapping("/v1/code-routage/recherche")
    SearchAnnuaireRoutingCodeResponse searchRoutingCode(
        @RequestHeader("Accept-Language") String acceptLanguage,
        @RequestBody AnnuaireRoutingCodeFiltresDTO searchRequest
    );
}

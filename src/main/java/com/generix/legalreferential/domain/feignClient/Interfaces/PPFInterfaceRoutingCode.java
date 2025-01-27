package com.generix.legalreferential.domain.feignClient.Interfaces;

import com.generix.legalreferential.config.FeignConfiguration;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireRoutingCodeWithSirenAndSiret;
import com.generix.legalreferential.service.dto.custom.enumeration.AnnuaireCodeRoutageFields;
import com.generix.legalreferential.service.dto.custom.enumeration.RoutingCodeInclureInSiretAndSiren;
import com.generix.legalreferential.service.dto.custom.filter.AnnuaireRoutingCodeFiltresDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.response.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@FeignClient(name = "PPF-apis-RoutingCode", url = "https://legalref-api.test.apps.generix.biz/", configuration = FeignConfiguration.class)
public interface PPFInterfaceRoutingCode {

    @PostMapping("/api/v2/code-routage")
    ResponseEntity<AnnuaireCodeRoutageResponse> createCodeRoutage(
        @RequestHeader("Accept-Language") String language,
        @RequestHeader("PPF-Rattachements") List<String> rattachements,
        @RequestBody AnnuaireCodeRoutageRequest request
    );

    @GetMapping("/api/v2/code-routage/id-instance:{id-instance}")
    AnnuaireCodeRoutageRequest getCodeRoutageByIdInstance(
        @RequestHeader("Accept-Language") String language,
        @PathVariable("id-instance") Long idInstance,
        @RequestParam("champs") List<String> champs
    );

    @PutMapping("/api/v2/code-routage/code-routage/{id-instance}")
    ResponseEntity<AnnuaireCodeRoutageResponse> updatePutCodeRoutage(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireCodeRoutageRequest updateBody
    );

    @PatchMapping("/api/v2/code-routage/code-routage/{id-instance}")
    ResponseEntity<AnnuaireCodeRoutageResponse> updatePatchCodeRoutage(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireCodeRoutageRequest updateBody
    );


    @GetMapping("/api/v2/code-routage/siret:{siret}/code:{identifiant-routage}")
    AnnuaireRoutingCodeWithSirenAndSiret getRoutingCodeByIdentAndSiret(
        @PathVariable("siret") String siret,
        @PathVariable("identifiant-routage") String identifiantRoutage,
        @RequestParam("dateObservation") LocalDate dateObservation,
        @RequestParam("inclure") List<String> inclure,
        @RequestParam("champs") List<String> champs
    );

    @PostMapping("/api/v2/code-routage/recherche")
    SearchAnnuaireRoutingCodeResponse searchRoutingCode(
        @RequestHeader("Accept-Language") String acceptLanguage,
        @RequestBody AnnuaireRoutingCodeFiltresDTO searchRequest
    );
}

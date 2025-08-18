package com.generix.legalreferential.service.feignclient;

import com.generix.legalreferential.client.FeignConfiguration;
import com.generix.legalreferential.dtov2.request.*;
import com.generix.legalreferential.dtov2.response.CodeRoutagePost201Response;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuaireRoutingCodeWithSirenAndSiret;
import com.generix.legalreferential.service.dto.custom.filter.v1.AnnuaireRoutingCodeFiltresDTO;
import com.generix.legalreferential.service.dto.custom.request.common.AnnuaireCodeRoutageUpdateRequestCommon;
import com.generix.legalreferential.service.dto.custom.request.v1.AnnuaireCodeRoutageCreateRequest;
import com.generix.legalreferential.service.dto.custom.response.*;
import java.time.LocalDate;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "PPF-apis-RoutingCode", url = "${application.ppf.base-url}", configuration = FeignConfiguration.class)
public interface PPFInterfaceRoutingCode {
    @PostMapping("/v1/code-routage")
    ResponseEntity<AnnuaireCodeRoutageResponse> createCodeRoutageV1(
        @RequestHeader("Accept-Language") String language,
        @RequestHeader("PPF-Rattachements") List<String> rattachements,
        @RequestBody AnnuaireCodeRoutageCreateRequest request
    );

    @PostMapping("/v2/code-routage")
    ResponseEntity<CodeRoutagePost201Response> createCodeRoutageV2(
        @RequestHeader("Accept-Language") String language,
        @RequestHeader("PPF-Rattachements") List<String> rattachements,
        @RequestBody CreateCodeRoutageBody createCodeRoutageBody
    );

    @GetMapping("/v2/code-routage/id-instance:{id-instance}")
    AnnuaireCodeRoutageCreateRequest getCodeRoutageByIdInstance(
        @RequestHeader("Accept-Language") String language,
        @PathVariable("id-instance") Long idInstance,
        @RequestParam("champs") List<String> champs
    );

    @PutMapping("/v2/code-routage/code-routage/id-instance:{id-instance}")
    ResponseEntity<AnnuaireCodeRoutageResponse> updatePutCodeRoutage(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireCodeRoutageUpdateRequestCommon updateBody
    );

    @PutMapping("/v2/code-routage/code-routage/id-instance:{id-instance}")
    ResponseEntity<CodeRoutagePost201Response> updatePutCodeRoutage(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody UpdatePutCodeRoutageBody updatePutCodeRoutageBody
    );

    @PatchMapping("/v2/code-routage/code-routage/id-instance:{id-instance}")
    ResponseEntity<AnnuaireCodeRoutageResponse> updatePatchCodeRoutage(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireCodeRoutageUpdateRequestCommon updateBody
    );

    @PatchMapping("/v2/code-routage/code-routage/id-instance:{id-instance}")
    ResponseEntity<CodeRoutagePost201Response> updatePatchCodeRoutageV2(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody UpdatePatchCodeRoutageBody updateBody
    );

    @GetMapping("/v2/code-routage/siret:{siret}/code:{identifiant-routage}")
    AnnuaireRoutingCodeWithSirenAndSiret getRoutingCodeByIdentAndSiret(
        @PathVariable("siret") String siret,
        @PathVariable("identifiant-routage") String identifiantRoutage,
        @RequestParam("dateObservation") LocalDate dateObservation,
        @RequestParam("inclure") List<String> inclure,
        @RequestParam("champs") List<String> champs
    );

    @PostMapping("/v2/code-routage/recherche")
    SearchAnnuaireRoutingCodeResponse searchRoutingCode(
        @RequestHeader("Accept-Language") String acceptLanguage,
        @RequestBody AnnuaireRoutingCodeFiltresDTO searchRequest
    );
}

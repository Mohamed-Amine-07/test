package com.generix.legalreferential.servicev2.feignclient;

import com.generix.legalreferential.client.FeignConfiguration;
import com.generix.legalreferential.dtov2.annuaire.CreateLigneAnnuaireBody;
import com.generix.legalreferential.dtov2.request.*;
import com.generix.legalreferential.dtov2.response.LigneAnnuairePost201Response;
import java.util.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "PPF-apis-Adress-Ligne", url = "${application.ppf.base-url}", configuration = FeignConfiguration.class)
public interface PPFInterfaceLigneAnnuaireV2 {
    @PostMapping(value = "/v2/ligne-annuaire", consumes = "application/json", produces = "application/json")
    ResponseEntity<LigneAnnuairePost201Response> createLigneAnnuaire(
        @RequestBody CreateLigneAnnuaireBody createLigneAnnuaireBody,
        @RequestParam("Request-Id") UUID requestId,
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements
    );

    @RequestMapping(method = RequestMethod.PATCH, value = "/v2/ligne-annuaire/id-instance:{id-instance}", consumes = "application/json")
    ResponseEntity<LigneAnnuairePost201Response> updatePatchLigneAnnuaire(
        @PathVariable("id-instance") Integer idInstance,
        @RequestBody UpdatePatchLigneAnnuaireBody updatePatchLigneAnnuaireBody,
        @RequestParam("Request-Id") UUID requestId,
        @RequestHeader("Accept-Language") String acceptLanguage,
        @RequestParam("PPF-Rattachements") List<String> ppFRattachements
    );

    @PutMapping(value = "/v2/ligne-annuaire/id-instance:{id-instance}", consumes = "application/json")
    ResponseEntity<LigneAnnuairePost201Response> updatePutLigneAnnuaire(
        @PathVariable("id-instance") Integer idInstance,
        @RequestBody UpdatePutLigneAnnuaireBody updatePutLigneAnnuaireBody,
        @RequestParam("Request-Id") UUID requestId,
        @RequestHeader("Accept-Language") String acceptLanguage,
        @RequestParam("PPF-Rattachements") List<String> ppFRattachements
    );

    @DeleteMapping("/v2/ligne-annuaire/id-instance:{id-instance}")
    ResponseEntity<Void> deleteAnnuaireAddresseLine(
        @PathVariable("id-instance") Integer idInstance,
        @RequestParam("Request-Id") UUID requestId,
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements
    );
}

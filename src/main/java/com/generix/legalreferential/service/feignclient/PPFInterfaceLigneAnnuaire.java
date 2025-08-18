package com.generix.legalreferential.service.feignclient;

import com.generix.legalreferential.client.FeignConfiguration;
import com.generix.legalreferential.service.dto.custom.request.v1.*;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "PPF-apis-Adress-Ligne", url = "${application.ppf.base-url}", configuration = FeignConfiguration.class)
public interface PPFInterfaceLigneAnnuaire {
    @PostMapping(value = "/v2/ligne-annuaire", consumes = "application/json", produces = "application/json")
    ResponseEntity<AnnuaireAddressLineRequestResponse> createLigneAnnuaire(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @RequestBody AnnuaireAdressLineRequestBody createAdresseLineRequest
    );

    @DeleteMapping("/v2/ligne-annuaire/id-instance:{id-instance}")
    ResponseEntity<Void> deleteAnnuaireAddresseLine(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance
    );

    @RequestMapping(method = RequestMethod.PATCH, value = "/v2/ligne-annuaire/id-instance:{id-instance}", consumes = "application/json")
    ResponseEntity<AnnuaireAddressLineRequestResponse> updatePatchLigneAnnuaire(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireAdressLinePutRequestBody updateBody
    );

    @PutMapping("/v2/ligne-annuaire/id-instance:{id-instance}")
    ResponseEntity<AnnuaireAddressLineRequestResponse> updatePutLigneAnnuaire(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireAdressLinePutRequestBody updateBody
    );
}

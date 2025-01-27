package com.generix.legalreferential.domain.feignClient.Interfaces;

import com.generix.legalreferential.config.FeignConfiguration;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLinePutRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireCodeRoutageResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@FeignClient(name = "PPF-apis-Adress-Ligne", url = "https://legalref-api.test.apps.generix.biz/" , configuration = FeignConfiguration.class)
public interface PPFInterfaceLigneAnnuaire {

    @PostMapping("/api/v2/ligne-annuaire/recherche")
    AnnuaireAddressLineResponse searchAddressDetails(@RequestBody AnnuaireAddressLineRequest addressLineRequest);

    @PostMapping(
        value = "/api/v2/ligne-annuaire",
        consumes = "application/json",
        produces = "application/json"
    )
    ResponseEntity<AnnuaireAddressLineRequestResponse> createLigneAnnuaire(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @RequestBody AnnuaireAdressLineRequestBody createAdresseLineRequest
    );

    @GetMapping("/api/v2/ligne-annuaire/code:{identifiant-adressage}")
    AnnuaireAddressLineDTO getAddressLineByIdent(
        @PathVariable("identifiant-adressage") String identifiantAdressage,
        @RequestParam("dateObservation") LocalDate dateObservation,
        @RequestParam("inclure") List<String> inclure,
        @RequestParam("champs") List<String> champs
    );

    @DeleteMapping("/api/v2/ligne-annuaire/id-instance/{id-instance}")
    ResponseEntity<Void> deleteAnnuaireAddresseLine(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance
    );

    @GetMapping("/api/v2/ligne-annuaire/id-instance/{id-instance}")
    AnnuaireAddressLineDTO getLigneAnnuaireByInstance(
        @RequestHeader("Accept-Language") String language,
        @PathVariable("id-instance") Long idInstance,
        @RequestParam("champs") List<String> champs
    );

    @RequestMapping(
        method = RequestMethod.PATCH,
        value = "/api/v2/ligne-annuaire/id-instance/{id-instance}",
        consumes = "application/json"
    )
    ResponseEntity<AnnuaireAddressLineRequestResponse>updatePatchLigneAnnuaire(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireAdressLinePutRequestBody updateBody
    );

    @PutMapping("/api/v2/ligne-annuaire/id-instance/{id-instance}")
    AnnuaireAddressLineRequestResponse updatePutLigneAnnuaire(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireAdressLinePutRequestBody updateBody
    );
}

package com.generix.legalreferential.service.feignclient.Interfaces;

import com.generix.legalreferential.client.FeignConfiguration;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLinePutRequestBody;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.request.SearchLigneAnnuaireRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.dto.custom.response.SearchAnnuaireAddressLineResponse;
import java.time.LocalDate;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "PPF-apis-Adress-Ligne", url = "${application.ppf.base-url}", configuration = FeignConfiguration.class)
public interface PPFInterfaceLigneAnnuaire {
    @PostMapping("/v1/ligne-annuaire/recherche")
    SearchAnnuaireAddressLineResponse searchAddressDetails(@RequestBody SearchLigneAnnuaireRequest addressLineRequest);

    @PostMapping(value = "/v1/ligne-annuaire", consumes = "application/json", produces = "application/json")
    ResponseEntity<AnnuaireAddressLineRequestResponse> createLigneAnnuaire(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @RequestBody AnnuaireAdressLineRequestBody createAdresseLineRequest
    );

    @GetMapping("/v1/ligne-annuaire/code:{identifiant-adressage}")
    AnnuaireAddressLineDTO getAddressLineByIdent(
        @PathVariable("identifiant-adressage") String identifiantAdressage,
        @RequestParam("dateObservation") LocalDate dateObservation,
        @RequestParam("inclure") List<String> inclure,
        @RequestParam("champs") List<String> champs
    );

    @DeleteMapping("/v1/ligne-annuaire/id-instance/{id-instance}")
    ResponseEntity<Void> deleteAnnuaireAddresseLine(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance
    );

    @GetMapping("/v1/ligne-annuaire/id-instance/{id-instance}")
    AnnuaireAddressLineDTO getLigneAnnuaireByInstance(
        @RequestHeader("Accept-Language") String language,
        @PathVariable("id-instance") Long idInstance,
        @RequestParam("champs") List<String> champs
    );

    @RequestMapping(method = RequestMethod.PATCH, value = "/v1/ligne-annuaire/id-instance/{id-instance}", consumes = "application/json")
    ResponseEntity<AnnuaireAddressLineRequestResponse> updatePatchLigneAnnuaire(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireAdressLinePutRequestBody updateBody
    );

    @PutMapping("/v1/ligne-annuaire/id-instance/{id-instance}")
    AnnuaireAddressLineRequestResponse updatePutLigneAnnuaire(
        @RequestHeader("Accept-Language") String language,
        @RequestParam("PPF-Rattachements") List<String> rattachements,
        @PathVariable("id-instance") Long idInstance,
        @RequestBody AnnuaireAdressLinePutRequestBody updateBody
    );
}

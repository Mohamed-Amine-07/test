package com.generix.legalreferential.web.rest.fakedata;

import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.fakedata.FakeDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Profile("fakedata")
@RestController
@RequestMapping("/api/v1/fakedata")
@Tag(name = "fake-data", description = "Ajouter/supprimer de Fake Data for tests")
public class FakeData {

    private final FakeDataService fakeDataService;

    private final AddressLineRepository addressLineRepository;
    public final SirenRepository sirenRepository;
    public final SiretRepository siretRepository;
    public final RoutingCodeRepository routingCodeRepository;

    @Autowired
    private EntityManager em;

    public FakeData(
        FakeDataService fakeDataService,
        AddressLineRepository addressLineRepository,
        SirenRepository sirenRepository,
        SiretRepository siretRepository,
        RoutingCodeRepository routingCodeRepository
    ) {
        this.fakeDataService = fakeDataService;
        this.addressLineRepository = addressLineRepository;
        this.sirenRepository = sirenRepository;
        this.siretRepository = siretRepository;
        this.routingCodeRepository = routingCodeRepository;
    }

    @GetMapping("/create")
    @Operation(summary = "Ajouter de Fake Data for tests", description = "Ajouter de Fake Data for tests")
    public ResponseEntity<Boolean> createBigData() {
        this.fakeDataService.createFakeData();
        return ResponseEntity.ok().body(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "Supprimer Fake Data ", description = "Supprimer Fake Data ")
    public ResponseEntity<Boolean> deleteBigData() {
        this.fakeDataService.dropFakeData();
        return ResponseEntity.ok().body(true);
    }
}

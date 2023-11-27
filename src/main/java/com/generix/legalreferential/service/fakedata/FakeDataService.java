package com.generix.legalreferential.service.fakedata;

import com.generix.legalreferential.config.Constants;
import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.repository.SiretRepository;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class FakeDataService {

    private final AddressLineRepository addressLineRepository;
    public final SirenRepository sirenRepository;
    public final SiretRepository siretRepository;
    public final RoutingCodeRepository routingCodeRepository;

    @Autowired
    private EntityManager em;

    public FakeDataService(
        AddressLineRepository addressLineRepository,
        SirenRepository sirenRepository,
        SiretRepository siretRepository,
        RoutingCodeRepository routingCodeRepository
    ) {
        this.addressLineRepository = addressLineRepository;
        this.sirenRepository = sirenRepository;
        this.siretRepository = siretRepository;
        this.routingCodeRepository = routingCodeRepository;
    }

    public void createFakeData() {
        for (int i = 1; i <= 9; i++) {
            if (i <= 3) {
                Siren siren = SirenResourceIT.createEntity();
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AA" + i);
                siren.setOriginInsert(Constants.ORIGIN_INSERT_FAKE);
                Siren sirenSaved = this.sirenRepository.save(siren);
                AddressLine addressLine = AddressLineResourceIT.createEntity();
                addressLine.setAddressLineCode(addressLine.getAddressLineCode() + i);
                addressLine.setFkAddressLineSiren(sirenSaved);
                addressLine.setOriginInsert(Constants.ORIGIN_INSERT_FAKE);
                AddressLine addrSaved = this.addressLineRepository.save(addressLine);
            } else if (i <= 6) {
                Siren siren = SirenResourceIT.createEntity();
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AB" + i);
                siren.setOriginInsert(Constants.ORIGIN_INSERT_FAKE);
                Siren sirenSaved = this.sirenRepository.save(siren);
                List lstTosave = new ArrayList();
                for (int j = 1; j <= 5; j++) {
                    Siret siret = SiretResourceIT.createEntity();
                    siret.siretNum(i + "s" + j);
                    siret.setFkSiretSiren(sirenSaved);
                    siret.setOriginInsert(Constants.ORIGIN_INSERT_FAKE);
                    Siret siretSaved = this.siretRepository.save(siret);
                    AddressLine addressLine = AddressLineResourceIT.createEntity();
                    addressLine.setAddressLineCode(i + addressLine.getAddressLineCode() + j);
                    addressLine.setFkAddressLineSiret(siretSaved);
                    addressLine.setOriginInsert(Constants.ORIGIN_INSERT_FAKE);
                    lstTosave.add(addressLine);
                    //AddressLine addrSaved = this.addressLineRepository.save(addressLine);
                }
                this.addressLineRepository.saveAll(lstTosave);
            } else if (i <= 9) {
                Siren siren = SirenResourceIT.createEntity();
                siren.setSirenNum(String.valueOf(i));
                siren.setCompanyName("AC" + i);
                siren.setOriginInsert(Constants.ORIGIN_INSERT_FAKE);
                Siren sirenSaved = this.sirenRepository.save(siren);
                for (int j = 1; j <= 5; j++) {
                    Siret siret = SiretResourceIT.createEntity();
                    siret.siretNum(i + "ss" + j);
                    siret.setFkSiretSiren(sirenSaved);
                    siret.setOriginInsert(Constants.ORIGIN_INSERT_FAKE);
                    Siret siretSaved = this.siretRepository.save(siret);
                    List lstTosave = new ArrayList();
                    for (int k = 1; k <= 5; k++) {
                        RoutingCode routingCode = RoutingCodeResourceIT.createEntity();
                        routingCode.setRoutingCode("Z" + i + k + j);
                        routingCode.setFkRoutingCodeSiret(siretSaved);
                        routingCode.setOriginInsert(Constants.ORIGIN_INSERT_FAKE);
                        RoutingCode routingSaved = this.routingCodeRepository.save(routingCode);
                        AddressLine addressLine = AddressLineResourceIT.createEntity();
                        addressLine.setAddressLineCode(i + addressLine.getAddressLineCode() + j + "A" + k);
                        addressLine.setPkRoutingCode(routingSaved);
                        addressLine.setOriginInsert(Constants.ORIGIN_INSERT_FAKE);
                        lstTosave.add(addressLine);
                    }
                    this.addressLineRepository.saveAll(lstTosave);
                }
            }
        }
    }

    public void dropFakeData() {
        System.out.println("start drop fake data");
        List<Long> idAddToDelete = this.addressLineRepository.findAllFakeData();
        List<Long> idRouToDelete = this.routingCodeRepository.findAllFakeData();
        List<Long> idSiretToDelete = this.siretRepository.findAllFakeData();
        List<Long> idSirenToDelete = this.sirenRepository.findAllFakeData();
        System.out.println("start drop fake data address");
        this.addressLineRepository.dropAllFakeData(idAddToDelete);
        System.out.println("start drop fake data routing");
        this.routingCodeRepository.dropAllFakeData(idRouToDelete);
        System.out.println("start drop fake data siret");
        this.siretRepository.dropAllFakeData(idSiretToDelete);
        System.out.println("start drop fake data siren");
        this.sirenRepository.dropAllFakeData(idSirenToDelete);
        System.out.println("End drop fake data");
    }
}

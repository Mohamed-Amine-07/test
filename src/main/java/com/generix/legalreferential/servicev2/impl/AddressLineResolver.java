package com.generix.legalreferential.servicev2.impl;

import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.repository.AddressLineRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AddressLineResolver {

  private final AddressLineRepository addressLineRepository;

  public AddressLineResolver(AddressLineRepository addressLineRepository) {
    this.addressLineRepository = addressLineRepository;
  }

  public LocalDate resolveMinEffectBeginDate(Siren siren) {
    // Étape 1 : relation directe Siren → AddressLine
    LocalDate fromSiren = addressLineRepository.findMinByFkAddressLineSiren(siren);
    if (fromSiren != null) {
      return fromSiren;
    }

    // Étape 2 : via Siret → AddressLine
    List<Long> siretIds = siren.getPkSirets()
        .stream()
        .map(Siret::getInstanceID)
        .toList();

    if (!siretIds.isEmpty()) {
      LocalDate fromSiret = addressLineRepository.findMinByFkAddressLineSiretIn(siretIds);
      if (fromSiret != null) {
        return fromSiret;
      }

      // Étape 3 : via RoutingCode des Siret → AddressLine
      List<Long> routingCodeIds = siren.getPkSirets()
          .stream()
          .flatMap(siret -> siret.getPkRoutingCodes()
              .stream())
          .map(RoutingCode::getInstanceID)
          .toList();

      if (!routingCodeIds.isEmpty()) {
        return addressLineRepository.findMinByFkAddressLineRoutingCodeIn(routingCodeIds);
      }
    }

    return null;
  }
}

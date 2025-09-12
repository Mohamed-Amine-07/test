package com.generix.legalreferential.servicev2.mapper;

import com.generix.legalreferential.domain.*;
import com.generix.legalreferential.domain.enumeration.Nature;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.response.*;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.version.*;
import java.lang.reflect.Field;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import org.openapitools.jackson.nullable.JsonNullable;
import org.slf4j.*;
import org.springframework.stereotype.Service;

@Service
public class AnnuaireAddressLineMapperV2 {

    private final AnnuaireSiretMapperV2 annuaireSiretMapperV2;
    private final AnnuaireSirenMapperV2 annuaireSirenMapperV2;
    private final AnnuairePlatformMapperV2 annuairePlatformMapperV2;
    private final AnnuaireRoutingCodeMapperV2 annuaireRoutingCodeMapperV2;

    private final SiretService siretService;
    private final SirenService sirenService;
    private final RoutingCodeService routingCodeService;
    private final PlatformService platformService;

    private final Logger log = LoggerFactory.getLogger(AnnuaireAddressLineMapperV2.class);

    private static final String DATE_PATTERN = "yyyy-MM-dd";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);

    public AnnuaireAddressLineMapperV2(
        AnnuaireSiretMapperV2 annuaireSiretMapperV2,
        AnnuaireSirenMapperV2 annuaireSirenMapperV2,
        AnnuairePlatformMapperV2 annuairePlatformMapperV2,
        AnnuaireRoutingCodeMapperV2 annuaireRoutingCodeMapperV2,
        SiretService siretService,
        SirenService sirenService,
        RoutingCodeService routingCodeService,
        PlatformService platformService
    ) {
        this.annuaireSiretMapperV2 = annuaireSiretMapperV2;
        this.annuaireSirenMapperV2 = annuaireSirenMapperV2;
        this.annuairePlatformMapperV2 = annuairePlatformMapperV2;
        this.annuaireRoutingCodeMapperV2 = annuaireRoutingCodeMapperV2;
        this.siretService = siretService;
        this.sirenService = sirenService;
        this.routingCodeService = routingCodeService;
        this.platformService = platformService;
    }

    public InlineResponse200 addressLineToInlineResponse200(AddressLine addressLine) {
        if (addressLine == null) {
            return null;
        }
        return elaborateInlineResponse200(addressLine);
    }

    public LigneAnnuairePayloadHistoUleEtaRou addressLineToLigneAnnuairePayloadHistoUleEtaRou(AddressLine addressLine) {
        if (addressLine == null) {
            return null;
        }
        return elaborateInLigneAnnuairePayloadHistoUleEtaRou(addressLine);
    }

    public LigneAnnuairePayloadHistoUleEtaRou addressLineToLigneAnnuairePayloadHistoUleEtaRouWithFields(
        AddressLine addressLine,
        List<ChampLigneAnnuaire> fieldsToReturn
    ) {
        if (addressLine == null) {
            return null;
        }

        LigneAnnuairePayloadHistoUleEtaRou ligneAnnuairePayloadHistoUleEtaRou = new LigneAnnuairePayloadHistoUleEtaRou();
        boolean filterActive = fieldsToReturn != null && !fieldsToReturn.isEmpty();

        RoutingCode routingCode = null;
        Siret siret = null;
        Siren siren = null;

        if (addressLine.getFkAddressLineRoutingCode() != null) {
            routingCode = addressLine.getFkAddressLineRoutingCode();
            siret = routingCode.getFkRoutingCodeSiret();
            siren = (siret != null) ? siret.getFkSiretSiren() : null;
        } else if (addressLine.getFkAddressLineSiret() != null) {
            siret = addressLine.getFkAddressLineSiret();
            siren = siret.getFkSiretSiren();
        } else {
            siren = addressLine.getFkAddressLineSiren();
        }

        if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.dateFinEffet)) {
            ligneAnnuairePayloadHistoUleEtaRou.setDateFinEffet(toJsonNullableOrUndefined(addressLine.getEffectEndDate()));
        }
        if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.identifiantAdressage)) {
            ligneAnnuairePayloadHistoUleEtaRou.setIdentifiantAdressage(addressLine.getAddressLineID());
        }
        if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.suffixeAdressage)) {
            ligneAnnuairePayloadHistoUleEtaRou.setSuffixeAdressage(addressLine.getAddressSuffix());
        }
        if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.dateFinEffective)) {
            ligneAnnuairePayloadHistoUleEtaRou.setDateFinEffective(addressLine.getEffectiveEndDate());
        }

        if (
            !filterActive ||
            fieldsToReturn.contains(ChampLigneAnnuaire.idInstance) ||
            fieldsToReturn.contains(ChampLigneAnnuaire.dateDebutEffet) ||
            fieldsToReturn.contains(ChampLigneAnnuaire.dateDefinition) ||
            fieldsToReturn.contains(ChampLigneAnnuaire.creePar)
        ) {
            HistorisationRead historisation = new HistorisationRead();
            if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.idInstance)) {
                historisation.setIdInstance(safeConvertLongToInteger(addressLine.getInstanceID()));
            }
            if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.dateDebutEffet)) {
                historisation.setDateDebutEffet(addressLine.getEffectBeginDate());
            }
            if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.dateDefinition)) {
                historisation.setDateDefinition(convertLocalDateToOffsetDateTime(addressLine.getCreationDate(), ZoneOffset.UTC));
            }
            ligneAnnuairePayloadHistoUleEtaRou.setHistorisation(historisation);
        }

        if (siren != null) {
            if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.siren)) {
                ligneAnnuairePayloadHistoUleEtaRou.setSiren(siren.getSiren());
            }
        }

        if (siret != null) {
            if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.siret)) {
                ligneAnnuairePayloadHistoUleEtaRou.setSiret(siret.getSiret());
            }
        }

        if (routingCode != null) {
            if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.identifiantRoutage)) {
                ligneAnnuairePayloadHistoUleEtaRou.setIdentifiantRoutage(routingCode.getRoutingCodeID());
            }
        }

        if (addressLine.getFkAddressLinePlatform() != null) {
            if (!filterActive || fieldsToReturn.contains(ChampLigneAnnuaire.matriculePlateforme)) {
                LigneAnnuairePayloadHistoUleEtaRouPlateforme platformDTO =
                    annuairePlatformMapperV2.mapPlatformToLigneAnnuairePayloadHistoUleEtaRouPlateforme(
                        addressLine.getFkAddressLinePlatform()
                    );
                if (platformDTO != null) {
                    ligneAnnuairePayloadHistoUleEtaRou.setMatriculePlateforme(platformDTO.getMatriculePlateforme());
                }
            }
        }

        return ligneAnnuairePayloadHistoUleEtaRou;
    }

    public LigneAnnuairePayloadHistoUleEtaRou elaborateInLigneAnnuairePayloadHistoUleEtaRou(AddressLine addressLine) {
        LigneAnnuairePayloadHistoUleEtaRou ligneAnnuairePayloadHistoUleEtaRou = new LigneAnnuairePayloadHistoUleEtaRou();

        ligneAnnuairePayloadHistoUleEtaRou.setDateFinEffet(toJsonNullableOrUndefined(addressLine.getEffectEndDate()));
        ligneAnnuairePayloadHistoUleEtaRou.setIdentifiantAdressage(addressLine.getAddressLineID());
        ligneAnnuairePayloadHistoUleEtaRou.setSuffixeAdressage(addressLine.getAddressSuffix());
        ligneAnnuairePayloadHistoUleEtaRou.setDateFinEffective(addressLine.getEffectiveEndDate());

        HistorisationRead historisation = new HistorisationRead();
        historisation.setIdInstance(safeConvertLongToInteger(addressLine.getInstanceID()));
        historisation.setDateDebutEffet(addressLine.getEffectBeginDate());
        historisation.setDateDefinition(convertLocalDateToOffsetDateTime(addressLine.getCreationDate(), ZoneOffset.UTC));
        historisation.setDateDebutEffet(addressLine.getEffectBeginDate());
        ligneAnnuairePayloadHistoUleEtaRou.setHistorisation(historisation);

        RoutingCode routingCode = null;
        Siret siret = null;
        Siren siren = null;

        if (addressLine.getFkAddressLineRoutingCode() != null) {
            routingCode = addressLine.getFkAddressLineRoutingCode();
            siret = routingCode.getFkRoutingCodeSiret();
            siren = (siret != null) ? siret.getFkSiretSiren() : null;
        } else if (addressLine.getFkAddressLineSiret() != null) {
            siret = addressLine.getFkAddressLineSiret();
            siren = siret.getFkSiretSiren();
        } else {
            siren = addressLine.getFkAddressLineSiren();
        }

        if (siren != null) {
            ligneAnnuairePayloadHistoUleEtaRou.setSiren(siren.getSiren());
            ligneAnnuairePayloadHistoUleEtaRou.setUniteLegale(annuaireSirenMapperV2.mapSirenToUniteLegalePayloadIncluded(siren));
        }

        if (siret != null) {
            ligneAnnuairePayloadHistoUleEtaRou.setSiret(siret.getSiret());
            ligneAnnuairePayloadHistoUleEtaRou.setEtablissement(annuaireSiretMapperV2.mapToEtablissementPayloadIncluded(siret));
        }

        if (routingCode != null) {
            ligneAnnuairePayloadHistoUleEtaRou.setIdentifiantRoutage(routingCode.getRoutingCodeID());
            ligneAnnuairePayloadHistoUleEtaRou.setCodeRoutage(
                annuaireRoutingCodeMapperV2.mapRoutingCodeToLigneAnnuairePayloadHistoUleEtaRouCodeRoutage(routingCode)
            );
        }

        LigneAnnuairePayloadHistoUleEtaRouPlateforme platformDTO =
            annuairePlatformMapperV2.mapPlatformToLigneAnnuairePayloadHistoUleEtaRouPlateforme(addressLine.getFkAddressLinePlatform());
        if (platformDTO != null) {
            ligneAnnuairePayloadHistoUleEtaRou.setMatriculePlateforme(platformDTO.getMatriculePlateforme());
            ligneAnnuairePayloadHistoUleEtaRou.setPlateforme(platformDTO);
        }

        return ligneAnnuairePayloadHistoUleEtaRou;
    }

    public LigneAnnuairePayloadHisto addressLineToLigneAnnuairePayloadHisto(AddressLine addressLine) {
        if (addressLine == null) {
            return null;
        }
        return elaborateInLigneAnnuairePayloadHisto(addressLine);
    }

    public LigneAnnuairePayloadHisto addressLineToLigneAnnuairePayloadHistoWithFields(
        AddressLine addressLine,
        List<ChampLigneAnnuaire> fieldsToReturn
    ) {
        LigneAnnuairePayloadHisto ligneAnnuairePayloadHisto = this.elaborateInLigneAnnuairePayloadHisto(addressLine);

        // Convertit la liste d’enum en noms de champ (strings)
        List<String> fieldNames = Optional.ofNullable(fieldsToReturn)
            .orElse(Collections.emptyList())
            .stream()
            .map(ChampLigneAnnuaire::getValue)
            .toList();

        // Filtrage sur les champs racines
        processFieldsToNull(
            ligneAnnuairePayloadHisto,
            fieldNames,
            Arrays.stream(ChampLigneAnnuaire.values()).map(ChampLigneAnnuaire::getValue).toArray(String[]::new),
            null
        );

        // Filtrage sur l'objet Historisation
        processFieldsToNull(
            ligneAnnuairePayloadHisto.getHistorisation(),
            fieldNames,
            new String[] {
                ChampLigneAnnuaire.idInstance.getValue(),
                ChampLigneAnnuaire.dateDebutEffet.getValue(),
                ChampLigneAnnuaire.dateDefinition.getValue(),
                ChampLigneAnnuaire.creePar.getValue(),
            },
            () -> ligneAnnuairePayloadHisto.setHistorisation(null)
        );

        return ligneAnnuairePayloadHisto;
    }

    public LigneAnnuairePayloadHisto elaborateInLigneAnnuairePayloadHisto(AddressLine addressLine) {
        LigneAnnuairePayloadHisto ligneAnnuairePayloadHisto = new LigneAnnuairePayloadHisto();

        ligneAnnuairePayloadHisto.setDateFinEffet(toJsonNullableOrUndefined(addressLine.getEffectEndDate()));
        ligneAnnuairePayloadHisto.setIdentifiantAdressage(addressLine.getAddressLineID());
        ligneAnnuairePayloadHisto.setSuffixeAdressage(addressLine.getAddressSuffix());
        ligneAnnuairePayloadHisto.setDateFinEffective(addressLine.getEffectiveEndDate());

        HistorisationRead historisation = new HistorisationRead();
        historisation.setIdInstance(safeConvertLongToInteger(addressLine.getInstanceID()));
        historisation.setDateDebutEffet(addressLine.getEffectBeginDate());
        historisation.setDateDefinition(convertLocalDateToOffsetDateTime(addressLine.getCreationDate(), ZoneOffset.UTC));
        historisation.setDateDebutEffet(addressLine.getEffectBeginDate());
        ligneAnnuairePayloadHisto.setHistorisation(historisation);

        RoutingCode routingCode = null;
        Siret siret = null;
        Siren siren = null;

        if (addressLine.getFkAddressLineRoutingCode() != null) {
            routingCode = addressLine.getFkAddressLineRoutingCode();
            siret = routingCode.getFkRoutingCodeSiret();
            siren = (siret != null) ? siret.getFkSiretSiren() : null;
        } else if (addressLine.getFkAddressLineSiret() != null) {
            siret = addressLine.getFkAddressLineSiret();
            siren = siret.getFkSiretSiren();
        } else {
            siren = addressLine.getFkAddressLineSiren();
        }

        if (siren != null) {
            ligneAnnuairePayloadHisto.setSiren(siren.getSiren());
        }

        if (siret != null) {
            ligneAnnuairePayloadHisto.setSiret(siret.getSiret());
        }

        if (routingCode != null) {
            ligneAnnuairePayloadHisto.setIdentifiantRoutage(routingCode.getRoutingCodeID());
        }

        LigneAnnuairePayloadHistoUleEtaRouPlateforme platformDTO =
            annuairePlatformMapperV2.mapPlatformToLigneAnnuairePayloadHistoUleEtaRouPlateforme(addressLine.getFkAddressLinePlatform());
        if (platformDTO != null) {
            ligneAnnuairePayloadHisto.setMatriculePlateforme(platformDTO.getMatriculePlateforme());
        }

        return ligneAnnuairePayloadHisto;
    }

    public InlineResponse200 elaborateInlineResponse200(AddressLine addressLine) {
        InlineResponse200 inlineResponse200 = new InlineResponse200();

        inlineResponse200.setDateFinEffet(toJsonNullableOrUndefined(addressLine.getEffectEndDate()));
        inlineResponse200.setIdentifiantAdressage(addressLine.getAddressLineID());
        inlineResponse200.setSuffixeAdressage(addressLine.getAddressSuffix());
        inlineResponse200.setDateFinEffective(addressLine.getEffectiveEndDate());

        HistorisationRead historisation = new HistorisationRead();
        historisation.setIdInstance(safeConvertLongToInteger(addressLine.getInstanceID()));
        historisation.setDateDebutEffet(addressLine.getEffectBeginDate());
        inlineResponse200.setHistorisation(historisation);

        RoutingCode routingCode = null;
        Siret siret = null;
        Siren siren = null;

        if (addressLine.getFkAddressLineRoutingCode() != null) {
            routingCode = addressLine.getFkAddressLineRoutingCode();
            siret = routingCode.getFkRoutingCodeSiret();
            siren = (siret != null) ? siret.getFkSiretSiren() : null;
        } else if (addressLine.getFkAddressLineSiret() != null) {
            siret = addressLine.getFkAddressLineSiret();
            siren = siret.getFkSiretSiren();
        } else {
            siren = addressLine.getFkAddressLineSiren();
        }

        if (siren != null) {
            inlineResponse200.setSiren(siren.getSiren());
        }

        if (siret != null) {
            inlineResponse200.setSiret(siret.getSiret());
        }

        if (routingCode != null) {
            inlineResponse200.setIdentifiantRoutage(routingCode.getRoutingCodeID());
        }

        LigneAnnuairePayloadHistoUleEtaRouPlateforme platformDTO =
            annuairePlatformMapperV2.mapPlatformToLigneAnnuairePayloadHistoUleEtaRouPlateforme(addressLine.getFkAddressLinePlatform());
        if (platformDTO != null) {
            inlineResponse200.setMatriculePlateforme(platformDTO.getMatriculePlateforme());
        }

        return inlineResponse200;
    }

    public static JsonNullable<LocalDate> toJsonNullableOrUndefined(LocalDate date) {
        return date != null ? JsonNullable.of(date) : JsonNullable.undefined();
    }

    public Integer safeConvertLongToInteger(Long value) {
        if (value == null) return null;
        if (value < Integer.MIN_VALUE || value > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Long value " + value + " out of Integer range");
        }
        return value.intValue();
    }

    public static OffsetDateTime convertLocalDateToOffsetDateTime(LocalDate localDate, ZoneOffset offset) {
        if (localDate == null) {
            return null;
        }
        return localDate.atStartOfDay().atOffset(offset);
    }

    public InlineResponse200 addressLineToInlineResponse200WithFields(
        AddressLine addressLine,
        List<ChampLigneAnnuaire> fieldsToReturn,
        List<AddressLineInclureFields> fieldsToInclude
    ) {
        InlineResponse200 inlineResponse200 = this.elaborateInlineResponse200(addressLine);

        if (fieldsToReturn != null) {
            List<String> fieldNames = Optional.ofNullable(fieldsToReturn)
                .orElse(Collections.emptyList())
                .stream()
                .map(ChampLigneAnnuaire::getValue)
                .toList();

            // Champs racine
            processFieldsToNull(
                inlineResponse200,
                fieldNames,
                Arrays.stream(ChampLigneAnnuaire.values()).map(ChampLigneAnnuaire::getValue).toArray(String[]::new),
                null
            );

            // Champs historisation
            processFieldsToNull(
                inlineResponse200.getHistorisation(),
                fieldNames,
                new String[] {
                    ChampLigneAnnuaire.idInstance.getValue(),
                    ChampLigneAnnuaire.dateDebutEffet.getValue(),
                    ChampLigneAnnuaire.dateDefinition.getValue(),
                    ChampLigneAnnuaire.creePar.getValue(),
                },
                () -> inlineResponse200.setHistorisation(null)
            );
        }
        RoutingCode routingCode = null;
        Siret siret = null;
        Siren siren = null;

        if (addressLine.getFkAddressLineRoutingCode() != null) {
            routingCode = addressLine.getFkAddressLineRoutingCode();
            siret = routingCode.getFkRoutingCodeSiret();
            siren = (siret != null) ? siret.getFkSiretSiren() : null;
        } else if (addressLine.getFkAddressLineSiret() != null) {
            siret = addressLine.getFkAddressLineSiret();
            siren = siret.getFkSiretSiren();
        } else {
            siren = addressLine.getFkAddressLineSiren();
        }

        if (fieldsToInclude != null && fieldsToInclude.contains(AddressLineInclureFields.SIRET)) {
            inlineResponse200.setEtablissement(annuaireSiretMapperV2.mapToEtablissementPayloadIncluded(siret));
        }
        if (fieldsToInclude != null && fieldsToInclude.contains(AddressLineInclureFields.CODEROUTAGE)) {
            inlineResponse200.setCodeRoutage(
                annuaireRoutingCodeMapperV2.mapRoutingCodeToLigneAnnuairePayloadHistoUleEtaRouCodeRoutage(routingCode)
            );
        }
        if (fieldsToInclude != null && fieldsToInclude.contains(AddressLineInclureFields.SIREN)) {
            inlineResponse200.setUniteLegale(annuaireSirenMapperV2.mapSirenToUniteLegalePayloadIncluded(siren));
        }
        if (fieldsToInclude != null && fieldsToInclude.contains(AddressLineInclureFields.PLATEFORME)) {
            inlineResponse200.setPlateforme(
                annuairePlatformMapperV2.mapPlatformToLigneAnnuairePayloadHistoUleEtaRouPlateforme(addressLine.getFkAddressLinePlatform())
            );
        }

        return inlineResponse200;
    }

    public AddressLineDTO createAdresseLineDtoFromPPF(
        LigneAnnuairePost201Response LigneAnnuairePost201Response,
        CreateLigneAnnuaireBody createLigneAnnuaireBody
    ) {
        AddressLineDTO addressLineDTO = new AddressLineDTO();
        String currentUser = SecurityUtils.getCurrentUserLogin().orElse(null);
        addressLineDTO.setInstanceID(LigneAnnuairePost201Response.getIdInstance().longValue());
        addressLineDTO.setAddressLineID(LigneAnnuairePost201Response.getIdentifiantAdressage());
        addressLineDTO.setEffectBeginDate(
            LocalDate.parse(createLigneAnnuaireBody.getPeriodeEffet().getDateDebutEffet().toString(), formatter)
        );
        addressLineDTO.setEffectEndDate(
            createLigneAnnuaireBody.getPeriodeEffet().getDateFinEffet().isPresent()
                ? LocalDate.parse(createLigneAnnuaireBody.getPeriodeEffet().getDateFinEffet().get().toString(), formatter)
                : null
        );
        addressLineDTO.setAddressSuffix(createLigneAnnuaireBody.getInformationAdressage().getSuffixeAdressage());
        addressLineDTO.setCreationDate(LocalDate.now());
        addressLineDTO.setCreationBy(currentUser);
        addressLineDTO.setFkAddressLinePlatform(
            platformService.findByMatricule(createLigneAnnuaireBody.getInformationAdressage().getMatriculePlateforme()).orElse(null)
        );
        CreateLigneAnnuaireBodyInformationAdressage informationAdressage = createLigneAnnuaireBody.getInformationAdressage();
        if (informationAdressage.getIdentifiantRoutage() != null) {
            addressLineDTO.setFkAddressLineRoutingCode(
                routingCodeService
                    .findLatestActiveRoutingCodeAndSiret(informationAdressage.getIdentifiantRoutage(), informationAdressage.getSiret())
                    .orElse(null)
            );
        } else if (informationAdressage.getSiret() != null) {
            addressLineDTO.setFkAddressLineSiret(siretService.findLatestActiveSiret(informationAdressage.getSiret()).orElse(null));
        } else if (informationAdressage.getSiren() != null) {
            addressLineDTO.setFkAddressLineSiren(sirenService.findLatestActiveSiren(informationAdressage.getSiren()).orElse(null));
        }
        addressLineDTO.setLastModificationDate(Instant.now());
        addressLineDTO.setModifiedBy(currentUser);
        addressLineDTO.setNature(Nature.D);
        return addressLineDTO;
    }

    private <T> void processFieldsToNull(T dto, List<String> fieldsToReturn, String[] allPossibleFields, Runnable nullSetter) {
        List<String> fieldsToBeNull = Arrays.stream(allPossibleFields).filter(field -> !fieldsToReturn.contains(field)).toList();

        if (nullSetter != null && fieldsToBeNull.size() == allPossibleFields.length) {
            nullSetter.run();
        } else {
            setFieldsToNull(dto, fieldsToBeNull);
        }
    }

    private <T> void setFieldsToNull(T dto, List<String> fieldsToBeNull) {
        if (dto != null) {
            fieldsToBeNull.forEach(field -> {
                try {
                    Field prop = getFieldFromHierarchy(dto.getClass(), field);
                    if (prop != null) {
                        prop.setAccessible(true);
                        prop.set(dto, null);
                    } else {
                        log.warn("Champ non trouvé : {} dans {}", field, dto.getClass().getSimpleName());
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Impossible de modifier le champ : " + field, e);
                }
            });
        }
    }

    private Field getFieldFromHierarchy(Class<?> clazz, String fieldName) {
        while (clazz != null) {
            try {
                return clazz.getDeclaredField(fieldName);
            } catch (NoSuchFieldException e) {
                clazz = clazz.getSuperclass();
            }
        }
        return null;
    }
}

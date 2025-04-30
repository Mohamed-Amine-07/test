package com.generix.legalreferential.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.domain.enumeration.Operation;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.*;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAdressageDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.CodeRoutageRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.LigneAnnuaireRequestDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.zalando.problem.Status;

@ExtendWith(MockitoExtension.class)
class ExtentionFlux13ValidatorServiceImplTest {

    @Mock
    private ValidatorService validatorService;

    @Mock
    private AddressLineService addressLineService;

    @Mock
    private SirenService sirenService;

    @Mock
    private SiretService siretService;

    @Mock
    private RoutingCodeService routingCodeService;

    @InjectMocks
    private ExtentionFlux13ValidatorServiceImpl validatorServiceImpl;

    private AnnuaireActualisationRequestDTO dto;
    private LigneAnnuaireRequestDTO ligneAnnuaire;
    private InformationAdressageDTO infoAdressage;
    private PeriodeEffetDTO periodeEffet;
    private SirenDTO sirenDTO;
    private SiretDTO siretDTO;
    private RoutingCodeDTO routingCodeDTO;

    @BeforeEach
    void setUp() {
        dto = new AnnuaireActualisationRequestDTO();
        CodeRoutageRequestDTO codeRoutage = new CodeRoutageRequestDTO();
        ligneAnnuaire = new LigneAnnuaireRequestDTO();
        infoAdressage = new InformationAdressageDTO();
        periodeEffet = new PeriodeEffetDTO();
        sirenDTO = new SirenDTO();
        siretDTO = new SiretDTO();
        routingCodeDTO = new RoutingCodeDTO();

        sirenDTO.setInstanceID(1L);

        siretDTO.setInstanceID(1L);
        siretDTO.setFkSiretSiren(sirenDTO);
        siretDTO.setSiret("12345678900012");

        routingCodeDTO.setInstanceID(1L);
        routingCodeDTO.setFkRoutingCodeSiret(siretDTO);
        routingCodeDTO.setRoutingCodeID("ROUTE123");

        codeRoutage.setSiret("12345678900012");
        codeRoutage.setIdentifiantRoutage("ROUTE123");
        codeRoutage.setEtatAdministratif(Statut.A);

        infoAdressage.setSiren("123456789");
        infoAdressage.setSiret("12345678900012");
        infoAdressage.setIdentifiantRoutage("ROUTE123");
        infoAdressage.setMatriculePlateforme("PLATEFORME1");
        periodeEffet.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet.setDateFinEffet(LocalDate.now().plusDays(1).toString());
        ligneAnnuaire.setInformationAdressage(infoAdressage);
        ligneAnnuaire.setPeriodeEffet(periodeEffet);
        ligneAnnuaire.setOperation(Operation.Creation);

        List<CodeRoutageRequestDTO> codesRoutage = new ArrayList<>();
        codesRoutage.add(codeRoutage);
        List<LigneAnnuaireRequestDTO> lignesAdressage = new ArrayList<>();
        lignesAdressage.add(ligneAnnuaire);
        dto.setCodesRoutage(codesRoutage);
        dto.setLignesAdressage(lignesAdressage);
    }

    @Test
    void validateCodeRoutageRequestDTO_SiretNotActive_ThrowsException() {
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.empty());

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "codesRoutage[0].siret : Il n'existe pas de Siret actif avec la valeur siret donnée.",
            exception.getDetail()
        );
    }

    @Test
    void validateCodeRoutageRequestDTO_DuplicateRoutingCode_ThrowsException() {
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(siretDTO));

        CodeRoutageRequestDTO duplicateCode = new CodeRoutageRequestDTO();
        duplicateCode.setSiret("12345678900012");
        duplicateCode.setIdentifiantRoutage("ROUTE123");
        dto.getCodesRoutage().add(duplicateCode);

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(
            "codesRoutage[0] : Il existe déjà un autre RoutingCode dans la liste fourni avec le même siret et identifiantRoutage.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_SiretAndSuffixeCoexist_ThrowsException() {
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(siretDTO));

        infoAdressage.setSuffixeAdressage("SUFFIX1");
        when(validatorService.isSiretAndSuffixeCoexist("12345678900012", "SUFFIX1")).thenReturn(true);

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0].informationAdressage : Un Suffixe d'addressage ne peut être indiqué dans une maille d'adressage lorsque le champ Siret est renseigné",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_SiretDoesNotStartWithSiren_ThrowsException() {
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(siretDTO));

        infoAdressage.setSiret("98765432100012");
        when(validatorService.isSiretStartsWithSiren("123456789", "98765432100012")).thenReturn(false);

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0].informationAdressage.siret : Le numéro Siret doit commencer par le Siren spécifié.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_RoutingCodeWithoutSiret_ThrowsException() {
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(siretDTO));

        infoAdressage.setSiret("");
        when(validatorService.isRoutingCodeExistWithoutSiret("", "ROUTE123")).thenReturn(true);

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0].informationAdressage : Le Code Routage ne doit pas exister sans un Siret.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_InvalidDateRangeCreation_ThrowsException() {
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(siretDTO));
        when(validatorService.isSiretStartsWithSiren(anyString(), anyString())).thenReturn(true);

        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(false);

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0].periodeEffet : En cas de création la période d'effet doit vérifier la condition Aujourd'hui <= dateDebutEffet < dateFinEffet.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_InvalidDateRangeAnnulation_ThrowsException() {
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(siretDTO));
        when(validatorService.isSiretStartsWithSiren(anyString(), anyString())).thenReturn(true);

        when(validatorService.isDateRangeValidAndGreaterThenToday(anyString(), anyString())).thenReturn(false);
        ligneAnnuaire.setOperation(Operation.Annulation);

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0].periodeEffet : En cas d'annulation la période d'effet doit vérifier la condition Aujourd'hui < dateDebutEffet.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_DuplicateAddressLine_ThrowsException() {
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);
        when(validatorService.isSiretStartsWithSiren(anyString(), anyString())).thenReturn(true);
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(siretDTO));

        LigneAnnuaireRequestDTO duplicateLigne = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO duplicateInfo = new InformationAdressageDTO();
        PeriodeEffetDTO duplicatePeriode = new PeriodeEffetDTO();
        duplicateInfo.setSiren("123456789");
        duplicateInfo.setSiret("12345678900012");
        duplicateInfo.setIdentifiantRoutage("ROUTE123");
        duplicateInfo.setMatriculePlateforme("PLATEFORME1");
        duplicatePeriode.setDateDebutEffet(LocalDate.now().toString());
        duplicateLigne.setInformationAdressage(duplicateInfo);
        duplicateLigne.setPeriodeEffet(duplicatePeriode);
        duplicateLigne.setOperation(Operation.Creation);
        dto.getLignesAdressage().add(duplicateLigne);

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0] : Il existe déjà un autre adresse line dans la liste fourni pour la période et la combinaison de celle ci.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_PlatformNotPresent_ThrowsException() {
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(siretDTO));
        when(validatorService.isSiretStartsWithSiren(anyString(), anyString())).thenReturn(true);
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);

        when(validatorService.isPlatformPresent("PLATEFORME1")).thenReturn(false);

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0].informationAdressage.matriculePlateforme : Il n'existe pas de plateforme avec la valeur matriculePlateforme donnée.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_SirenNotActive_ThrowsException() {
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(siretDTO));
        when(validatorService.isSiretStartsWithSiren(anyString(), anyString())).thenReturn(true);
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);
        when(validatorService.isPlatformPresent(anyString())).thenReturn(true);

        when(sirenService.findLatestActiveSiren("123456789")).thenReturn(Optional.empty());

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0].informationAdressage.siren : Il n'existe pas de Siren actif avec la valeur siren donnée.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_SiretNotRelatedToSiren_ThrowsException() {
        when(validatorService.isSiretStartsWithSiren(anyString(), anyString())).thenReturn(true);
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);
        when(validatorService.isPlatformPresent(anyString())).thenReturn(true);

        SirenDTO differentSiren = new SirenDTO();
        differentSiren.setInstanceID(2L);
        siretDTO.setFkSiretSiren(differentSiren);
        when(sirenService.findLatestActiveSiren("123456789")).thenReturn(Optional.of(sirenDTO));
        when(siretService.findLatestActiveSiret("12345678900012")).thenReturn(Optional.of(siretDTO));

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0].informationAdressage.siret : Le SIRET fourni ne correspond pas au SIREN indiqué.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_RoutingCodeNotActive_ThrowsException() {
        when(validatorService.isSiretStartsWithSiren(anyString(), anyString())).thenReturn(true);
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);
        when(validatorService.isPlatformPresent(anyString())).thenReturn(true);

        when(sirenService.findLatestActiveSiren("123456789")).thenReturn(Optional.of(sirenDTO));
        when(siretService.findLatestActiveSiret("12345678900012")).thenReturn(Optional.of(siretDTO));
        when(routingCodeService.findByRoutingCodeIDAndSiret("ROUTE123", "12345678900012")).thenReturn(Optional.empty());
        dto.setCodesRoutage(new ArrayList<>()); // Empty codesRoutage list

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0].informationAdressage.identifiantRoutage : Il n'existe pas de RoutingCode actif ni dans la base de donnée ni dans la liste codesRoutage fournie avec la valeur identifiantRoutage donnée.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_CreationAddressLineExists_ThrowsException() {
        when(validatorService.isSiretStartsWithSiren(anyString(), anyString())).thenReturn(true);
        when(validatorService.isDateRangeValidAndGreaterOrEqualToday(anyString(), anyString())).thenReturn(true);
        when(validatorService.isPlatformPresent(anyString())).thenReturn(true);

        when(sirenService.findLatestActiveSiren(anyString())).thenReturn(Optional.of(sirenDTO));
        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(siretDTO));
        when(routingCodeService.findByRoutingCodeIDAndSiret(anyString(), anyString())).thenReturn(Optional.of(routingCodeDTO));

        when(
            validatorService.isAddressLineExists(
                infoAdressage.getSiren(),
                infoAdressage.getSuffixeAdressage(),
                infoAdressage.getSiret(),
                infoAdressage.getIdentifiantRoutage(),
                infoAdressage.getMatriculePlateforme(),
                periodeEffet.getDateDebutEffet(),
                periodeEffet.getDateFinEffet()
            )
        )
            .thenReturn(true);

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(Status.BAD_REQUEST, exception.getStatus());
        Assertions.assertEquals(
            "lignesAdressage[0].informationAdressage.identifiantRoutage : La ligne d'adresse doit être unique pour la période et la combinaison données.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_ModificationAddressLineNotExists_ThrowsException() {
        when(validatorService.isSiretStartsWithSiren(anyString(), anyString())).thenReturn(true);
        when(validatorService.isPlatformPresent(anyString())).thenReturn(true);

        ligneAnnuaire.setOperation(Operation.Modification);
        when(sirenService.findLatestActiveSiren("123456789")).thenReturn(Optional.of(sirenDTO));
        when(siretService.findLatestActiveSiret("12345678900012")).thenReturn(Optional.of(siretDTO));
        when(routingCodeService.findByRoutingCodeIDAndSiret("ROUTE123", "12345678900012")).thenReturn(Optional.of(routingCodeDTO));
        when(
            addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
                infoAdressage.getSiren(),
                periodeEffet.getDateDebutEffet(),
                infoAdressage.getSiret(),
                infoAdressage.getIdentifiantRoutage(),
                infoAdressage.getSuffixeAdressage()
            )
        )
            .thenReturn(Optional.empty());

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(
            "lignesAdressage[0] : On ne peut pas modifier une ligne d'adresse qui n'existe pas.",
            exception.getDetail()
        );
    }

    @Test
    void validateLigneAnnuaireRequestDTO_AnnulationAddressLineNotExists_ThrowsException() {
        when(validatorService.isSiretStartsWithSiren(anyString(), anyString())).thenReturn(true);
        when(validatorService.isPlatformPresent(anyString())).thenReturn(true);

        ligneAnnuaire.setOperation(Operation.Annulation);
        when(sirenService.findLatestActiveSiren("123456789")).thenReturn(Optional.of(sirenDTO));
        when(siretService.findLatestActiveSiret("12345678900012")).thenReturn(Optional.of(siretDTO));
        when(routingCodeService.findByRoutingCodeIDAndSiret("ROUTE123", "12345678900012")).thenReturn(Optional.of(routingCodeDTO));
        when(
            addressLineService.findBySirenDateDebutEffetSiretIdentiRoutageSuffix(
                infoAdressage.getSiren(),
                periodeEffet.getDateDebutEffet(),
                infoAdressage.getSiret(),
                infoAdressage.getIdentifiantRoutage(),
                infoAdressage.getSuffixeAdressage()
            )
        )
            .thenReturn(Optional.empty());
        when(validatorService.isDateRangeValidAndGreaterThenToday(anyString(), anyString())).thenReturn(true);

        AnnuaireException exception = assertThrows(
            AnnuaireException.class,
            () -> validatorServiceImpl.validateAnnuaireActualisationRequestDTO(dto)
        );

        Assertions.assertEquals(
            "lignesAdressage[0] : On ne peut pas supprimer une ligne d'adresse qui n'existe pas.",
            exception.getDetail()
        );
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_NullAdd1_ReturnsTrue() {
        Assertions.assertTrue(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(null, ligneAnnuaire));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_NullAdd2_ReturnsTrue() {
        Assertions.assertTrue(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, null));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_OverlappingDatesMatchingIdentifiantRoutage_ReturnsTrue() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret("12345678900012");
        infoAdressage2.setIdentifiantRoutage("ROUTE123");
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(2).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        Assertions.assertTrue(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_OverlappingDatesMatchingSiret_ReturnsTrue() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret("12345678900012");
        infoAdressage2.setIdentifiantRoutage(null);
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(2).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        infoAdressage.setIdentifiantRoutage(null);

        Assertions.assertTrue(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_OverlappingDatesMatchingSiren_ReturnsTrue() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret(null);
        infoAdressage2.setIdentifiantRoutage(null);
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(2).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        infoAdressage.setSiret(null);
        infoAdressage.setIdentifiantRoutage(null);
        Assertions.assertTrue(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_OverlappingDatesMatchingSuffixe_ReturnsTrue() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret(null);
        infoAdressage2.setIdentifiantRoutage(null);
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage("SUFFIX1");
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(2).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        infoAdressage.setSiret(null);
        infoAdressage.setIdentifiantRoutage(null);
        infoAdressage.setSuffixeAdressage("SUFFIX1");

        Assertions.assertTrue(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_NonOverlappingDatesMatchingIdentifiers_ReturnsFalse() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret("12345678900012");
        infoAdressage2.setIdentifiantRoutage("ROUTE123");
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().plusDays(2).toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(3).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        Assertions.assertFalse(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_OverlappingDatesNonMatchingIdentifiantRoutage_ReturnsFalse() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret("12345678900012");
        infoAdressage2.setIdentifiantRoutage("ROUTE456");
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(2).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        Assertions.assertFalse(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_OverlappingDatesNonMatchingSiret_ReturnsFalse() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret("98765432100012");
        infoAdressage2.setIdentifiantRoutage(null);
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(2).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        infoAdressage.setIdentifiantRoutage(null);

        Assertions.assertFalse(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_OverlappingDatesNonMatchingSiren_ReturnsFalse() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("987654321");
        infoAdressage2.setSiret(null);
        infoAdressage2.setIdentifiantRoutage(null);
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(2).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        infoAdressage.setSiret(null);
        infoAdressage.setIdentifiantRoutage(null);

        Assertions.assertFalse(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_OverlappingDatesNonMatchingSuffixe_ReturnsFalse() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret(null);
        infoAdressage2.setIdentifiantRoutage(null);
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage("SUFFIX2");
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(2).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        infoAdressage.setSiret(null);
        infoAdressage.setIdentifiantRoutage(null);
        infoAdressage.setSuffixeAdressage("SUFFIX1");

        Assertions.assertFalse(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_SameStartDateMatchingIdentifiers_ReturnsTrue() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret("12345678900012");
        infoAdressage2.setIdentifiantRoutage("ROUTE123");
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(1).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        Assertions.assertTrue(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_NoEndDatesMatchingIdentifiers_ReturnsTrue() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret("12345678900012");
        infoAdressage2.setIdentifiantRoutage("ROUTE123");
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(null);
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        periodeEffet.setDateFinEffet(null);

        Assertions.assertTrue(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_OneEndDateEmptyMatchingIdentifiers_ReturnsTrue() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren("123456789");
        infoAdressage2.setSiret("12345678900012");
        infoAdressage2.setIdentifiantRoutage("ROUTE123");
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(null);
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        Assertions.assertTrue(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }

    @Test
    void compareTwoLigneAnnuaireRequestDTO_AllIdentifiersEmpty_ReturnsFalse() {
        LigneAnnuaireRequestDTO ligneAnnuaire2 = new LigneAnnuaireRequestDTO();
        InformationAdressageDTO infoAdressage2 = new InformationAdressageDTO();
        PeriodeEffetDTO periodeEffet2 = new PeriodeEffetDTO();

        infoAdressage2.setSiren(null);
        infoAdressage2.setSiret(null);
        infoAdressage2.setIdentifiantRoutage(null);
        infoAdressage2.setMatriculePlateforme("PLATEFORME1");
        infoAdressage2.setSuffixeAdressage(null);
        periodeEffet2.setDateDebutEffet(LocalDate.now().toString());
        periodeEffet2.setDateFinEffet(LocalDate.now().plusDays(2).toString());
        ligneAnnuaire2.setInformationAdressage(infoAdressage2);
        ligneAnnuaire2.setPeriodeEffet(periodeEffet2);
        ligneAnnuaire2.setOperation(Operation.Creation);

        infoAdressage.setSiren(null);
        infoAdressage.setSiret(null);
        infoAdressage.setIdentifiantRoutage(null);
        infoAdressage.setSuffixeAdressage(null);

        Assertions.assertFalse(validatorServiceImpl.compareTwoLigneAnnuaireRequestDTO(ligneAnnuaire, ligneAnnuaire2));
    }
}

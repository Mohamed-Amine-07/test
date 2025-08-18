package com.generix.legalreferential.servicev2.validation;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.version.SiretService;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ExtentionFlux13RoutingCodeValidatorTest {

    private SiretService siretService;
    private ExtentionFlux13RoutingCodeValidator validator;

    @BeforeEach
    void setup() {
        siretService = mock(SiretService.class);
        validator = new ExtentionFlux13RoutingCodeValidator(siretService);
    }

    @Test
    void shouldPassValidation_whenSiretExistsAndNoDuplicates() {
        String siret = "12345678900011";
        String identifiantRoutage = "ROUTAGE1";

        CreateCodeRoutageBody code = createCode(siret, identifiantRoutage);
        List<CreateCodeRoutageBody> all = List.of(code);

        when(siretService.findLatestActiveSiret(siret)).thenReturn(Optional.of(mock(SiretDTO.class)));

        validator.validate(code, 0, all);

        verify(siretService).findLatestActiveSiret(siret);
    }

    @Test
    void shouldThrowException_whenSiretDoesNotExist() {
        String siret = "12345678900011";

        CreateCodeRoutageBody code = createCode(siret, "ROUTAGE1");
        List<CreateCodeRoutageBody> all = List.of(code);

        when(siretService.findLatestActiveSiret(siret)).thenReturn(Optional.empty());

        AnnuaireException ex = assertThrows(AnnuaireException.class, () -> {
            validator.validate(code, 0, all);
        });

        verify(siretService).findLatestActiveSiret(siret);
        assert ex.getMessage().contains("siret");
    }

    @Test
    void shouldThrowException_whenDuplicateRoutingCodeInList() {
        String siret = "12345678900011";
        String identifiantRoutage = "ROUTAGE1";

        CreateCodeRoutageBody code1 = createCode(siret, identifiantRoutage);
        CreateCodeRoutageBody code2 = createCode(siret, identifiantRoutage);
        List<CreateCodeRoutageBody> all = List.of(code1, code2);

        when(siretService.findLatestActiveSiret(anyString())).thenReturn(Optional.of(mock(SiretDTO.class)));

        AnnuaireException ex = assertThrows(AnnuaireException.class, () -> {
            validator.validate(code1, 0, all);
        });

        assert ex.getMessage().contains("RoutingCode");
    }

    private CreateCodeRoutageBody createCode(String siret, String identifiantRoutage) {
        CreateCodeRoutageBody code = mock(CreateCodeRoutageBody.class);
        when(code.getSiret()).thenReturn(siret);
        when(code.getIdentifiantRoutage()).thenReturn(identifiantRoutage);
        return code;
    }
}

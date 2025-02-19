package com.generix.legalreferential.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import com.generix.legalreferential.service.ExtentionFlux13ValidatorService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.CodeRoutageRequestDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ExtentionFlux13ValidatorServiceImplTest {
    //    @InjectMocks
    //    private ExtentionFlux13ValidatorService extentionFlux13ValidatorService;
    //
    //    @Mock
    //    private SiretService siretService;
    //
    //    @Test
    //    void validateCodeRoutageRequestDTO_ShouldThrowException_WhenSiretNotFound() {
    //        AnnuaireActualisationRequestDTO dto = new AnnuaireActualisationRequestDTO();
    //        CodeRoutageRequestDTO codeRoutageRequestDTO = new CodeRoutageRequestDTO();
    //        codeRoutageRequestDTO.setSiret("12345678901234");
    //        List<CodeRoutageRequestDTO> codesRoutage = List.of(codeRoutageRequestDTO);
    //        dto.setCodesRoutage(codesRoutage);
    //
    //        when(siretService.findLatestActiveSiret("12345678901234")).thenReturn(Optional.empty());
    //
    //        AnnuaireException exception = assertThrows(AnnuaireException.class,
    //            () -> extentionFlux13ValidatorService.validateAnnuaireActualisationRequestDTO(dto));
    //
    //        assertEquals("codesRoutage[0].siret : Il n'existe pas de Siret actif avec la valeur siret donnée.", exception.getDetail());
    //    }
    //
    //    @Test
    //    void validateCodeRoutageRequestDTO_ShouldThrowException_WhenDuplicateRoutingCodeExists() {
    //        CodeRoutageRequestDTO dto1 = new CodeRoutageRequestDTO();
    //        dto1.setSiret("12345678901234");
    //        dto1.setIdentifiantRoutage("RC1");
    //
    //        CodeRoutageRequestDTO dto2 = new CodeRoutageRequestDTO();
    //        dto2.setSiret("12345678901234");
    //        dto2.setIdentifiantRoutage("RC1");
    //
    //        List<CodeRoutageRequestDTO> codesRoutage = List.of(dto1, dto2);
    //
    //        when(siretService.findLatestActiveSiret("12345678901234")).thenReturn(Optional.of(new SiretDTO()));
    //
    //        AnnuaireException exception = assertThrows(AnnuaireException.class,
    //            () -> yourService.validateCodeRoutageRequestDTO(dto1, 0, codesRoutage));
    //
    //        assertEquals("codesRoutage[0] : Il existe déjà un autre RoutingCode dans la liste fourni avec le même siret et identifiantRoutage.",
    //            exception.getDetail());
    //    }
    //
    //    @Test
    //    void validateCodeRoutageRequestDTO_ShouldPass_WhenValid() {
    //        CodeRoutageRequestDTO dto = new CodeRoutageRequestDTO();
    //        dto.setSiret("12345678901234");
    //        dto.setIdentifiantRoutage("RC1");
    //
    //        List<CodeRoutageRequestDTO> codesRoutage = List.of(dto);
    //
    //        when(siretService.findLatestActiveSiret("12345678901234")).thenReturn(Optional.of(new SiretDTO()));
    //
    //        assertDoesNotThrow(() -> yourService.validateCodeRoutageRequestDTO(dto, 0, codesRoutage));
    //    }
}

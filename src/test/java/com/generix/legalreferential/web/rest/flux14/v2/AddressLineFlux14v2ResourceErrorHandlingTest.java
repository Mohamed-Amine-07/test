package com.generix.legalreferential.web.rest.flux14.v2;

import com.generix.legalreferential.dtov2.flux14v2.AddressLinePutRequest;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.flux14v2.AddressLineFlux14v2Service;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.zalando.problem.Status;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;

@ExtendWith(MockitoExtension.class)
class AddressLineFlux14v2ResourceErrorHandlingTest {

    @Mock
    private AddressLineFlux14v2Service addressLineFlux14v2Service;

    private AddressLineFlux14v2Resource addressLineFlux14v2Resource;

    @BeforeEach
    void setUp() {
        addressLineFlux14v2Resource = new AddressLineFlux14v2Resource(addressLineFlux14v2Service);
    }

    @Test
    void shouldRethrowAnnuaireException() {
        // Given
        AddressLinePutRequest request = new AddressLinePutRequest();
        request.setIdInstance(123);

        AnnuaireException annuaireException = new AnnuaireException(
            "Le SIREN destinataire ne peut pas être nul",
            "AddressLine",
            "SIREN_DESTINATAIRE_NULL",
            Status.BAD_REQUEST
        );

        doThrow(annuaireException).when(addressLineFlux14v2Service).updateAddressLine(any());

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Resource.putLigneAdressage("test-request-id", request))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Le SIREN destinataire ne peut pas être nul");
    }

    @Test
    void shouldWrapUnexpectedExceptionInAnnuaireException() {
        // Given
        AddressLinePutRequest request = new AddressLinePutRequest();
        request.setIdInstance(123);

        RuntimeException unexpectedException = new RuntimeException("Unexpected database error");
        doThrow(unexpectedException).when(addressLineFlux14v2Service).updateAddressLine(any());

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Resource.putLigneAdressage("test-request-id", request))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("Erreur inattendue lors du traitement de la ligne d'adressage");
    }

    @Test
    void shouldThrowAnnuaireExceptionForNullIdInstance() {
        // Given
        AddressLinePutRequest request = new AddressLinePutRequest();
        request.setIdInstance(null); // Missing required field

        // When & Then
        assertThatThrownBy(() -> addressLineFlux14v2Resource.putLigneAdressage("test-request-id", request))
            .isInstanceOf(AnnuaireException.class)
            .hasMessageContaining("L'identifiant d'instance ne peut pas être nul");
    }
}

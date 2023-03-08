package com.byzaneo.generix.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.byzaneo.generix.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RecipientSirenDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RecipientSirenDTO.class);
        RecipientSirenDTO recipientSirenDTO1 = new RecipientSirenDTO();
        recipientSirenDTO1.setId(1L);
        RecipientSirenDTO recipientSirenDTO2 = new RecipientSirenDTO();
        assertThat(recipientSirenDTO1).isNotEqualTo(recipientSirenDTO2);
        recipientSirenDTO2.setId(recipientSirenDTO1.getId());
        assertThat(recipientSirenDTO1).isEqualTo(recipientSirenDTO2);
        recipientSirenDTO2.setId(2L);
        assertThat(recipientSirenDTO1).isNotEqualTo(recipientSirenDTO2);
        recipientSirenDTO1.setId(null);
        assertThat(recipientSirenDTO1).isNotEqualTo(recipientSirenDTO2);
    }
}

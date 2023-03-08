package com.byzaneo.generix.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.byzaneo.generix.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RecipientSiretDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RecipientSiretDTO.class);
        RecipientSiretDTO recipientSiretDTO1 = new RecipientSiretDTO();
        recipientSiretDTO1.setId(1L);
        RecipientSiretDTO recipientSiretDTO2 = new RecipientSiretDTO();
        assertThat(recipientSiretDTO1).isNotEqualTo(recipientSiretDTO2);
        recipientSiretDTO2.setId(recipientSiretDTO1.getId());
        assertThat(recipientSiretDTO1).isEqualTo(recipientSiretDTO2);
        recipientSiretDTO2.setId(2L);
        assertThat(recipientSiretDTO1).isNotEqualTo(recipientSiretDTO2);
        recipientSiretDTO1.setId(null);
        assertThat(recipientSiretDTO1).isNotEqualTo(recipientSiretDTO2);
    }
}

package com.byzaneo.generix.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.byzaneo.generix.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RecipientRoutingCodeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RecipientRoutingCodeDTO.class);
        RecipientRoutingCodeDTO recipientRoutingCodeDTO1 = new RecipientRoutingCodeDTO();
        recipientRoutingCodeDTO1.setId(1L);
        RecipientRoutingCodeDTO recipientRoutingCodeDTO2 = new RecipientRoutingCodeDTO();
        assertThat(recipientRoutingCodeDTO1).isNotEqualTo(recipientRoutingCodeDTO2);
        recipientRoutingCodeDTO2.setId(recipientRoutingCodeDTO1.getId());
        assertThat(recipientRoutingCodeDTO1).isEqualTo(recipientRoutingCodeDTO2);
        recipientRoutingCodeDTO2.setId(2L);
        assertThat(recipientRoutingCodeDTO1).isNotEqualTo(recipientRoutingCodeDTO2);
        recipientRoutingCodeDTO1.setId(null);
        assertThat(recipientRoutingCodeDTO1).isNotEqualTo(recipientRoutingCodeDTO2);
    }
}

package com.byzaneo.generix.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.byzaneo.generix.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RecipientRoutingCodeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RecipientRoutingCode.class);
        RecipientRoutingCode recipientRoutingCode1 = new RecipientRoutingCode();
        recipientRoutingCode1.setId(1L);
        RecipientRoutingCode recipientRoutingCode2 = new RecipientRoutingCode();
        recipientRoutingCode2.setId(recipientRoutingCode1.getId());
        assertThat(recipientRoutingCode1).isEqualTo(recipientRoutingCode2);
        recipientRoutingCode2.setId(2L);
        assertThat(recipientRoutingCode1).isNotEqualTo(recipientRoutingCode2);
        recipientRoutingCode1.setId(null);
        assertThat(recipientRoutingCode1).isNotEqualTo(recipientRoutingCode2);
    }
}

package com.byzaneo.generix.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.byzaneo.generix.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RecipientSiretTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RecipientSiret.class);
        RecipientSiret recipientSiret1 = new RecipientSiret();
        recipientSiret1.setId(1L);
        RecipientSiret recipientSiret2 = new RecipientSiret();
        recipientSiret2.setId(recipientSiret1.getId());
        assertThat(recipientSiret1).isEqualTo(recipientSiret2);
        recipientSiret2.setId(2L);
        assertThat(recipientSiret1).isNotEqualTo(recipientSiret2);
        recipientSiret1.setId(null);
        assertThat(recipientSiret1).isNotEqualTo(recipientSiret2);
    }
}

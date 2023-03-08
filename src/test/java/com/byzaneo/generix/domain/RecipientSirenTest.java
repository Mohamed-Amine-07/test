package com.byzaneo.generix.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.byzaneo.generix.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RecipientSirenTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RecipientSiren.class);
        RecipientSiren recipientSiren1 = new RecipientSiren();
        recipientSiren1.setId(1L);
        RecipientSiren recipientSiren2 = new RecipientSiren();
        recipientSiren2.setId(recipientSiren1.getId());
        assertThat(recipientSiren1).isEqualTo(recipientSiren2);
        recipientSiren2.setId(2L);
        assertThat(recipientSiren1).isNotEqualTo(recipientSiren2);
        recipientSiren1.setId(null);
        assertThat(recipientSiren1).isNotEqualTo(recipientSiren2);
    }
}

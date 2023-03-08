package com.byzaneo.generix.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.byzaneo.generix.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ReferenceDetailsTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ReferenceDetails.class);
        ReferenceDetails referenceDetails1 = new ReferenceDetails();
        referenceDetails1.setId(1L);
        ReferenceDetails referenceDetails2 = new ReferenceDetails();
        referenceDetails2.setId(referenceDetails1.getId());
        assertThat(referenceDetails1).isEqualTo(referenceDetails2);
        referenceDetails2.setId(2L);
        assertThat(referenceDetails1).isNotEqualTo(referenceDetails2);
        referenceDetails1.setId(null);
        assertThat(referenceDetails1).isNotEqualTo(referenceDetails2);
    }
}

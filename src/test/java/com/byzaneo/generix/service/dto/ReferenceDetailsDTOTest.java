package com.byzaneo.generix.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.byzaneo.generix.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ReferenceDetailsDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ReferenceDetailsDTO.class);
        ReferenceDetailsDTO referenceDetailsDTO1 = new ReferenceDetailsDTO();
        referenceDetailsDTO1.setId(1L);
        ReferenceDetailsDTO referenceDetailsDTO2 = new ReferenceDetailsDTO();
        assertThat(referenceDetailsDTO1).isNotEqualTo(referenceDetailsDTO2);
        referenceDetailsDTO2.setId(referenceDetailsDTO1.getId());
        assertThat(referenceDetailsDTO1).isEqualTo(referenceDetailsDTO2);
        referenceDetailsDTO2.setId(2L);
        assertThat(referenceDetailsDTO1).isNotEqualTo(referenceDetailsDTO2);
        referenceDetailsDTO1.setId(null);
        assertThat(referenceDetailsDTO1).isNotEqualTo(referenceDetailsDTO2);
    }
}

package com.generix.legalreferential.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.generix.legalreferential.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SiretDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(SiretDTO.class);
        SiretDTO siretDTO1 = new SiretDTO();
        siretDTO1.setId(1L);
        SiretDTO siretDTO2 = new SiretDTO();
        assertThat(siretDTO1).isNotEqualTo(siretDTO2);
        siretDTO2.setId(siretDTO1.getId());
        assertThat(siretDTO1).isEqualTo(siretDTO2);
        siretDTO2.setId(2L);
        assertThat(siretDTO1).isNotEqualTo(siretDTO2);
        siretDTO1.setId(null);
        assertThat(siretDTO1).isNotEqualTo(siretDTO2);
    }
}

package com.generix.legalreferential.service.mapper;

import static com.generix.legalreferential.web.rest.SiretResourceIT.createEntity;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.service.dto.SiretDTO;
import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SiretMapperTest {

    private SiretMapper siretMapper;

    @BeforeEach
    public void setUp() {
        siretMapper = new SiretMapperImpl();
    }

    @Test
    public void testMapper() {
        Siret siret = createEntity(null);
        SiretDTO siretDTO = siretMapper.toDto(siret);
        Assert.assertEquals(siret.getId(), siretDTO.getId());
    }
}

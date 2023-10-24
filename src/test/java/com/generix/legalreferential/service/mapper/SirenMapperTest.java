package com.generix.legalreferential.service.mapper;

import static com.generix.legalreferential.web.rest.SirenResourceIT.createEntity;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.service.dto.SirenDTO;
import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SirenMapperTest {

    private SirenMapper sirenMapper;

    @BeforeEach
    public void setUp() {
        sirenMapper = new SirenMapperImpl();
    }

    @Test
    public void testMapper() {
        Siren siren = createEntity(null);
        SirenDTO sirenDTO = sirenMapper.toDto(siren);
        Assert.assertEquals(siren.getId(), sirenDTO.getId());
    }
}

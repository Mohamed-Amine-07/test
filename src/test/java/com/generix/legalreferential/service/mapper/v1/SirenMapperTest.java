package com.generix.legalreferential.service.mapper.v1;

import com.generix.legalreferential.service.mapper.SirenMapper;
import com.generix.legalreferential.service.mapper.SirenMapperImpl;
import org.junit.jupiter.api.BeforeEach;

class SirenMapperTest {

    private SirenMapper sirenMapper;

    @BeforeEach
    public void setUp() {
        sirenMapper = new SirenMapperImpl();
    }
}

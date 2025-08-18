package com.generix.legalreferential.service.mapper.v1;

import com.generix.legalreferential.service.mapper.SiretMapper;
import com.generix.legalreferential.service.mapper.SiretMapperImpl;
import org.junit.jupiter.api.BeforeEach;

class SiretMapperTest {

    private SiretMapper siretMapper;

    @BeforeEach
    public void setUp() {
        siretMapper = new SiretMapperImpl();
    }
}

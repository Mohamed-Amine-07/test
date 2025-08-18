package com.generix.legalreferential.service.mapper.v1;

import com.generix.legalreferential.service.mapper.PlatformMapper;
import com.generix.legalreferential.service.mapper.PlatformMapperImpl;
import org.junit.jupiter.api.BeforeEach;

class PlatformMapperTest {

    private PlatformMapper platformMapper;

    @BeforeEach
    public void setUp() {
        platformMapper = new PlatformMapperImpl();
    }
}

package com.generix.legalreferential.service.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlatformMapperTest {

    private PlatformMapper platformMapper;

    @BeforeEach
    public void setUp() {
        platformMapper = new PlatformMapperImpl();
    }
}

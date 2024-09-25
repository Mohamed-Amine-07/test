package com.generix.legalreferential.service.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SirenMapperTest {

    private SirenMapper sirenMapper;

    @BeforeEach
    public void setUp() {
        sirenMapper = new SirenMapperImpl();
    }
}

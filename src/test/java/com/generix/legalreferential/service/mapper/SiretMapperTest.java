package com.generix.legalreferential.service.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SiretMapperTest {

    private SiretMapper siretMapper;

    @BeforeEach
    public void setUp() {
        siretMapper = new SiretMapperImpl();
    }
}

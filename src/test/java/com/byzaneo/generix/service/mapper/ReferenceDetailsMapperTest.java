package com.byzaneo.generix.service.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReferenceDetailsMapperTest {

    private ReferenceDetailsMapper referenceDetailsMapper;

    @BeforeEach
    public void setUp() {
        referenceDetailsMapper = new ReferenceDetailsMapperImpl();
    }
}

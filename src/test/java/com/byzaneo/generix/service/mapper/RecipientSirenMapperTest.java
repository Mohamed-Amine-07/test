package com.byzaneo.generix.service.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RecipientSirenMapperTest {

    private RecipientSirenMapper recipientSirenMapper;

    @BeforeEach
    public void setUp() {
        recipientSirenMapper = new RecipientSirenMapperImpl();
    }
}

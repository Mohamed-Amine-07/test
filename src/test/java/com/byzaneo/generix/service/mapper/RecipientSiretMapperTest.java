package com.byzaneo.generix.service.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RecipientSiretMapperTest {

    private RecipientSiretMapper recipientSiretMapper;

    @BeforeEach
    public void setUp() {
        recipientSiretMapper = new RecipientSiretMapperImpl();
    }
}

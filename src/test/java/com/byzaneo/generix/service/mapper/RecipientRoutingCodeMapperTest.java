package com.byzaneo.generix.service.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RecipientRoutingCodeMapperTest {

    private RecipientRoutingCodeMapper recipientRoutingCodeMapper;

    @BeforeEach
    public void setUp() {
        recipientRoutingCodeMapper = new RecipientRoutingCodeMapperImpl();
    }
}

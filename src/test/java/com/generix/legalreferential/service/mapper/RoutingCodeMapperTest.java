package com.generix.legalreferential.service.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RoutingCodeMapperTest {

    private RoutingCodeMapper routingCodeMapper;

    @BeforeEach
    public void setUp() {
        routingCodeMapper = new RoutingCodeMapperImpl();
    }
}

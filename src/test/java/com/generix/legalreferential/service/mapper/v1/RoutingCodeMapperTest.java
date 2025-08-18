package com.generix.legalreferential.service.mapper.v1;

import com.generix.legalreferential.service.mapper.RoutingCodeMapper;
import com.generix.legalreferential.service.mapper.RoutingCodeMapperImpl;
import org.junit.jupiter.api.BeforeEach;

class RoutingCodeMapperTest {

    private RoutingCodeMapper routingCodeMapper;

    @BeforeEach
    public void setUp() {
        routingCodeMapper = new RoutingCodeMapperImpl();
    }
}

package com.generix.legalreferential.service.mapper;

import static com.generix.legalreferential.web.rest.RoutingCodeResourceIT.createEntity;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RoutingCodeMapperTest {

    private RoutingCodeMapper routingCodeMapper;

    @BeforeEach
    public void setUp() {
        routingCodeMapper = new RoutingCodeMapperImpl();
    }

    @Test
    public void testMapper() {
        RoutingCode routingCode = createEntity(null);
        RoutingCodeDTO routingCodeDTO = routingCodeMapper.toDto(routingCode);
        Assert.assertEquals(routingCode.getId(), routingCodeDTO.getId());
    }
}

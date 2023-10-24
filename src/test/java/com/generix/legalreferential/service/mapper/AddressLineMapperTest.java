package com.generix.legalreferential.service.mapper;

import static com.generix.legalreferential.web.rest.AddressLineResourceIT.createEntity;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AddressLineMapperTest {

    private AddressLineMapper addressLineMapper;

    @BeforeEach
    public void setUp() {
        addressLineMapper = new AddressLineMapperImpl();
    }

    @Test
    public void testMapper() {
        AddressLine addressLine = createEntity(null);
        AddressLineDTO addressLineDTO = addressLineMapper.toDto(addressLine);
        Assert.assertEquals(addressLine.getId(), addressLineDTO.getId());
    }
}

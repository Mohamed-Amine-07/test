package com.generix.legalreferential.service.mapper.v1;

import com.generix.legalreferential.service.mapper.AddressLineMapper;
import com.generix.legalreferential.service.mapper.AddressLineMapperImpl;
import org.junit.jupiter.api.BeforeEach;

class AddressLineMapperTest {

    private AddressLineMapper addressLineMapper;

    @BeforeEach
    public void setUp() {
        addressLineMapper = new AddressLineMapperImpl();
    }
}

package com.generix.legalreferential.service.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AddressLineMapperTest {

    private AddressLineMapper addressLineMapper;

    @BeforeEach
    public void setUp() {
        addressLineMapper = new AddressLineMapperImpl();
    }
}

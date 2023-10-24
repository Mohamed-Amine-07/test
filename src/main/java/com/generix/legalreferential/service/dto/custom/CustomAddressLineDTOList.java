package com.generix.legalreferential.service.dto.custom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CustomAddressLineDTOList implements Serializable {

    private static final long serialVersionUID = -2736949781954992552L;

    private List<CustomAddressLineDTO> listAddress;

    public CustomAddressLineDTOList() {
        this.listAddress = new ArrayList<>();
    }

    public void add(CustomAddressLineDTO customAddressLineDTO) {
        this.listAddress.add(customAddressLineDTO);
    }

    public void addAll(List<CustomAddressLineDTO> customAddressLineDTO) {
        this.listAddress.addAll(customAddressLineDTO);
    }
}

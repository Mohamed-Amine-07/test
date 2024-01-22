package com.generix.legalreferential.service.pageable;

import com.generix.legalreferential.service.dto.custom.CustomAddressLineDTO;
import java.io.Serializable;
import java.util.List;

public class AddressLineQueryResult implements Serializable {

    private static final long serialVersionUID = -5214580562555233154L;

    private List<CustomAddressLineDTO> resultData;

    private Long totalRecords;

    public AddressLineQueryResult() {}

    public AddressLineQueryResult(List<CustomAddressLineDTO> resultData, Long totalRecords) {
        this.resultData = resultData;
        this.totalRecords = totalRecords;
    }

    public List<CustomAddressLineDTO> getResultData() {
        return resultData;
    }

    public void setResultData(List<CustomAddressLineDTO> resultData) {
        this.resultData = resultData;
    }

    public Long getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(Long totalRecords) {
        this.totalRecords = totalRecords;
    }
}

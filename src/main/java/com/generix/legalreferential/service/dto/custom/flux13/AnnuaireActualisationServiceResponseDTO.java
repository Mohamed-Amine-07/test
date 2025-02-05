package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.service.dto.TrackingDTO;

public class AnnuaireActualisationServiceResponseDTO {

    private TrackingDTO trackingDTO;
    private String xmlFilePath;

    public AnnuaireActualisationServiceResponseDTO(TrackingDTO trackingDTO, String xmlFilePath) {
        this.trackingDTO = trackingDTO;
        this.xmlFilePath = xmlFilePath;
    }

    public TrackingDTO getTrackingDTO() {
        return trackingDTO;
    }

    public void setTrackingDTO(TrackingDTO trackingDTO) {
        this.trackingDTO = trackingDTO;
    }

    public String getXmlFilePath() {
        return xmlFilePath;
    }

    public void setXmlFilePath(String xmlFilePath) {
        this.xmlFilePath = xmlFilePath;
    }
}

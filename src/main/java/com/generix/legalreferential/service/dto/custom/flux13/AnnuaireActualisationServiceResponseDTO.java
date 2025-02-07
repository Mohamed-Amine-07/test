package com.generix.legalreferential.service.dto.custom.flux13;

import com.generix.legalreferential.service.dto.TrackingDTO;
import java.io.Serializable;

public class AnnuaireActualisationServiceResponseDTO implements Serializable {

    private static final long serialVersionUID = 2647742146690694578L;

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

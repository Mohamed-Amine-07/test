package com.generix.legalreferential.dtov2.response;

import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14DTO;
import java.io.*;
import java.util.List;

public class ResponseTrackingFlux14 implements Serializable {
  @Serial
  private static final long serialVersionUID = 3558609882582583366L;
  private Long totalElements;

  private List<TrackingFlux14DTO> content;

  public ResponseTrackingFlux14() {
  }

  public Long getTotalElements() {
    return totalElements;
  }

  public void setTotalElements(Long totalElements) {
    this.totalElements = totalElements;
  }


  public List<TrackingFlux14DTO> getContent() {
    return content;
  }

  public void setContent(List<TrackingFlux14DTO> content) {
    this.content = content;
  }
}

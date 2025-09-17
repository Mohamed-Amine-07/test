package com.generix.legalreferential.web.rest.version;

import com.generix.legalreferential.service.dto.custom.VersionDTO;
import com.generix.legalreferential.service.version.VersionService;
import com.generix.legalreferential.shared.Constants;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public/api")
public class PublicVersionRessource {

  private final VersionService versionService;

  public PublicVersionRessource(VersionService versionService) {
    this.versionService = versionService;
  }

  @GetMapping("/version")
  public ResponseEntity<VersionDTO> getLegalRefVersion() {
    VersionDTO versionDTO = versionService.getVersion(Constants.ANNUAIRE_V2_GROUP);
    return ResponseEntity.status(HttpStatus.OK).body(versionDTO);
  }
}

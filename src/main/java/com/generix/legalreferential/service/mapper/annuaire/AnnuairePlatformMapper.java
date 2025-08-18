package com.generix.legalreferential.service.mapper.annuaire;

import com.generix.legalreferential.domain.Platform;
import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.service.dto.custom.annuaire.v1.AnnuairePlatformDTO;
import org.springframework.stereotype.Service;

@Service
public class AnnuairePlatformMapper {

    public AnnuairePlatformDTO platformToAnnuairePlatformDTO(Platform platform) {
        if (null != platform) {
            return elaborateAnnuairePlatformDTO(platform);
        } else {
            return null;
        }
    }

    private AnnuairePlatformDTO elaborateAnnuairePlatformDTO(Platform platform) {
        AnnuairePlatformDTO annuairePlatformDTO = new AnnuairePlatformDTO();
        annuairePlatformDTO.setContactOuUrlPlateforme(platform.getPlatformContactOrUrl());
        annuairePlatformDTO.setMatriculePlateforme(platform.getPlatformMatricule());
        annuairePlatformDTO.setNomCommercialPlateforme(platform.getPlatformCommercialName());
        annuairePlatformDTO.setRaisonSocialePlateforme(platform.getPlatformCommercialName());
        annuairePlatformDTO.setStatutPlateforme(platform.getPlatformStatus());
        String platformType = PlatformType.NA.name().equals(platform.getPlatformType()) ||
            PlatformType.AP.name().equals(platform.getPlatformType()) ||
            PlatformType.CPRO.name().equals(platform.getPlatformType())
            ? PlatformType.PPF.name()
            : platform.getPlatformType();
        annuairePlatformDTO.setTypePlateforme(platformType);
        return annuairePlatformDTO;
    }
}

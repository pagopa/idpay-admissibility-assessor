package it.gov.pagopa.admissibility.connector.rest.anpr.mapper;

import it.gov.pagopa.admissibility.dto.onboarding.extra.Residence;
import it.gov.pagopa.admissibility.generated.openapi.pdnd.residence.assessment.client.dto.TipoResidenzaDTO;
import org.springframework.stereotype.Service;

@Service
public class TipoResidenzaDTO2ResidenceMapper {

    public Residence apply(TipoResidenzaDTO residenzaDTO) {
        Residence out = new Residence();

        if (residenzaDTO.getLocalitaEstera() != null) {
            out.setNation(residenzaDTO.getLocalitaEstera().getIndirizzoEstero().getLocalita().getDescrizioneStato().toUpperCase());
        } else {
            out.setNation("ITALIA");
            out.setPostalCode(residenzaDTO.getIndirizzo().getCap());
            out.setProvince(residenzaDTO.getIndirizzo().getComune().getSiglaProvinciaIstat().toUpperCase());
            out.setCity(residenzaDTO.getIndirizzo().getComune().getNomeComune().toUpperCase());
            out.setCityCouncil(residenzaDTO.getIndirizzo().getComune().getNomeComune().toUpperCase());
        }

        return out;
    }
}

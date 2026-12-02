
package com.sistemagestaodeencomendas.historicoalteracao.mapper;

import com.sistemagestaodeencomendas.historicoalteracao.dto.HistoricoAlteracaoResponseDTO;
import com.sistemagestaodeencomendas.historicoalteracao.entity.HistoricoAlteracao;
import org.springframework.stereotype.Component;

@Component
public class HistoricoAlteracaoMapper {

    public HistoricoAlteracaoResponseDTO toResponseDTO(
            HistoricoAlteracao historico
    ) {
        return new HistoricoAlteracaoResponseDTO(
                historico.getId(),
                historico.getPedido().getId(),
                historico.getFuncionario().getId(),
                historico.getDescricao(),
                historico.getDataAlteracao()
        );
    }
}


package com.sistemagestaodeencomendas.historicoalteracao.repository;

import com.sistemagestaodeencomendas.historicoalteracao.entity.HistoricoAlteracao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoricoAlteracaoRepository
        extends JpaRepository<HistoricoAlteracao, Long> {
}

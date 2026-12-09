package emprestimos.repository;

import emprestimos.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

    // Histórico da pessoa
    List<Emprestimo> findByColaboradorId(Long colaboradorId);

    // R9
    boolean existsByEquipamentoId(Long equipamentoId);

    // R8: filtro ?atrasados=true
    List<Emprestimo> findByDataDevolucaoIsNullAndDataPrevistaDevolucaoBefore(LocalDate data);

    // R10
    boolean existsByColaboradorIdAndDataDevolucaoIsNullAndDataPrevistaDevolucaoBefore(Long colaboradorId, LocalDate data);
}

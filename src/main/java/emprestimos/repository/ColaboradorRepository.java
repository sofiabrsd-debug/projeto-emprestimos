package emprestimos.repository;

import emprestimos.model.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColaboradorRepository extends JpaRepository<Colaborador, Long> {

    // R3
    boolean existsByEmail(String email);
}

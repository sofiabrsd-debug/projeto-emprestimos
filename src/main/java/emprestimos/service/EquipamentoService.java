package emprestimos.service;

import emprestimos.model.Equipamento;
import emprestimos.model.TipoEquipamento;
import emprestimos.repository.EmprestimoRepository;
import emprestimos.repository.EquipamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipamentoService {

    private final EquipamentoRepository equipamentoRepository;
    private final EmprestimoRepository emprestimoRepository;

    public EquipamentoService(EquipamentoRepository equipamentoRepository,
                              EmprestimoRepository emprestimoRepository) {
        this.equipamentoRepository = equipamentoRepository;
        this.emprestimoRepository = emprestimoRepository;
    }

    public List<Equipamento> listar(TipoEquipamento tipo, Boolean disponivel) {
        if (tipo != null && disponivel != null) {
            return equipamentoRepository.findByTipoAndDisponivel(tipo, disponivel);
        }
        if (tipo != null) {
            return equipamentoRepository.findByTipo(tipo);
        }
        if (disponivel != null) {
            return equipamentoRepository.findByDisponivel(disponivel);
        }
        return equipamentoRepository.findAll();
    }

    public Equipamento buscar(Long id) {
        return equipamentoRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Equipamento não encontrado"));
    }

    public Equipamento cadastrar(Equipamento equipamento) {
        // R1: patrimônio repetido
        if (equipamentoRepository.existsByPatrimonio(equipamento.getPatrimonio())) {
            throw new IllegalStateException("Patrimônio já cadastrado");
        }
        // R2: todo equipamento nasce disponível, mesmo que o JSON mande false
        equipamento.setDisponivel(true);
        return equipamentoRepository.save(equipamento);
    }

    public Equipamento atualizar(Long id, Equipamento dados) {
        // Busca no banco e copia só nome e tipo (não apaga patrimônio nem disponível)
        Equipamento equipamento = buscar(id);
        equipamento.setNome(dados.getNome());
        equipamento.setTipo(dados.getTipo());
        return equipamentoRepository.save(equipamento);
    }

    public void remover(Long id) {
        Equipamento equipamento = buscar(id);
        // R9: quem tem histórico não pode ser removido
        if (emprestimoRepository.existsByEquipamentoId(id)) {
            throw new IllegalStateException("Equipamento tem histórico de empréstimos e não pode ser removido");
        }
        equipamentoRepository.delete(equipamento);
    }
}

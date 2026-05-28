package com.gaa.backend.service;

/**
 * Service responsável pelas regras de negócio da aplicação.
 */


import com.gaa.backend.exception.ResourceNotFoundException;
import com.gaa.backend.model.Contato;
import com.gaa.backend.model.Endereco;
import com.gaa.backend.model.Voluntario;
import com.gaa.backend.repository.VoluntarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class VoluntarioService {

    private final VoluntarioRepository voluntarioRepository;

    public VoluntarioService(VoluntarioRepository voluntarioRepository) {
        this.voluntarioRepository = voluntarioRepository;
    }

    public Page<Voluntario> listarTodos(Pageable pageable) {
        return voluntarioRepository.findAll(pageable);
    }

    public Voluntario buscarPorId(Long id) {
        return voluntarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voluntário não encontrado"));
    }

    public Voluntario salvar(Voluntario voluntario) {

        if (voluntario.getContatos() != null) {
            for (Contato contato : voluntario.getContatos()) {
                contato.setVoluntario(voluntario);
            }
        }

        if (voluntario.getEnderecos() != null) {
            for (Endereco endereco : voluntario.getEnderecos()) {
                endereco.setVoluntario(voluntario);
            }
        }

        return voluntarioRepository.save(voluntario);
    }

    public Voluntario atualizar(Long id, Voluntario voluntarioAtualizado) {

        Voluntario voluntario = buscarPorId(id);

        voluntario.setNome(voluntarioAtualizado.getNome());
        voluntario.setProfissao(voluntarioAtualizado.getProfissao());
        voluntario.setCpf(voluntarioAtualizado.getCpf());
        voluntario.setHorasSemanaisDisponiveis(
                voluntarioAtualizado.getHorasSemanaisDisponiveis()
        );
        voluntario.setStatus(voluntarioAtualizado.getStatus());
        return voluntario;
    }

    public void deletar(Long id) {

        Voluntario voluntario = buscarPorId(id);

        voluntarioRepository.delete(voluntario);
    }
}
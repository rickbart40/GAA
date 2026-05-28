package com.gaa.backend.mapper;

import com.gaa.backend.dto.request.VoluntarioRequestDTO;
import com.gaa.backend.dto.response.VoluntarioResponseDTO;
import com.gaa.backend.model.Voluntario;

public class VoluntarioMapper {

    public static Voluntario toEntity(VoluntarioRequestDTO dto) {

        Voluntario voluntario = new Voluntario();

        voluntario.setNome(dto.getNome());
        voluntario.setCpf(dto.getCpf());
        voluntario.setProfissao(dto.getProfissao());
        voluntario.setHorasSemanaisDisponiveis(
                dto.getHorasSemanaisDisponiveis()
        );
        voluntario.setStatus(dto.getStatus());

        return voluntario;
    }

    public static VoluntarioResponseDTO toDTO(Voluntario voluntario) {

        VoluntarioResponseDTO dto = new VoluntarioResponseDTO();

        dto.setId(voluntario.getId());
        dto.setNome(voluntario.getNome());
        dto.setCpf(voluntario.getCpf());
        dto.setProfissao(voluntario.getProfissao());
        dto.setHorasSemanaisDisponiveis(
                voluntario.getHorasSemanaisDisponiveis()
        );

        dto.setStatus(voluntario.getStatus());

        dto.setDataCriacao(voluntario.getDataCriacao());
        dto.setDataAtualizacao(voluntario.getDataAtualizacao());

        return dto;
    }
}
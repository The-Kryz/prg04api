package br.edu.ifba.prg04api.service;

import br.edu.ifba.prg04api.dto.UsuarioRequestDTO;
import br.edu.ifba.prg04api.dto.UsuarioResponseDTO;
import br.edu.ifba.prg04api.dto.UsuarioUpdateRequestDTO;

import java.util.List;

public interface UsuarioIService {

    List<UsuarioResponseDTO> findAll();

    UsuarioResponseDTO findById(Long id);

    UsuarioResponseDTO save(UsuarioRequestDTO dto);

    UsuarioResponseDTO update(UsuarioUpdateRequestDTO dto);

    void delete(Long id);
}

package com.desafio.produtos.business;

import com.desafio.produtos.business.dto.in.CategoriaRequestDTO;
import com.desafio.produtos.business.dto.out.CategoriaResponseDTO;
import com.desafio.produtos.business.mapper.CategoriaMapper;
import com.desafio.produtos.infrastructure.entity.Categoria;
import com.desafio.produtos.infrastructure.exceptions.NegocioException;
import com.desafio.produtos.infrastructure.exceptions.RecursoNaoEncontradoException;
import com.desafio.produtos.infrastructure.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    public CategoriaResponseDTO cadastrarCategoria(CategoriaRequestDTO dto) {
        try {
            Categoria salva = categoriaRepository.save(categoriaMapper.toEntity(dto));
            return categoriaMapper.toResponseDTO(salva);
        } catch (Exception e) {
            throw new NegocioException("Erro ao cadastrar categoria. Verifique se o nome já existe.", e);
        }
    }

    public List<CategoriaResponseDTO> listarCategoria() {
        return categoriaMapper.toResponseDTOList(categoriaRepository.findAll());
    }

    public CategoriaResponseDTO buscarCategoriaPorId(Long id) {
        return categoriaRepository.findById(id)
                .map(categoriaMapper::toResponseDTO)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com id: " + id)
                );
    }

    public CategoriaResponseDTO atualizarCategoria(Long id, CategoriaRequestDTO dto) {
        Categoria entity = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com id: " + id));
        categoriaMapper.updateFromDTO(dto, entity);
        try {
            return categoriaMapper.toResponseDTO(categoriaRepository.save(entity));
        } catch (Exception e) {
            throw new NegocioException("Erro ao atualizar categoria. Verifique se o nome já existe.", e);
        }
    }

    public void deletarCategoria(Long id) {
        Categoria entity = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com id: " + id));
        try {
            categoriaRepository.delete(entity);
        } catch (Exception e) {
            throw new NegocioException("Não é possível excluir uma categoria que possui produtos vinculados.", e);
        }
    }
}

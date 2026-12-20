package com.desafio.produtos.business;

import com.desafio.produtos.business.dto.in.ProdutoRequestDTO;
import com.desafio.produtos.business.dto.out.ProdutoResponseDTO;
import com.desafio.produtos.business.mapper.ProdutoMapper;
import com.desafio.produtos.infrastructure.entity.Categoria;
import com.desafio.produtos.infrastructure.entity.Produto;
import com.desafio.produtos.infrastructure.exceptions.NegocioException;
import com.desafio.produtos.infrastructure.exceptions.RecursoNaoEncontradoException;
import com.desafio.produtos.infrastructure.repository.CategoriaRepository;
import com.desafio.produtos.infrastructure.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProdutoMapper produtoMapper;

    public ProdutoResponseDTO cadastrarProduto(ProdutoRequestDTO dto) {
        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com id: "
                        + dto.getCategoriaId())
                );
        Produto produto = produtoMapper.toEntity(dto);
        produto.setCategoria(categoria);
        try {
            return produtoMapper.toResponseDTO(produtoRepository.save(produto));
        } catch (Exception e) {
            throw new NegocioException("Erro ao cadastrar produto.", e);
        }
    }

    public List<ProdutoResponseDTO> listarProdutos() {
        return produtoMapper.toResponseDTOList(produtoRepository.findAll());
    }

    public ProdutoResponseDTO buscarProdutoPorId(Long id) {
        return produtoRepository.findById(id)
                .map(produtoMapper::toResponseDTO)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com id: " + id));
    }

    public ProdutoResponseDTO atualizarProduto(Long id, ProdutoRequestDTO dto) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com id: " + id));
        produtoMapper.updateFromDTO(dto, produto);
        if (dto.getCategoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com id: "
                            + dto.getCategoriaId())
                    );
            produto.setCategoria(categoria);
        }
        try {
            return produtoMapper.toResponseDTO(produtoRepository.save(produto));
        } catch (Exception e) {
            throw new NegocioException("Erro ao atualizar produto.", e);
        }
    }

    public void deletarProduto(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com id: " + id));
        try {
            produtoRepository.delete(produto);
        } catch (Exception e) {
            throw new NegocioException("Erro ao deletar produto.", e);
        }
    }
}

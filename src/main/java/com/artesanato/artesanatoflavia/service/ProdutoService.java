package com.artesanato.artesanatoflavia.service;

import com.artesanato.artesanatoflavia.model.Produto;
import com.artesanato.artesanatoflavia.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto criarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto com id " + id + " não encontrado."));
    }

    public Produto atualizarProduto(Long id, Produto produtoAtualizado) {
        Produto pro = buscarPorId(id);
        pro.setNome(produtoAtualizado.getNome());
        pro.setPreco(produtoAtualizado.getPreco());
        return produtoRepository.save(pro);
    }

    public void deletarProduto(Long id){
        Produto pro = buscarPorId(id);
        produtoRepository.delete(pro);
    }


}

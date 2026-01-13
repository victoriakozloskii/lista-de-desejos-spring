

package com.example.ListaDeDesejos_Spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.ListaDeDesejos_Spring.entity.ProdutoEntity;
import com.example.ListaDeDesejos_Spring.repository.ProdutoRepository;

import java.util.List;

@Controller
@RequestMapping("/lista-desejos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping
    public String listarProdutos(Model model) {
        List<ProdutoEntity> produtos = produtoRepository.findAll();
        model.addAttribute("produtos", produtos);

        // Calcula o total apenas dos itens que NÃO foram comprados
        double total = produtos.stream()
                .filter(p -> !p.isComprado())
                .mapToDouble(ProdutoEntity::getPreco)
                .sum();
        
        model.addAttribute("total", total);
        return "index";
    }

    // Agora este método serve tanto para CRIAR quanto para EDITAR
    @PostMapping("/salvar")
    public String salvarProduto(ProdutoEntity produto) {
        // O Spring é inteligente: se o 'produto' vier com ID, ele atualiza. Se vier sem ID, ele cria novo.
        produtoRepository.save(produto);
        return "redirect:/lista-desejos";
    }

    @GetMapping("/remover/{id}")
    public String removerProduto(@PathVariable Long id) {
        produtoRepository.deleteById(id);
        return "redirect:/lista-desejos";
    }

    @GetMapping("/comprar/{id}")
    public String marcarComoComprado(@PathVariable Long id) {
        ProdutoEntity produto = produtoRepository.findById(id).orElse(null);
        if (produto != null) {
            produto.setComprado(!produto.isComprado()); // Inverte: se tava comprado, desmarca. Se não, marca.
            produtoRepository.save(produto);
        }
        return "redirect:/lista-desejos";
    }
}
// O ProdutoController é responsável por gerenciar as requisições HTTP relacionadas aos produtos.
// Ele utiliza o ProdutoRepository para interagir com o banco de dados e realizar operações CRUD.
//ele funciona como uma ponte entre o cliente (frontend) e o banco de dados, permitindo que os usuários visualizem, adicionem e removam produtos da lista de desejos.
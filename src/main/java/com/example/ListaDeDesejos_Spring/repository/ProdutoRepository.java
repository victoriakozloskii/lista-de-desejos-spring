package com.example.ListaDeDesejos_Spring.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.ListaDeDesejos_Spring.entity.ProdutoEntity;

@Repository // Indica que esta interface é um repositório Spring Data JPA
public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long> { // aqui serve para fazer a comunicação com o banco de dados
    // JpaRepository fornece métodos CRUD ( tabelas de banco de dados) padrão para a entidade ProdutoEntity
    
    
    

    
}

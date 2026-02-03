package com.projetoaula01.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoaula01.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}

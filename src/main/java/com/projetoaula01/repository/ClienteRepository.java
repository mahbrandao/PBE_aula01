package com.projetoaula01.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoaula01.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>  {

}

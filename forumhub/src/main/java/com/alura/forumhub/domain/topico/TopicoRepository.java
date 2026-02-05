package com.alura.forumhub.domain.topico;

import org.springframework.data.jpa.repository.JpaRepository;

// Al extender de JpaRepository, ya tenemos métodos como save(), findAll(), delete(), etc. gratis.
public interface TopicoRepository extends JpaRepository<Topico, Long> {
}
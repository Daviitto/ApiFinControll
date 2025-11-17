package com.FinControll.Fincontroll.Repository;

import com.FinControll.Fincontroll.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List; // 🔹 Importar

@Repository
public interface TransacaoRepository extends JpaRepository<Transacao, Long> {


    List<Transacao> findByUsuarioId(Long usuarioId);
}
package com.FinControll.Fincontroll.model;

import com.fasterxml.jackson.annotation.JsonFormat; // 🔹 1. IMPORTE ISTO
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Date; // 🔹 2. Use java.util.Date (ou LocalDate)

@Setter
@Getter
@Entity
@Table(name = "transacao")
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;
    private Double valor;

    // 🔹 3. ADICIONE A ANOTAÇÃO ABAIXO
    @JsonFormat(pattern = "dd/MM/yyyy") // Diz ao Spring para aceitar o formato "dia/mês/ano"
    private Date data; // 🔹 4. Verifique se o tipo é Date ou LocalDate

    private String tipo;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // Getters e Setters (Lombok já faz isso)
}
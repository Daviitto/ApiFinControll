package com.FinControll.Fincontroll.controller;

import com.FinControll.Fincontroll.Repository.TransacaoRepository;
import com.FinControll.Fincontroll.Repository.CategoriaRepository;
import com.FinControll.Fincontroll.Repository.UsuarioRepository;
import com.FinControll.Fincontroll.model.Transacao;
// (Importe Categoria e Usuario se necessário, mas Transacao já deve os conter)
// import com.FinControll.Fincontroll.model.Categoria;
// import com.FinControll.Fincontroll.model.Usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/transacao")
public class ControllerTransacao {

    @Autowired
    private TransacaoRepository transacaoRepository;

    // 🔹 Injeções que você tinha no seu arquivo original
    // (Boas para futuras validações, embora não usadas ativamente abaixo)
    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Listar todas as transações (de todos os usuários)
    @GetMapping
    public List<Transacao> listarTransacoes() {
        return transacaoRepository.findAll();
    }

    // Buscar por ID da Transação
    @GetMapping("/{id}")
    public Optional<Transacao> buscarPorId(@PathVariable Long id) {
        return transacaoRepository.findById(id);
    }

    // 🔹 🔹 🔹 NOVO ENDPOINT PARA O DASHBOARD 🔹 🔹 🔹
    // Listar todas as transações de um usuário específico
    @GetMapping("/usuario/{usuarioId}")
    public List<Transacao> listarTransacoesPorUsuario(@PathVariable Long usuarioId) {
        // Isso usa o método 'findByUsuarioId' que adicionamos ao TransacaoRepository
        return transacaoRepository.findByUsuarioId(usuarioId);
    }
    // 🔹 🔹 🔹 FIM DO NOVO ENDPOINT 🔹 🔹 🔹

    // Criar nova transação
    @PostMapping
    public Transacao criarTransacao(@RequestBody Transacao transacao) {
        // ❗ Lembrete: O frontend deve enviar os objetos 'usuario' e 'categoria' aninhados
        // ex: "usuario": { "id": 1 }, "categoria": { "id": 5 }
        return transacaoRepository.save(transacao);
    }

    // Atualizar transação
    @PutMapping("/{id}")
    public Transacao atualizarTransacao(@PathVariable Long id, @RequestBody Transacao transacaoAtualizada) {
        return transacaoRepository.findById(id)
                .map(transacao -> {
                    transacao.setDescricao(transacaoAtualizada.getDescricao());
                    transacao.setValor(transacaoAtualizada.getValor());
                    transacao.setData(transacaoAtualizada.getData());
                    transacao.setTipo(transacaoAtualizada.getTipo());
                    transacao.setCategoria(transacaoAtualizada.getCategoria());
                    transacao.setUsuario(transacaoAtualizada.getUsuario());
                    return transacaoRepository.save(transacao);
                })
                .orElseThrow(() -> new RuntimeException("Transação não encontrada"));
    }

    // Deletar
    @DeleteMapping("/{id}")
    public void deletarTransacao(@PathVariable Long id) {
        transacaoRepository.deleteById(id);
    }
}
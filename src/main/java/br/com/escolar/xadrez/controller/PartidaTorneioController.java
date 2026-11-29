package br.com.escolar.xadrez.controller;

import br.com.escolar.xadrez.entity.PartidaTorneio;
import br.com.escolar.xadrez.repository.PartidaTorneioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partidas-xadrez")
public class PartidaTorneioController {
    @Autowired
    private PartidaTorneioRepository partidaRepository;

    @GetMapping
    public List<PartidaTorneio> listar(){
        return partidaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartidaTorneio> buscarPorId(@PathVariable Long id){
        var partida = partidaRepository.findById(id);
        if(partida.isPresent()) {
            return ResponseEntity.ok(partida.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<PartidaTorneio> cadastrar(@RequestBody PartidaTorneio partida){
        partida.setId(null);
        partida.setVencedor("PENDENTE");
        partida.setFinalizada(false);
        partida.setTempoGastoMinutos(null);
        var novaPartida = partidaRepository.save(partida);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaPartida);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PartidaTorneio> atualizar(@RequestBody PartidaTorneio partida, @PathVariable Long id){
        var existe = partidaRepository.findById(id);
        if (existe.isPresent()){
            var partidaAtual = existe.get();
            partidaAtual.setMesaNumero(partida.getMesaNumero());
            partidaAtual.setJogadorBrancas(partida.getJogadorBrancas());
            partidaAtual.setJogadorNegras(partida.getJogadorNegras());
            var partidaAtualizada = partidaRepository.save(partidaAtual);
            return ResponseEntity.ok(partidaAtualizada);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        var existe = partidaRepository.findById(id);
        if (existe.isPresent()){
            partidaRepository.delete(existe.get());
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
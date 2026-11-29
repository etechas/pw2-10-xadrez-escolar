package br.com.escolar.xadrez.entity;

import jakarta.persistence.*;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="PartidaTorneio")
public class PartidaTorneio {
    @Id
    @Column(name = "ID_PARTIDA")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "NR_MESA")
    private Integer mesaNumero;
    @Column(name = "TX_JOGADOR_BRANCAS")
    private String jogadorBrancas;
    @Column(name = "TX_JOGADOR_PRETAS")
    private String jogadorNegras;
    @Column(name = "TX_VENCEDOR")
    private String vencedor;
    @Column(name = "NR_TEMPO_GASTO_MINUTOS")
    private Integer tempoGastoMinutos;
    @Column(name = "CHK_FINALIZADA")
    private Boolean finalizada;
}

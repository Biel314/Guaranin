package br.edu.fatec.tcc.guaranin.model

import jakarta.persistence.*

@Entity
@Table(
    name = "tb_historico_sessoes_uso",
    indexes = [
        Index(name = "idx_historico_sessoes_by_usuario", columnList = "usuario_id"),
    ]
)
class HistoricoSessoesUso(
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id: Long? = null,

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    var usuario: Usuario? = null
) {
}
package br.edu.fatec.tcc.guaranin.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToOne
import jakarta.persistence.PrimaryKeyJoinColumn
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(
    name = "tb_aplicativo_historico",
    indexes = [
        Index(name = "idx_aplicativo_historico_by_usuario_aplicativo", columnList = "id_usuario_aplicativo"),
        Index(name = "idx_aplicativo_historico_by_data_hora_acesso", columnList = "data_hora_acesso"),
    ]
)
class AplicativoHistorico (
    @Id
    @Column(name="id_aplicativo_historico", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id: UUID? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_aplicativo", nullable = false)
    var usuarioAplicativo: UsuarioAplicativo,

    @Column(name="data_hora_acesso", nullable = true)
    var dataHoraAcesso: LocalDateTime

) {
}
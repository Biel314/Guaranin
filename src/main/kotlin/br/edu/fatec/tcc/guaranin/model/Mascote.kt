package br.edu.fatec.tcc.guaranin.model

import jakarta.persistence.*
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.Size
import java.time.LocalDate
import java.util.UUID

@Entity
@Table(
    name = "tb_mascote",
    indexes = [
        Index(name = "idx_mascote_by_usuario", columnList = "id_usuario"),
    ]
)
class Mascote(
    @Id
    @Column(name = "id_mascote", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id: UUID? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    var usuario: Usuario? = null,


    @Size(
        min = 3, max = 255,
        message = "O nome do mascote deve ter entre 3 e 255 caracteres"
    )
    var nome: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    var estado: Estado? = Estado.SAUDAVEL,

    @Enumerated(EnumType.STRING)
    @Column(name = "humor", nullable = false)
    var humor: Humor? = Humor.FELIZ,

    @Column(name = "nivel", nullable = false)
    var nivel: Int? = 1,

    @Column(name = "experiencia", nullable = false)
    var experiencia: Int? = 0,

    @Column(nullable = false)
    @Min (
        value = 0,
        message = "pontos de vida não podem ser menor que 0"
    )
    @Max(
        value = 7,
        message = "pontos de vida não podem passar de 7"
    )
    var pontosVida: Int? = 7,

    @Column(name = "data_morte", nullable = true)
    var dataMorte: LocalDate? = null
) {
    constructor() : this(null, null, "Guaranin", Estado.SAUDAVEL, Humor.FELIZ, 1, 0, 7, null)
}
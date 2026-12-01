package br.edu.fatec.tcc.guaranin.model

import jakarta.persistence.*
import jakarta.validation.constraints.Size
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "tb_refresh_token")
class RefreshToken(
    @Id
    @Column(name = "id_refresh_token", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id: UUID? = null,

    @Column(name = "id_dispositivo", nullable = false)
    var idDispositivo: UUID? = null,
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    var usuario: Usuario,
    
    @Column(name = "hash_token", nullable = false)
    @Size(min = 64, max = 64, message = "Criptografia deve ter 64 caracteres")
    var hashToken: String,
    
    @Column(name = "expira_em", nullable = false)
    var expiraEm: LocalDateTime,
    
    @Column(name = "criado_em", nullable = false)
    var criadoEm: LocalDateTime,
    
    @Column(name = "revogado_em", nullable = true)
    var revogadoEm: LocalDateTime? = null

) {
}
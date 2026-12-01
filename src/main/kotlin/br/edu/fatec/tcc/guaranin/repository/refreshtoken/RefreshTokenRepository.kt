package br.edu.fatec.tcc.guaranin.repository.refreshtoken

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import org.hibernate.internal.util.Optional
import java.util.UUID
import br.edu.fatec.tcc.guaranin.model.RefreshToken

@Repository
interface RefreshTokenRepository : JpaRepository<RefreshToken, UUID> {

    fun findByHash(
        hashToken: String
    ): Optional<RefreshToken> 
    
    fun findAllByUsuarioId(
        usuarioId: UUID
    ): List<RefreshToken>
        
}
package br.edu.fatec.tcc.guaranin.repository.refreshtoken

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface RefreshTokenRepository :
    JpaRepository<RefreshToken, UUID>
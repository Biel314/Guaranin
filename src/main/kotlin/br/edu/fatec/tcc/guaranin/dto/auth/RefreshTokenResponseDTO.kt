package br.edu.fatec.tcc.guaranin.dto.auth

class RefreshTokenResponseDTO(
    val accessToken: String,
    val expiraEm: Long
) {
}
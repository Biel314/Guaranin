package br.edu.fatec.tcc.guaranin.dto.auth

data class LoginResponseDTO(
    val accessToken: String,
    val refreshToken: String,
    val expiraEm: Long
)
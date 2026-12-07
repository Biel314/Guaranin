package br.edu.fatec.tcc.guaranin.controller.auth

import br.edu.fatec.tcc.guaranin.dto.auth.LoginRequestDTO
import br.edu.fatec.tcc.guaranin.dto.auth.LoginResponseDTO
import br.edu.fatec.tcc.guaranin.dto.auth.RefreshTokenResponseDTO
import br.edu.fatec.tcc.guaranin.dto.auth.RefreshTokenRequestDTO
import br.edu.fatec.tcc.guaranin.service.auth.AuthService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import br.edu.fatec.tcc.guaranin.dto.ApiErrorDTO

@RestController
@RequestMapping("/api/v1/auth")
class AuthAPIController(
    private val authService: AuthService
) {
    @PostMapping("/login")
    @Operation(
        summary = "Realiza login com uma conta no sistema",
        description = "Faz o login do usuário e devolve um token temporário de sessão"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Login realizado com sucesso",
                content = [Content(schema = Schema(implementation = LoginResponseDTO::class))]
            ),
            ApiResponse(
                responseCode = "400",
                description = "Email ou senha invalidos",
                content = [Content(schema = Schema(implementation = ApiErrorDTO::class))]
            ),
            ApiResponse(
                responseCode = "404",
                description = "Usuario nao encontrado",
                content = [Content(schema = Schema(implementation = ApiErrorDTO::class))]
            ),
            ApiResponse(
                responseCode = "500",
                description = "Erro interno",
                content = [Content(schema = Schema(implementation = ApiErrorDTO::class))]
            )
        ]
    )
    fun login(
        @Valid
        @RequestBody dto: LoginRequestDTO
    ): LoginResponseDTO {
        return authService.login(dto)
    }


    @PostMapping("/refresh")
    @Operation(
        summary = "Renova um access token",
        description = """
            Recebe um refresh token válido e gera um novo access token
            sem exigir que o usuário informe novamente suas credenciais.
        """
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Access token renovado com sucesso",
                content = [
                    Content(
                        schema = Schema(
                            implementation = RefreshTokenResponseDTO::class
                        )
                    )
                ]
            ),

            ApiResponse(
                responseCode = "400",
                description = "Refresh token inválido",
                content = [
                    Content(
                        schema = Schema(
                            implementation = ApiErrorDTO::class
                        )
                    )
                ]
            ),

            ApiResponse(
                responseCode = "401",
                description = "Refresh token expirado ou revogado",
                content = [
                    Content(
                        schema = Schema(
                            implementation = ApiErrorDTO::class
                        )
                    )
                ]
            ),

            ApiResponse(
                responseCode = "500",
                description = "Erro interno",
                content = [
                    Content(
                        schema = Schema(
                            implementation = ApiErrorDTO::class
                        )
                    )
                ]
            )
        ]
    )
    fun refresh(
        @Valid
        @RequestBody
        dto: RefreshTokenRequestDTO
    ): RefreshTokenResponseDTO {

        return authService.refresh(dto)
    }
    
    @PostMapping("/logout")
    @Operation(
        summary = "Encerra a sessão do usuário",
        description = """
            Revoga o refresh token informado,
            impedindo novas renovações de access token.
        """
    )
    @ApiResponses(
        value = [

            ApiResponse(
                responseCode = "204",
                description = "Logout realizado com sucesso"
            ),

            ApiResponse(
                responseCode = "400",
                description = "Refresh token inválido",
                content = [
                    Content(
                        schema = Schema(
                            implementation = ApiErrorDTO::class
                        )
                    )
                ]
            ),

            ApiResponse(
                responseCode = "401",
                description = "Refresh token expirado ou já revogado",
                content = [
                    Content(
                        schema = Schema(
                            implementation = ApiErrorDTO::class
                        )
                    )
                ]
            ),

            ApiResponse(
                responseCode = "500",
                description = "Erro interno",
                content = [
                    Content(
                        schema = Schema(
                            implementation = ApiErrorDTO::class
                        )
                    )
                ]
            )
        ]
    )
    fun logout(
        @RequestBody
        dto: RefreshTokenRequestDTO
    ) {

        authService.logout(dto)
    }

}
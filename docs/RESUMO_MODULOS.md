# Resumo dos Módulos do Guaranin

Este documento descreve as responsabilidades de cada módulo/pacote da aplicação Guaranin, uma API REST para combate à dependência digital.

---

## 1. Configuração (`config/`)

| Arquivo | Responsabilidade |
|---------|------------------|
| `DebugConfig.kt` | Configurações específicas para ambiente de desenvolvimento/depuração |
| `JwtConfig.kt` | Configurações do JWT (chaves, expiração, algoritmos) |
| `PasswordConfig.kt` | Configurações de codificação de senhas (BCrypt, strength) |
| `SecurityConfig.kt` | Configuração principal do Spring Security (cadeia de filtros, regras de acesso) |
| `SecurityServiceConfig.kt` | Configuração de beans de serviços de segurança |
| `WebConfig.kt` | Configurações web (CORS, interceptors, message converters) |

---

## 2. Controladores (`controller/`)

### 2.1 Aplicativo Monitorado (`aplicativomonitorado/`)
| Controlador | Responsabilidade |
|-------------|------------------|
| `AplicativoHistoricoAPIController.kt` | Endpoints REST para histórico de uso de aplicativos monitorados |
| `AplicativoMonitoradoAPIController.kt` | CRUD REST de aplicativos monitorados |
| `AplicativoMonitoradoAPIExceptionHandler.kt` | Tratamento de exceções específicas da API de aplicativos |
| `AplicativoMonitoradoWebController.kt` | Controlador para views web (Thymeleaf) de aplicativos monitorados |

### 2.2 Autenticação (`auth/`)
| Controlador | Responsabilidade |
|-------------|------------------|
| `AuthAPIController.kt` | Endpoints de login, refresh token, logout |

### 2.3 Mascote (`mascote/`)
| Controlador | Responsabilidade |
|-------------|------------------|
| `MascoteAPIController.kt` | CRUD REST de mascotes |
| `MascoteAPIExceptionHandler.kt` | Tratamento de exceções da API de mascotes |
| `MascoteWebController.kt` | Controlador para views web de mascotes |

### 2.4 URL Monitorada (`urlmonitorada/`)
| Controlador | Responsabilidade |
|-------------|------------------|
| `URLHistoricoAPIController.kt` | Endpoints REST para histórico de acesso a URLs |
| `URLHistoricoAPIExceptionHandler.kt` | Tratamento de exceções do histórico de URLs |
| `URLMonitoradaAPIController.kt` | CRUD REST de URLs monitoradas |
| `URLMonitoradaAPIExceptionHandler.kt` | Tratamento de exceções de URLs monitoradas |
| `URLMonitoradaWebController.kt` | Controlador para views web de URLs monitoradas |

### 2.5 Usuário (`usuario/`)
| Controlador | Responsabilidade |
|-------------|------------------|
| `UsuarioAPIController.kt` | CRUD REST de usuários |
| `UsuarioAPIExceptionHandler.kt` | Tratamento de exceções de usuários |
| `UsuarioURLAPIController.kt` | Endpoints REST para associação usuário-URL |
| `UsuarioURLAPIExceptionHandler.kt` | Tratamento de exceções de associação usuário-URL |
| `UsuarioWebController.kt` | Controlador para views web de usuários |

### 2.6 Global
| Controlador | Responsabilidade |
|-------------|------------------|
| `GlobalAPIExceptionHandler.kt` | Manipulador global de exceções para toda a API |

---

## 3. Depuração (`debug/`)
| Controlador | Responsabilidade |
|-------------|------------------|
| `DebugUsuarioAPIController.kt` | Endpoints de depuração para usuários (apenas em ambiente dev) |

---

## 4. DTOs (`dto/`)

### 4.1 Aplicativo Monitorado (`aplicativomonitorado/`)
| DTO | Responsabilidade |
|-----|------------------|
| `AplicativoHistoricoCreateDTO.kt` | Dados para criação de registro de histórico |
| `AplicativoHistoricoResponseDTO.kt` | Resposta com dados do histórico |
| `AplicativoMonitoradoCreateDTO.kt` | Dados para criação de aplicativo monitorado |
| `AplicativoMonitoradoResponseDTO.kt` | Resposta com dados do aplicativo monitorado |
| `AplicativoMonitoradoUpdateDTO.kt` | Dados para atualização de aplicativo monitorado |

### 4.2 Autenticação (`auth/`)
| DTO | Responsabilidade |
|-----|------------------|
| `LoginRequestDTO.kt` | Credenciais de login |
| `LoginResponseDTO.kt` | Tokens de acesso e refresh |
| `RefreshTokenRequestDTO.kt` | Token de refresh para renovação |
| `RefreshTokenResponseDTO.kt` | Novo token de acesso |

### 4.3 Mascote (`mascote/`)
| DTO | Responsabilidade |
|-----|------------------|
| `MascoteCreateDTO.kt` | Dados para criação de mascote |
| `MascoteResponseDTO.kt` | Resposta com dados do mascote |
| `MascoteUpdateDTO.kt` | Dados para atualização de mascote |

### 4.4 Meta (`meta/`)
| DTO | Responsabilidade |
|-----|------------------|
| `MetaCreateDTO.kt` | Dados para criação de meta |
| `MetaResponseDTO.kt` | Resposta com dados da meta |
| `MetaUpdateDTO.kt` | Dados para atualização de meta |

### 4.5 URL Monitorada (`urlmonitorada/`)
| DTO | Responsabilidade |
|-----|------------------|
| `URLHistoricoCreateDTO.kt` | Dados para criação de histórico de URL |
| `URLHistoricoResponseDTO.kt` | Resposta com dados do histórico |
| `URLHistoricoUpdateDTO.kt` | Dados para atualização de histórico |
| `URLMonitoradaCreateDTO.kt` | Dados para criação de URL monitorada |
| `URLMonitoradaResponseDTO.kt` | Resposta com dados da URL monitorada |
| `URLMonitoradaUpdateDTO.kt` | Dados para atualização de URL monitorada |

### 4.6 Usuário (`usuario/`)
| DTO | Responsabilidade |
|-----|------------------|
| `UsuarioAplicativoCreateDTO.kt` | Dados para associar usuário a aplicativo |
| `UsuarioAplicativoResponseDTO.kt` | Resposta da associação usuário-aplicativo |
| `UsuarioCreateDTO.kt` | Dados para criação de usuário |
| `UsuarioResponseDTO.kt` | Resposta com dados do usuário |
| `UsuarioUpdateDTO.kt` | Dados para atualização de usuário |
| `UsuarioURLCreateDTO.kt` | Dados para associar usuário a URL |
| `UsuarioURLResponseDTO.kt` | Resposta da associação usuário-URL |
| `UsuarioURLUpdateDTO.kt` | Dados para atualização de associação |

### 4.7 Comum
| DTO | Responsabilidade |
|-----|------------------|
| `ApiErrorDTO.kt` | Estrutura padrão de erro da API |

---

## 5. Exceções (`exception/`)

### 5.1 Aplicativo Monitorado (`aplicativomonitorado/`)
| Exceção | Responsabilidade |
|---------|------------------|
| `AplicativoHistoricoNotFoundException.kt` | Histórico de aplicativo não encontrado |
| `AplicativoMonitoradoNotFoundException.kt` | Aplicativo monitorado não encontrado |
| `DataHoraHistoricoInvalidoException.kt` | Data/hora inválida para histórico |
| `FiltroHistoricoInvalidoException.kt` | Filtro de histórico inválido |

### 5.2 Mascote (`mascote/`)
| Exceção | Responsabilidade |
|---------|------------------|
| `MascoteNotFoundException.kt` | Mascote não encontrado |
| `MascoteVivoException.kt` | Operação inválida em mascote vivo |

### 5.3 Segurança (`security/`)
| Exceção | Responsabilidade |
|---------|------------------|
| `CredenciaisInvalidasException.kt` | Credenciais de login inválidas |
| `PasswordEncodingException.kt` | Erro na codificação de senha |

### 5.4 URL Monitorada (`urlmonitorada/`)
| Exceção | Responsabilidade |
|---------|------------------|
| `URLHistoricoNotFoundException.kt` | Histórico de URL não encontrado |
| `URLMonitoradaNotFoundException.kt` | URL monitorada não encontrada |

### 5.5 Usuário (`usuario/`)
| Exceção | Responsabilidade |
|---------|------------------|
| `UsuarioAplicativoJaExisteException.kt` | Associação usuário-aplicativo já existe |
| `UsuarioAplicativoNotFoundException.kt` | Associação usuário-aplicativo não encontrada |
| `UsuarioNotFoundException.kt` | Usuário não encontrado |
| `UsuarioURLNotFoundException.kt` | Associação usuário-URL não encontrada |

### 5.6 Comuns
| Exceção | Responsabilidade |
|---------|------------------|
| `APIException.kt` | Exceção base da API |
| `APIKeyInvalidException.kt` | Chave de API inválida |
| `APIKeyNotProvidedException.kt` | Chave de API não fornecida |
| `InvalidDTOException.kt` | DTO inválido |

---

## 6. Interceptadores (`interceptor/`)
| Componente | Responsabilidade |
|------------|------------------|
| `ApiKeyInterceptor.kt` | Intercepta requisições para validar API Key |

---

## 7. Legado (`legacy/`)
| Serviço | Responsabilidade |
|---------|------------------|
| `LegacyURLMonitoradaService.kt` | Serviço legado para URLs monitoradas |
| `LegacyUsuarioService.kt` | Serviço legado para usuários |

---

## 8. Mapeadores (`mapper/`)

### 8.1 Aplicativo Monitorado (`aplicativomonitorado/`)
| Mapper | Responsabilidade |
|--------|------------------|
| `AplicativoHistoricoMapper.kt` | Conversão entre entidade e DTO de histórico |
| `AplicativoMonitoradoMapper.kt` | Conversão entre entidade e DTO de aplicativo |

### 8.2 Mascote (`mascote/`)
| Mapper | Responsabilidade |
|--------|------------------|
| `MascoteMapper.kt` | Conversão entre entidade e DTO de mascote |

### 8.3 URL Monitorada (`urlmonitorada/`)
| Mapper | Responsabilidade |
|--------|------------------|
| `URLHistoricoMapper.kt` | Conversão entre entidade e DTO de histórico de URL |
| `URLMonitoradaMapper.kt` | Conversão entre entidade e DTO de URL monitorada |

### 8.4 Usuário (`usuario/`)
| Mapper | Responsabilidade |
|--------|------------------|
| `UsuarioAplicativoMapper.kt` | Conversão entre entidade e DTO de associação usuário-aplicativo |
| `UsuarioMapper.kt` | Conversão entre entidade e DTO de usuário |
| `UsuarioURLMapper.kt` | Conversão entre entidade e DTO de associação usuário-URL |

---

## 9. Modelos (`model/`)
| Modelo | Responsabilidade |
|--------|------------------|
| `AplicativoHistorico.kt` | Registro de uso de aplicativo monitorado |
| `AplicativoMonitorado.kt` | Aplicativo monitorado pelo usuário |
| `Estado.kt` | Enum de estados (ativo/inativo) |
| `HistoricoSessoesUso.kt` | Histórico de sessões de uso |
| `Humor.kt` | Enum de humores do mascote |
| `Mascote.kt` | Mascote virtual do usuário |
| `Meta.kt` | Metas de uso definidas pelo usuário |
| `RefreshToken.kt` | Token de renovação de acesso |
| `URLHistorico.kt` | Registro de acesso a URL monitorada |
| `URLMonitorada.kt` | URL monitorada pelo usuário |
| `Usuario.kt` | Usuário do sistema com suporte a múltiplos perfis (roles) via `MutableSet<String>` |
| `UsuarioAplicativo.kt` | Associação usuário-aplicativo monitorado |
| `UsuarioURL.kt` | Associação usuário-URL monitorada |

---

## 10. Repositórios (`repository/`)

### 10.1 Aplicativo Monitorado (`aplicativomonitorado/`)
| Repositório | Responsabilidade |
|-------------|------------------|
| `AplicativoHistoricoRepository.kt` | Acesso a dados de histórico de aplicativos |
| `AplicativoMonitoradoRepository.kt` | Acesso a dados de aplicativos monitorados |

### 10.2 Mascote (`mascote/`)
| Repositório | Responsabilidade |
|-------------|------------------|
| `MascoteRepository.kt` | Acesso a dados de mascotes |

### 10.3 Meta (`meta/`)
| Repositório | Responsabilidade |
|-------------|------------------|
| `MetaRepository.kt` | Acesso a dados de metas |

### 10.4 Refresh Token (`refreshtoken/`)
| Repositório | Responsabilidade |
|-------------|------------------|
| `RefreshTokenRepository.kt` | Acesso a dados de refresh tokens |

### 10.5 URL Monitorada (`urlmonitorada/`)
| Repositório | Responsabilidade |
|-------------|------------------|
| `URLHistoricoRepository.kt` | Acesso a dados de histórico de URLs |
| `URLMonitoradaRepository.kt` | Acesso a dados de URLs monitoradas |

### 10.6 Usuário (`usuario/`)
| Repositório | Responsabilidade |
|-------------|------------------|
| `UsuarioAplicativoRepository.kt` | Acesso a associações usuário-aplicativo |
| `UsuarioRepository.kt` | Acesso a dados de usuários |
| `UsuarioURLRepository.kt` | Acesso a associações usuário-URL |

---

## 11. Segurança (`security/`)
| Componente | Responsabilidade |
|------------|------------------|
| `JwtAuthenticationFilter.kt` | Filtro de autenticação JWT que extrai authorities do token e popula `SecurityContext` |
| `JwtSecurityService.kt` | Implementação de `SecurityService` para obter ID do usuário autenticado e validar acesso a recursos |
| `JwtService.kt` | Geração e validação de tokens JWT; **corrigida conversão de `perfis` (MutableSet) para List ao emitir claim `roles`** |
| `SecurityService.kt` | Interface principal de operações de segurança (obter usuário logado, validar acesso) |
| `TokenHashService.kt` | Hash seguro de tokens (refresh tokens) usando BCrypt para armazenamento no banco |

---

## 12. Serviços (`service/`)

### 12.1 Aplicativo Monitorado (`aplicativomonitorado/`)
| Serviço | Responsabilidade |
|---------|------------------|
| `AplicativoHistoricoService.kt` | Lógica de negócio para histórico de aplicativos |
| `AplicativoMonitoradoService.kt` | Lógica de negócio para aplicativos monitorados |

### 12.2 Autenticação (`auth/`)
| Serviço | Responsabilidade |
|---------|------------------|
| `AuthService.kt` | Lógica de autenticação (login, refresh, logout) |

### 12.3 Mascote (`mascote/`)
| Serviço | Responsabilidade |
|---------|------------------|
| `MascoteService.kt` | Lógica de negócio para mascotes |

### 12.4 URL Monitorada (`urlmonitorada/`)
| Serviço | Responsabilidade |
|---------|------------------|
| `URLHistoricoService.kt` | Lógica de negócio para histórico de URLs |
| `URLMonitoradaLinkNormalizer.kt` | Normalização de URLs |
| `URLMonitoradaService.kt` | Lógica de negócio para URLs monitoradas |

### 12.5 Usuário (`usuario/`)
| Serviço | Responsabilidade |
|---------|------------------|
| `UsuarioAplicativoService.kt` | Lógica de associação usuário-aplicativo |
| `UsuarioService.kt` | Lógica de negócio para usuários |
| `UsuarioURLService.kt` | Lógica de associação usuário-URL |

---

## 13. Validação (`validation/`)

### 13.1 URL Monitorada (`urlmonitorada/`)
| Validador | Responsabilidade |
|-----------|------------------|
| `IpValidator.kt` | Validação de endereços IP |
| `URLValidator.kt` | Validação de URLs |
| `ValidIp.kt` | Anotação para validação de IP |
| `ValidUrl.kt` | Anotação para validação de URL |

### 13.2 Usuário (`usuario/`)
| Validador | Responsabilidade |
|-----------|------------------|
| `ApelidoValidator.kt` | Validação de apelido |
| `EmailValidator.kt` | Validação de e-mail |
| `SenhaValidator.kt` | Validação de senha |
| `ValidApelido.kt` | Anotação para validação de apelido |
| `ValidEmail.kt` | Anotação para validação de e-mail |
| `ValidSenha.kt` | Anotação para validação de senha |

### 13.3 Comum
| Componente | Responsabilidade |
|------------|------------------|
| `RegexPatterns.kt` | Padrões regex centralizados para validações |

---

## 14. Aplicação Principal
| Arquivo | Responsabilidade |
|---------|------------------|
| `GuaraninApplication.kt` | Classe principal de inicialização do Spring Boot |

---

## 15. Recursos (`resources/`)

### 15.1 Banco de Dados (`database/`)
| Arquivo | Responsabilidade |
|---------|------------------|
| `guaranin.sql` | Script de criação do banco de dados |

### 15.2 Estáticos (`static/`)
| Arquivo | Responsabilidade |
|---------|------------------|
| `style.css` | Estilos CSS para views web |

### 15.3 Templates (`templates/`)
#### Mascote (`mascote/`)
| Template | Responsabilidade |
|----------|------------------|
| `editar.html` | Página de edição de mascote |
| `listar.html` | Listagem de mascotes |
| `novo.html` | Criação de novo mascote |
| `visualizar.html` | Visualização de mascote |

#### URL Monitorado (`url-monitorado/`)
| Template | Responsabilidade |
|----------|------------------|
| `editar.html` | Edição de URL monitorada |
| `listar.html` | Listagem de URLs monitoradas |
| `novo.html` | Cadastro de nova URL monitorada |

#### Usuário (`usuario/`)
| Template | Responsabilidade |
|----------|------------------|
| `editar.html` | Edição de usuário |
| `listar.html` | Listagem de usuários |
| `novo.html` | Cadastro de novo usuário |

### 15.4 Configuração
| Arquivo | Responsabilidade |
|---------|------------------|
| `application.yml` | Configurações da aplicação (banco, porta, JWT, etc.) |

---

## 16. Testes (`test/`)
| Arquivo | Responsabilidade |
|---------|------------------|
| `GuaraninApplicationTests.kt` | Testes de integração básicos da aplicação |

---

## Resumo Arquitetural

A aplicação segue uma arquitetura em camadas bem definida:

1. **Camada de Apresentação** (`controller/`) - Endpoints REST e controladores web
2. **Camada de Transferência** (`dto/`) - Objetos de transferência de dados
3. **Camada de Negócio** (`service/`) - Regras de negócio e orquestração
4. **Camada de Acesso a Dados** (`repository/`) - Persistência e consultas
5. **Camada de Domínio** (`model/`) - Entidades e enums do domínio
6. **Camada Transversal** - Segurança, validação, exceções, mapeamento, configuração

Cada domínio (usuário, aplicativo monitorado, URL monitorada, mascote, autenticação) é isolado em seus próprios pacotes, promovendo alta coesão e baixo acoplamento.

### Atualizações Recentes (Segurança & Usuário)

- **Modelo `Usuario`**: Campo `perfis` modelado como `MutableSet<String>` (via `@ElementCollection`) para suportar múltiplos roles simultâneos (ex: `ROLE_USER`, `ROLE_ADMIN`), evitando duplicatas e alinhado ao contrato do Spring Security (`Collection<GrantedAuthority>`).
- **`JwtService.gerarToken()`**: Corrigida serialização do claim `roles` convertendo `usuario.perfis.toList()` — `Set` não faz *cast* direto para `List`.
- **`JwtAuthenticationFilter`**: Extrai authorities do claim `roles` do JWT e cria `SimpleGrantedAuthority` para popular `SecurityContextHolder`.
- **`TokenHashService`**: Isolado para hashing de refresh tokens com BCrypt (strength 12), separado do `PasswordEncoder` de senhas de usuário.
- **`JwtSecurityService`**: Implementa `SecurityService` provendo `getUsuarioLogadoId()` (lê `authentication.name` = subject do JWT = user ID) e `validarUsuario()` com `AccessDeniedException` se IDs divergirem.
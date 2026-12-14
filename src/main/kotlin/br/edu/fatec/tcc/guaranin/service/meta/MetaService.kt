package br.edu.fatec.tcc.guaranin.service.meta

import br.edu.fatec.tcc.guaranin.config.DebugConfig
import br.edu.fatec.tcc.guaranin.dto.meta.MetaCreateDTO
import br.edu.fatec.tcc.guaranin.dto.meta.MetaResponseDTO
import br.edu.fatec.tcc.guaranin.dto.meta.MetaUpdateDTO
import br.edu.fatec.tcc.guaranin.exception.InvalidDTOException
import br.edu.fatec.tcc.guaranin.exception.meta.MetaNotFoundException
import br.edu.fatec.tcc.guaranin.exception.usuario.UsuarioNotFoundException
import br.edu.fatec.tcc.guaranin.model.Meta
import br.edu.fatec.tcc.guaranin.mapper.meta.MetaMapper
import br.edu.fatec.tcc.guaranin.repository.meta.MetaRepository
import br.edu.fatec.tcc.guaranin.repository.usuario.UsuarioRepository
import br.edu.fatec.tcc.guaranin.security.SecurityService
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

/**
 * Serviço de regras de negócio para [Meta] (CRUD).
 */
@Service
class MetaService (
    private val metaMapper: MetaMapper,
    private val metaRepository: MetaRepository,
    private val usuarioRepository: UsuarioRepository,
    private val securityService: SecurityService,
    private val debugConfig: DebugConfig,
){
    private fun getUsuarioId(meta: Meta): UUID {
        val usuarioid = meta.usuario?.id
            ?: throw IllegalStateException(
                "Meta sem usuário associado"
            )

        return usuarioid
    }

    private fun validarDonoMeta(meta: Meta) {
        securityService.validarUsuario(
            getUsuarioId(meta)
        )
    }

    // Administradores
    // Busca todos as Metas de todos os usuarios
    @Transactional(readOnly = true)
    fun findAllAdmin(pageable: Pageable): Page<MetaResponseDTO> {
        return metaRepository.findAll(pageable)
            .map { metaMapper.toResponseDTO(it) }
    }

    // Busca uma meta por id, não importa qual seja!
    @Transactional(readOnly = true)
    fun findByIdAdmin(id: UUID): MetaResponseDTO {
        val meta = metaRepository.findById(id)
            .orElseThrow { MetaNotFoundException() }

        println("id usuario: ${meta.usuario}")
        println("apelido usuario: ${meta.usuario?.apelido}")

        return metaMapper.toResponseDTO(meta)
    }

    // Geral
    // Busca uma meta atráves de seu usuário!
    @Transactional(readOnly = true)
    fun findById(id: UUID): MetaResponseDTO {
        val meta = metaRepository.findById(id)
            .orElseThrow { MetaNotFoundException() }

        validarDonoMeta(meta)

        println("id usuario: ${meta.usuario}")
        println("apelido usuario: ${meta.usuario?.apelido}")

        return metaMapper.toResponseDTO(meta)
    }

    @Transactional(readOnly = true)
    fun findAllByUsuarioIdAndTituloContainingIgnoreCase(titulo: String, pageable: Pageable): Page<MetaResponseDTO> {
        val usuarioId = securityService.getUsuarioLogadoId()

        return metaRepository.findAllByUsuarioIdAndTituloContainingIgnoreCase(usuarioId, titulo, pageable)
            .map { metaMapper.toResponseDTO(it) }
    }

    @Transactional(readOnly = true)
    fun findAllByUsuarioId(
        pageable: Pageable
    ): Page<MetaResponseDTO> {
        val usuarioId = securityService.getUsuarioLogadoId()

        val meta = metaRepository
            .findByUsuarioId(usuarioId, pageable)

        println("TOTAL = ${meta.totalElements}")

        return meta.map {
            metaMapper.toResponseDTO(it)
        }
    }

    @Transactional
    fun create(
        metaCreateDTO: MetaCreateDTO,
    ): MetaResponseDTO {
        val usuarioId = securityService.getUsuarioLogadoId()

        val usuario = usuarioRepository.findById(usuarioId)
            .orElseThrow { UsuarioNotFoundException() }

        val meta = metaMapper.toEntity(metaCreateDTO)

        meta.usuario = usuario

        val metaSalvo = metaRepository.save(meta)

        println("USUARIO ID: ${metaSalvo.usuario?.id}")
        println("USUARIO APELIDO: ${metaSalvo.usuario?.apelido}")

        return metaMapper.toResponseDTO(metaSalvo)
    }

    @Transactional
    fun update(metaUpdateDTO: MetaUpdateDTO): MetaResponseDTO {
        val uuid = metaUpdateDTO.id ?: throw InvalidDTOException()

        return update(uuid, metaUpdateDTO)
    }

    @Transactional
    fun update(id: UUID, metaUpdateDTO: MetaUpdateDTO): MetaResponseDTO {
        val meta = metaRepository.findById(id)
            .orElseThrow { MetaNotFoundException() }
        metaMapper.updateEntityFromDTO(metaUpdateDTO, meta)

        validarDonoMeta(meta)

        return metaMapper.toResponseDTO(metaRepository.save(meta))
    }

    @Transactional
    fun delete(id: UUID): MetaResponseDTO {
        val meta = metaRepository.findById(id)
            .orElseThrow { MetaNotFoundException() }

        validarDonoMeta(meta)

        metaRepository.delete(meta)
        return metaMapper.toResponseDTO(meta)
    }

    /**
     * Busca uma meta pelo ID e o converte para [MetaUpdateDTO] para fins de edição no formulário.
     *
     * @param id identificador único da meta ([UUID]).
     * @return DTO contendo os dados atuais da meta.
     * @throws MetaNotFoundException se a meta não for encontrada.
     */
    @Transactional(readOnly = true)
    fun findByIdForUpdate(id: UUID): MetaUpdateDTO {
        val meta = metaRepository.findById(id)
            .orElseThrow { MetaNotFoundException() }

        validarDonoMeta(meta)

        return metaMapper.toUpdateDTO(meta)
    }

    fun toEntity(metaUpdateDTO: MetaUpdateDTO): Meta {
        return metaMapper.toEntity(metaUpdateDTO)
    }

    fun toEntity(metaCreateDTO: MetaCreateDTO): Meta {
        return metaMapper.toEntity(metaCreateDTO)
    }
}
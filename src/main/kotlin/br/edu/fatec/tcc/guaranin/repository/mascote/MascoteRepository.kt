package br.edu.fatec.tcc.guaranin.repository.mascote

import br.edu.fatec.tcc.guaranin.model.Estado
import br.edu.fatec.tcc.guaranin.model.Mascote
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*


/**
 * Repositório de persistência para a entidade [Mascote].
 *
 *
 * Estende [JpaRepository], herdando automaticamente as operações
 * de CRUD padrão (salvar, buscar por id, listar, deletar, etc.), sem
 * necessidade de implementação manual.
 *
 *
 * A anotação [Repository] marca esta interface como um bean
 * gerenciado pelo Spring, permitindo sua injeção via construtor em
 * services e outros componentes.
 */
@Repository
interface MascoteRepository : JpaRepository<Mascote, UUID> {


    fun findByNome(nome: String?): Optional<Mascote>

    fun findAllByUsuarioIdAndNomeContainingIgnoreCase(usuarioId: UUID, nome: String, pageable: Pageable): Page<Mascote>

    fun findAllByNomeContainingIgnoreCase(nome: String, pageable: Pageable): Page<Mascote>

    fun findByEstado(estado: Estado): Optional<Mascote>

    fun findAllByEstadoNot(morto: Estado, pageable: Pageable): Page<Mascote>

    fun findByEstadoNot(morto: Estado): Optional<Mascote>

    fun findByUsuarioIdAndEstadoNot(usuarioId: UUID, morto: Estado): Optional<Mascote>

    fun findAllByUsuarioIdAndEstadoMORTO(usuarioId: UUID, morto: Estado, pageable: Pageable): Page<Mascote>

    fun findAllByEstadoMORTO(estado: Estado, pageable: Pageable): Page<Mascote>

    fun findByUsuarioId(usuarioId: UUID): Optional<Mascote>

    fun findByUsuarioId(usuarioId: UUID, pageable: Pageable): Page<Mascote>

    fun findByUsuarioIdAndEstado(usuarioId: UUID, estado: Estado): Optional<Mascote>
    fun existsByUsuarioIdAndEstadoNot(usuarioId: UUID, morto: Estado): Boolean
}

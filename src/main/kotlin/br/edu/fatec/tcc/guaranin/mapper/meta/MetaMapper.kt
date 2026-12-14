package br.edu.fatec.tcc.guaranin.mapper.meta

import br.edu.fatec.tcc.guaranin.dto.meta.MetaCreateDTO
import br.edu.fatec.tcc.guaranin.dto.meta.MetaResponseDTO
import br.edu.fatec.tcc.guaranin.dto.meta.MetaUpdateDTO
import br.edu.fatec.tcc.guaranin.model.Meta
import org.mapstruct.*

/**
 * Mapper responsável pela conversão entre a entidade [Meta] e seus respectivos DTOs.
 *
 * A implementação desta interface é gerada automaticamente em tempo de compilação
 * pelo MapStruct (via kapt) e registrada como um bean Spring, graças a
 * `componentModel = "spring"`.
 *
 * Campos do DTO de destino que não possuem correspondência na origem são
 * silenciosamente ignorados ([ReportingPolicy.IGNORE]), evitando warnings
 * de compilação para mapeamentos parciais intencionais (ex.: `id`, `password`).
 */
@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
interface MetaMapper {

    /**
     * Converte uma entidade [Meta] persistida em um [MetaResponseDTO],
     * adequado para ser exposto por endpoints da API (sem dados sensíveis
     * como a senha).
     *
     * @param meta entidade de origem, já persistida no banco de dados.
     * @return DTO de saída pronto para serialização.
     */
    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "usuario.apelido", target = "usuarioApelido")
    fun toResponseDTO(meta: Meta): MetaResponseDTO

    /**
     * Converte uma entidade [Meta] persistida em um [MetaUpdateDTO],
     * utilizado para preencher o formulário de edição.
     *
     * @param meta entidade de origem.
     * @return DTO de atualização correspondente.
     */
    fun toUpdateDTO(meta: Meta): MetaUpdateDTO

    /**
     * Converte um [MetaCreateDTO], recebido na requisição de cadastro,
     * em uma nova entidade [Meta].
     *
     * O campo `id` é ignorado no mapeamento, pois é gerado pelo banco de
     * dados na persistência.
     *
     * @param metaCreateDTO dados de entrada para criação do mascote.
     * @return nova instância de [Meta], ainda não persistida.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "titulo", ignore = true)
    @Mapping(target = "descricao", ignore = true)
    @Mapping(target = "vencimentoDias", ignore = true)
    @Mapping(target = "limiteAcesso", ignore = true)
    @Mapping(target = "tempoUso", ignore = true)
    fun toEntity(metaCreateDTO: MetaCreateDTO): Meta

    /**
     * Converte um [MetaUpdateDTO] em uma entidade [Meta].
     *
     * @param metaUpdateDTO dados de atualização de usuário.
     * @return nova instância de [Meta].
     */
    fun toEntity(metaUpdateDTO: MetaUpdateDTO): Meta

    /**
     * Atualiza os campos de uma entidade [Meta] existente com os valores
     * fornecidos em um [MetaUpdateDTO].
     *
     * O parâmetro `meta` é modificado in-place (anotado com
     * [MappingTarget]), e o `id` original é preservado, já que é ignorado
     * no mapeamento. Além disso, o `usuario`, `titulo`, `descricao`, `vencimentoDias`, `limiteAcesso`
     * e `tempoUso` são administrados pelo sistema, não possuindo
     * interação direta com o usuário
     *
     * @param dto dados de atualização fornecidos pelo cliente.
     * @param meta entidade existente a ser atualizada.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "titulo", ignore = true)
    @Mapping(target = "descricao", ignore = true)
    @Mapping(target = "vencimentoDias", ignore = true)
    @Mapping(target = "limiteAcesso", ignore = true)
    @Mapping(target = "tempoUso", ignore = true)
    fun updateEntityFromDTO(dto: MetaUpdateDTO, @MappingTarget meta: Meta)

}
package br.edu.fatec.tcc.guaranin.dto.meta

import java.util.*

data class MetaResponseDTO (
    var id: UUID,
    val usuarioId: UUID,
    val usuarioApelido: String,
    val titulo: String,
    var descricao: String,
    var vencimentoDias: Int,
    var limiteAcesso: Short,
    var tempoUso: Int
){}
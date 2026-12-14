package br.edu.fatec.tcc.guaranin.exception.meta

import jakarta.persistence.EntityNotFoundException

class MetaNotFoundException (
    message: String = "Meta nao encontrada!"
) : EntityNotFoundException(message) {
}
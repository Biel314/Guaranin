package br.edu.fatec.tcc.guaranin.exception.meta

import jakarta.persistence.EntityExistsException

class MetaJaExisteException(
    message: String = "Meta ja existe no banco"
) : EntityExistsException(message) {
}
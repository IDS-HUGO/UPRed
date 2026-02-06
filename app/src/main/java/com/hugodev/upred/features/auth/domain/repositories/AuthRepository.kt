package com.hugodev.upred.features.auth.domain.repositories

import com.hugodev.upred.features.auth.domain.models.AuthToken
import com.hugodev.upred.features.auth.domain.models.Usuario

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<AuthToken>
    suspend fun register(
        nombre: String,
        apellido: String,
        email: String,
        password: String,
        tipoUsuario: String,
        carreraId: Int?,
        matricula: String?,
        numeroEmpleado: String?
    ): Result<Usuario>
}

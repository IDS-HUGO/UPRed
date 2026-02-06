package com.hugodev.upred.features.auth.domain.models

data class Usuario(
    val id: Int,
    val nombre: String,
    val apellido: String,
    val email: String,
    val tipoUsuario: String,
    val carreraId: Int?,
    val matricula: String?,
    val numeroEmpleado: String?,
    val activo: Boolean,
    val verificado: Boolean,
    val createdAt: String
)

data class AuthToken(
    val accessToken: String,
    val tokenType: String,
    val usuario: Usuario
)

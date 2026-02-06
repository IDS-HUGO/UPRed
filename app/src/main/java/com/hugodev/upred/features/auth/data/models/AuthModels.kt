package com.hugodev.upred.features.auth.data.models

import com.google.gson.annotations.SerializedName

// Request Models
data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val nombre: String,
    val apellido: String,
    val email: String,
    val password: String,
    @SerializedName("tipo_usuario")
    val tipoUsuario: String,
    @SerializedName("carrera_id")
    val carreraId: Int?,
    val matricula: String?,
    @SerializedName("numero_empleado")
    val numeroEmpleado: String?
)

// Response Models
data class LoginResponse(
    @SerializedName("access_token")
    val accessToken: String,
    @SerializedName("token_type")
    val tokenType: String,
    val usuario: UsuarioResponse
)

data class RegisterResponse(
    val id: Int,
    val nombre: String,
    val apellido: String,
    val email: String,
    @SerializedName("tipo_usuario")
    val tipoUsuario: String,
    @SerializedName("carrera_id")
    val carreraId: Int?,
    val matricula: String?,
    @SerializedName("numero_empleado")
    val numeroEmpleado: String?,
    val activo: Boolean,
    val verificado: Boolean,
    @SerializedName("created_at")
    val createdAt: String
)

data class UsuarioResponse(
    val id: Int,
    val nombre: String,
    val apellido: String,
    val email: String,
    @SerializedName("tipo_usuario")
    val tipoUsuario: String,
    @SerializedName("carrera_id")
    val carreraId: Int?,
    val matricula: String?,
    @SerializedName("numero_empleado")
    val numeroEmpleado: String?,
    val activo: Boolean,
    val verificado: Boolean,
    @SerializedName("created_at")
    val createdAt: String
)

package com.hugodev.upred.features.publicaciones.data.models

import com.google.gson.annotations.SerializedName

// Request Models
data class PublicacionCreateRequest(
    val titulo: String,
    val contenido: String,
    @SerializedName("imagen_url")
    val imagenUrl: String? = null,
    @SerializedName("carrera_id")
    val carreraId: Int? = null,
    @SerializedName("tipo_publicacion")
    val tipoPublicacion: String = "GENERAL"
)

data class PublicacionUpdateRequest(
    val titulo: String? = null,
    val contenido: String? = null,
    @SerializedName("imagen_url")
    val imagenUrl: String? = null,
    @SerializedName("carrera_id")
    val carreraId: Int? = null,
    @SerializedName("tipo_publicacion")
    val tipoPublicacion: String? = null,
    val activo: Boolean? = null
)

// Response Models
data class PublicacionResponse(
    val id: Int,
    @SerializedName("usuario_id")
    val usuarioId: Int,
    val titulo: String,
    val contenido: String,
    @SerializedName("imagen_url")
    val imagenUrl: String? = null,
    @SerializedName("carrera_id")
    val carreraId: Int? = null,
    @SerializedName("tipo_publicacion")
    val tipoPublicacion: String,
    val activo: Boolean,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("updated_at")
    val updatedAt: String,
    val usuario: UsuarioInfoResponse? = null,
    @SerializedName("total_likes")
    val totalLikes: Int = 0,
    @SerializedName("total_comentarios")
    val totalComentarios: Int = 0
)

data class UsuarioInfoResponse(
    val id: Int,
    val nombre: String,
    val apellido: String,
    val email: String
)

// Respuesta para mensaje simple
data class MessageResponse(
    val message: String
)

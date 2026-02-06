package com.hugodev.upred.features.publicaciones.domain.repositories

import com.hugodev.upred.features.publicaciones.domain.models.Publicacion

interface PublicacionRepository {
    suspend fun crearPublicacion(
        token: String,
        titulo: String,
        contenido: String,
        imagenUrl: String? = null,
        carreraId: Int? = null,
        tipoPublicacion: String = "GENERAL"
    ): Result<Publicacion>
    
    suspend fun listarPublicaciones(
        token: String,
        skip: Int = 0,
        limit: Int = 20
    ): Result<List<Publicacion>>
    
    suspend fun listarMisPublicaciones(
        token: String,
        skip: Int = 0,
        limit: Int = 20
    ): Result<List<Publicacion>>
    
    suspend fun obtenerPublicacion(
        token: String,
        publicacionId: Int
    ): Result<Publicacion>
    
    suspend fun actualizarPublicacion(
        token: String,
        publicacionId: Int,
        titulo: String? = null,
        contenido: String? = null,
        imagenUrl: String? = null,
        carreraId: Int? = null,
        tipoPublicacion: String? = null
    ): Result<Publicacion>
    
    suspend fun eliminarPublicacion(
        token: String,
        publicacionId: Int
    ): Result<Unit>
}

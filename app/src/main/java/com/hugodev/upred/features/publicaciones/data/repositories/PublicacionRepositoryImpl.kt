package com.hugodev.upred.features.publicaciones.data.repositories

import com.hugodev.upred.core.network.UPRedApi
import com.hugodev.upred.features.publicaciones.data.models.PublicacionCreateRequest
import com.hugodev.upred.features.publicaciones.data.models.PublicacionUpdateRequest
import com.hugodev.upred.features.publicaciones.domain.models.Publicacion
import com.hugodev.upred.features.publicaciones.domain.repositories.PublicacionRepository
import retrofit2.Response

class PublicacionRepositoryImpl(
    private val api: UPRedApi
) : PublicacionRepository {
    
    override suspend fun crearPublicacion(
        token: String,
        titulo: String,
        contenido: String,
        imagenUrl: String?,
        carreraId: Int?,
        tipoPublicacion: String
    ): Result<Publicacion> {
        return try {
            val request = PublicacionCreateRequest(
                titulo = titulo,
                contenido = contenido,
                imagenUrl = imagenUrl,
                carreraId = carreraId,
                tipoPublicacion = tipoPublicacion
            )
            val response = api.crearPublicacion(request, "Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                val pub = response.body()!!
                Result.success(mapToPublicacion(pub))
            } else {
                Result.failure(Exception(mapError("Error al crear publicación", response)))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun listarPublicaciones(
        token: String,
        skip: Int,
        limit: Int
    ): Result<List<Publicacion>> {
        return try {
            val response = api.listarPublicaciones(skip, limit, "Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                val publicaciones = response.body()!!.map { mapToPublicacion(it) }
                Result.success(publicaciones)
            } else {
                Result.failure(Exception(mapError("Error al listar publicaciones", response)))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun listarMisPublicaciones(
        token: String,
        skip: Int,
        limit: Int
    ): Result<List<Publicacion>> {
        return try {
            val response = api.listarMisPublicaciones(skip, limit, "Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                val publicaciones = response.body()!!.map { mapToPublicacion(it) }
                Result.success(publicaciones)
            } else {
                Result.failure(Exception(mapError("Error al listar publicaciones", response)))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun obtenerPublicacion(
        token: String,
        publicacionId: Int
    ): Result<Publicacion> {
        return try {
            val response = api.obtenerPublicacion(publicacionId, "Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                Result.success(mapToPublicacion(response.body()!!))
            } else {
                Result.failure(Exception(mapError("Error al obtener publicación", response)))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun actualizarPublicacion(
        token: String,
        publicacionId: Int,
        titulo: String?,
        contenido: String?,
        imagenUrl: String?,
        carreraId: Int?,
        tipoPublicacion: String?
    ): Result<Publicacion> {
        return try {
            val request = PublicacionUpdateRequest(
                titulo = titulo,
                contenido = contenido,
                imagenUrl = imagenUrl,
                carreraId = carreraId,
                tipoPublicacion = tipoPublicacion
            )
            val response = api.actualizarPublicacion(publicacionId, request, "Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                Result.success(mapToPublicacion(response.body()!!))
            } else {
                Result.failure(Exception(mapError("Error al actualizar publicación", response)))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun eliminarPublicacion(
        token: String,
        publicacionId: Int
    ): Result<Unit> {
        return try {
            val response = api.eliminarPublicacion(publicacionId, "Bearer $token")
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception(mapError("Error al eliminar publicación", response)))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun mapError(prefix: String, response: Response<*>): String {
        return if (response.code() == 401) {
            "Sesion expirada. Inicia sesion de nuevo."
        } else {
            "$prefix: ${response.message()}"
        }
    }
    
    private fun mapToPublicacion(response: com.hugodev.upred.features.publicaciones.data.models.PublicacionResponse): Publicacion {
        return Publicacion(
            id = response.id,
            usuarioId = response.usuarioId,
            titulo = response.titulo,
            contenido = response.contenido,
            imagenUrl = response.imagenUrl,
            carreraId = response.carreraId,
            tipoPublicacion = response.tipoPublicacion,
            activo = response.activo,
            createdAt = response.createdAt,
            updatedAt = response.updatedAt,
            usuarioNombre = response.usuario?.nombre ?: "",
            usuarioApellido = response.usuario?.apellido ?: "",
            usuarioEmail = response.usuario?.email ?: "",
            totalLikes = response.totalLikes,
            totalComentarios = response.totalComentarios
        )
    }
}

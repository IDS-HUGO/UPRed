package com.hugodev.upred.core.network

import com.hugodev.upred.features.auth.data.models.LoginRequest
import com.hugodev.upred.features.auth.data.models.LoginResponse
import com.hugodev.upred.features.auth.data.models.RegisterRequest
import com.hugodev.upred.features.auth.data.models.RegisterResponse
import com.hugodev.upred.features.publicaciones.data.models.PublicacionCreateRequest
import com.hugodev.upred.features.publicaciones.data.models.PublicacionResponse
import com.hugodev.upred.features.publicaciones.data.models.PublicacionUpdateRequest
import com.hugodev.upred.features.publicaciones.data.models.MessageResponse
import retrofit2.Response
import retrofit2.http.*

interface UPRedApi {
    
    @POST("/api/auth/login")
    suspend fun login(
        @Body loginRequest: LoginRequest
    ): Response<LoginResponse>
    
    @POST("/api/auth/register")
    suspend fun register(
        @Body registerRequest: RegisterRequest
    ): Response<RegisterResponse>
    
    // Publicaciones
    @POST("/api/publicaciones")
    suspend fun crearPublicacion(
        @Body request: PublicacionCreateRequest,
        @Header("Authorization") token: String
    ): Response<PublicacionResponse>
    
    @GET("/api/publicaciones")
    suspend fun listarPublicaciones(
        @Query("skip") skip: Int = 0,
        @Query("limit") limit: Int = 20,
        @Header("Authorization") token: String
    ): Response<List<PublicacionResponse>>
    
    @GET("/api/publicaciones/mis-publicaciones")
    suspend fun listarMisPublicaciones(
        @Query("skip") skip: Int = 0,
        @Query("limit") limit: Int = 20,
        @Header("Authorization") token: String
    ): Response<List<PublicacionResponse>>
    
    @GET("/api/publicaciones/{publicacion_id}")
    suspend fun obtenerPublicacion(
        @Path("publicacion_id") publicacionId: Int,
        @Header("Authorization") token: String
    ): Response<PublicacionResponse>
    
    @PUT("/api/publicaciones/{publicacion_id}")
    suspend fun actualizarPublicacion(
        @Path("publicacion_id") publicacionId: Int,
        @Body request: PublicacionUpdateRequest,
        @Header("Authorization") token: String
    ): Response<PublicacionResponse>
    
    @DELETE("/api/publicaciones/{publicacion_id}")
    suspend fun eliminarPublicacion(
        @Path("publicacion_id") publicacionId: Int,
        @Header("Authorization") token: String
    ): Response<MessageResponse>
}

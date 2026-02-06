package com.hugodev.upred.features.auth.data.repositories

import com.hugodev.upred.core.network.UPRedApi
import com.hugodev.upred.features.auth.data.models.LoginRequest
import com.hugodev.upred.features.auth.data.models.RegisterRequest
import com.hugodev.upred.features.auth.domain.models.AuthToken
import com.hugodev.upred.features.auth.domain.models.Usuario
import com.hugodev.upred.features.auth.domain.repositories.AuthRepository

class AuthRepositoryImpl(
    private val api: UPRedApi
) : AuthRepository {
    
    override suspend fun login(email: String, password: String): Result<AuthToken> {
        return try {
            val response = api.login(LoginRequest(email, password))
            if (response.isSuccessful && response.body() != null) {
                val loginResponse = response.body()!!
                val authToken = AuthToken(
                    accessToken = loginResponse.accessToken,
                    tokenType = loginResponse.tokenType,
                    usuario = Usuario(
                        id = loginResponse.usuario.id,
                        nombre = loginResponse.usuario.nombre,
                        apellido = loginResponse.usuario.apellido,
                        email = loginResponse.usuario.email,
                        tipoUsuario = loginResponse.usuario.tipoUsuario,
                        carreraId = loginResponse.usuario.carreraId,
                        matricula = loginResponse.usuario.matricula,
                        numeroEmpleado = loginResponse.usuario.numeroEmpleado,
                        activo = loginResponse.usuario.activo,
                        verificado = loginResponse.usuario.verificado,
                        createdAt = loginResponse.usuario.createdAt
                    )
                )
                Result.success(authToken)
            } else {
                Result.failure(Exception("Error en el login: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun register(
        nombre: String,
        apellido: String,
        email: String,
        password: String,
        tipoUsuario: String,
        carreraId: Int?,
        matricula: String?,
        numeroEmpleado: String?
    ): Result<Usuario> {
        return try {
            val request = RegisterRequest(
                nombre = nombre,
                apellido = apellido,
                email = email,
                password = password,
                tipoUsuario = tipoUsuario,
                carreraId = carreraId,
                matricula = matricula,
                numeroEmpleado = numeroEmpleado
            )
            val response = api.register(request)
            if (response.isSuccessful && response.body() != null) {
                val registerResponse = response.body()!!
                val usuario = Usuario(
                    id = registerResponse.id,
                    nombre = registerResponse.nombre,
                    apellido = registerResponse.apellido,
                    email = registerResponse.email,
                    tipoUsuario = registerResponse.tipoUsuario,
                    carreraId = registerResponse.carreraId,
                    matricula = registerResponse.matricula,
                    numeroEmpleado = registerResponse.numeroEmpleado,
                    activo = registerResponse.activo,
                    verificado = registerResponse.verificado,
                    createdAt = registerResponse.createdAt
                )
                Result.success(usuario)
            } else {
                Result.failure(Exception("Error en el registro: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

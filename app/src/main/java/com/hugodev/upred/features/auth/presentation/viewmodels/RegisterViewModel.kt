package com.hugodev.upred.features.auth.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hugodev.upred.features.auth.domain.models.Usuario
import com.hugodev.upred.features.auth.domain.repositories.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class RegisterUiState(
    val nombre: String = "",
    val apellido: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val tipoUsuario: String = "ALUMNO",
    val carreraId: Int? = null,
    val matricula: String = "",
    val numeroEmpleado: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val usuario: Usuario? = null,
    val isSuccess: Boolean = false
)

class RegisterViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()
    
    fun onNombreChange(nombre: String) {
        _uiState.value = _uiState.value.copy(nombre = nombre, error = null)
    }
    
    fun onApellidoChange(apellido: String) {
        _uiState.value = _uiState.value.copy(apellido = apellido, error = null)
    }
    
    fun onEmailChange(email: String) {
        _uiState.value = _uiState.value.copy(email = email, error = null)
    }
    
    fun onPasswordChange(password: String) {
        _uiState.value = _uiState.value.copy(password = password, error = null)
    }
    
    fun onConfirmPasswordChange(confirmPassword: String) {
        _uiState.value = _uiState.value.copy(confirmPassword = confirmPassword, error = null)
    }
    
    fun onTipoUsuarioChange(tipoUsuario: String) {
        _uiState.value = _uiState.value.copy(tipoUsuario = tipoUsuario, error = null)
    }
    
    fun onCarreraIdChange(carreraId: Int?) {
        _uiState.value = _uiState.value.copy(carreraId = carreraId, error = null)
    }
    
    fun onMatriculaChange(matricula: String) {
        _uiState.value = _uiState.value.copy(matricula = matricula, error = null)
    }
    
    fun onNumeroEmpleadoChange(numeroEmpleado: String) {
        _uiState.value = _uiState.value.copy(numeroEmpleado = numeroEmpleado, error = null)
    }
    
    fun register() {
        val currentState = _uiState.value
        
        // Validaciones
        if (currentState.nombre.isBlank()) {
            _uiState.value = currentState.copy(error = "El nombre es requerido")
            return
        }
        
        if (currentState.apellido.isBlank()) {
            _uiState.value = currentState.copy(error = "El apellido es requerido")
            return
        }
        
        if (currentState.email.isBlank()) {
            _uiState.value = currentState.copy(error = "El email es requerido")
            return
        }
        
        if (currentState.password.isBlank()) {
            _uiState.value = currentState.copy(error = "La contraseña es requerida")
            return
        }
        
        if (currentState.password.length < 6) {
            _uiState.value = currentState.copy(error = "La contraseña debe tener al menos 6 caracteres")
            return
        }
        
        if (currentState.password != currentState.confirmPassword) {
            _uiState.value = currentState.copy(error = "Las contraseñas no coinciden")
            return
        }
        
        if (currentState.tipoUsuario == "ALUMNO" && currentState.matricula.isBlank()) {
            _uiState.value = currentState.copy(error = "La matrícula es requerida para alumnos")
            return
        }
        
        if (currentState.tipoUsuario == "DOCENTE" && currentState.numeroEmpleado.isBlank()) {
            _uiState.value = currentState.copy(error = "El número de empleado es requerido para docentes")
            return
        }
        
        viewModelScope.launch {
            _uiState.value = currentState.copy(isLoading = true, error = null)
            
            val result = authRepository.register(
                nombre = currentState.nombre,
                apellido = currentState.apellido,
                email = currentState.email,
                password = currentState.password,
                tipoUsuario = currentState.tipoUsuario,
                carreraId = currentState.carreraId,
                matricula = if (currentState.matricula.isNotBlank()) currentState.matricula else null,
                numeroEmpleado = if (currentState.numeroEmpleado.isNotBlank()) currentState.numeroEmpleado else null
            )
            
            result.fold(
                onSuccess = { usuario ->
                    _uiState.value = RegisterUiState(
                        usuario = usuario,
                        isSuccess = true
                    )
                },
                onFailure = { exception ->
                    _uiState.value = currentState.copy(
                        isLoading = false,
                        error = exception.message ?: "Error desconocido"
                    )
                }
            )
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

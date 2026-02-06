package com.hugodev.upred.features.publicaciones.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hugodev.upred.features.publicaciones.domain.models.Publicacion
import com.hugodev.upred.features.publicaciones.domain.repositories.PublicacionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PublicacionesListUiState(
    val publicaciones: List<Publicacion> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val skip: Int = 0,
    val limit: Int = 20,
    val hasMore: Boolean = true
)

class PublicacionesListViewModel(
    private val publicacionRepository: PublicacionRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(PublicacionesListUiState())
    val uiState: StateFlow<PublicacionesListUiState> = _uiState.asStateFlow()
    
    fun loadPublicaciones(token: String) {
        val currentState = _uiState.value
        if (currentState.isLoading) return
        
        viewModelScope.launch {
            _uiState.value = currentState.copy(isLoading = true, error = null)
            
            val result = publicacionRepository.listarPublicaciones(
                token = token,
                skip = currentState.skip,
                limit = currentState.limit
            )
            
            result.fold(
                onSuccess = { publicaciones ->
                    val hasMore = publicaciones.size >= currentState.limit
                    _uiState.value = currentState.copy(
                        publicaciones = publicaciones,
                        isLoading = false,
                        hasMore = hasMore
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
    
    fun loadMorePublicaciones(token: String) {
        val currentState = _uiState.value
        if (currentState.isLoading || !currentState.hasMore) return
        
        val newSkip = currentState.skip + currentState.limit
        viewModelScope.launch {
            _uiState.value = currentState.copy(isLoading = true, error = null, skip = newSkip)
            
            val result = publicacionRepository.listarPublicaciones(
                token = token,
                skip = newSkip,
                limit = currentState.limit
            )
            
            result.fold(
                onSuccess = { newPublicaciones ->
                    val hasMore = newPublicaciones.size >= currentState.limit
                    _uiState.value = currentState.copy(
                        publicaciones = currentState.publicaciones + newPublicaciones,
                        isLoading = false,
                        hasMore = hasMore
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
    
    fun eliminarPublicacion(token: String, publicacionId: Int) {
        viewModelScope.launch {
            val result = publicacionRepository.eliminarPublicacion(
                token = token,
                publicacionId = publicacionId
            )
            
            result.fold(
                onSuccess = {
                    // Eliminar de la lista local
                    val currentState = _uiState.value
                    val publicacionesActualizadas = currentState.publicaciones.filter { it.id != publicacionId }
                    _uiState.value = currentState.copy(publicaciones = publicacionesActualizadas)
                },
                onFailure = { exception ->
                    val currentState = _uiState.value
                    _uiState.value = currentState.copy(
                        error = exception.message ?: "Error al eliminar"
                    )
                }
            )
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class CreatePublicacionUiState(
    val titulo: String = "",
    val contenido: String = "",
    val imagenUrl: String = "",
    val tipoPublicacion: String = "GENERAL",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
)

class CreatePublicacionViewModel(
    private val publicacionRepository: PublicacionRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(CreatePublicacionUiState())
    val uiState: StateFlow<CreatePublicacionUiState> = _uiState.asStateFlow()
    
    fun onTituloChange(titulo: String) {
        _uiState.value = _uiState.value.copy(titulo = titulo, error = null)
    }
    
    fun onContenidoChange(contenido: String) {
        _uiState.value = _uiState.value.copy(contenido = contenido, error = null)
    }
    
    fun onImagenUrlChange(imagenUrl: String) {
        _uiState.value = _uiState.value.copy(imagenUrl = imagenUrl, error = null)
    }
    
    fun onTipoPublicacionChange(tipo: String) {
        _uiState.value = _uiState.value.copy(tipoPublicacion = tipo, error = null)
    }
    
    fun crearPublicacion(token: String) {
        val currentState = _uiState.value
        
        if (currentState.titulo.isBlank()) {
            _uiState.value = currentState.copy(error = "El título es requerido")
            return
        }
        
        if (currentState.contenido.isBlank()) {
            _uiState.value = currentState.copy(error = "El contenido es requerido")
            return
        }
        
        viewModelScope.launch {
            _uiState.value = currentState.copy(isLoading = true, error = null)
            
            val result = publicacionRepository.crearPublicacion(
                token = token,
                titulo = currentState.titulo,
                contenido = currentState.contenido,
                imagenUrl = if (currentState.imagenUrl.isNotBlank()) currentState.imagenUrl else null,
                tipoPublicacion = currentState.tipoPublicacion
            )
            
            result.fold(
                onSuccess = {
                    _uiState.value = CreatePublicacionUiState(isSuccess = true)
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

data class EditPublicacionUiState(
    val publicacionId: Int = 0,
    val titulo: String = "",
    val contenido: String = "",
    val imagenUrl: String = "",
    val tipoPublicacion: String = "GENERAL",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
)

class EditPublicacionViewModel(
    private val publicacionRepository: PublicacionRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(EditPublicacionUiState())
    val uiState: StateFlow<EditPublicacionUiState> = _uiState.asStateFlow()
    
    fun cargarPublicacion(token: String, publicacionId: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            val result = publicacionRepository.obtenerPublicacion(token, publicacionId)
            
            result.fold(
                onSuccess = { publicacion ->
                    _uiState.value = EditPublicacionUiState(
                        publicacionId = publicacion.id,
                        titulo = publicacion.titulo,
                        contenido = publicacion.contenido,
                        imagenUrl = publicacion.imagenUrl ?: "",
                        tipoPublicacion = publicacion.tipoPublicacion
                    )
                },
                onFailure = { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Error desconocido"
                    )
                }
            )
        }
    }
    
    fun onTituloChange(titulo: String) {
        _uiState.value = _uiState.value.copy(titulo = titulo, error = null)
    }
    
    fun onContenidoChange(contenido: String) {
        _uiState.value = _uiState.value.copy(contenido = contenido, error = null)
    }
    
    fun onImagenUrlChange(imagenUrl: String) {
        _uiState.value = _uiState.value.copy(imagenUrl = imagenUrl, error = null)
    }
    
    fun onTipoPublicacionChange(tipo: String) {
        _uiState.value = _uiState.value.copy(tipoPublicacion = tipo, error = null)
    }
    
    fun actualizarPublicacion(token: String) {
        val currentState = _uiState.value
        
        if (currentState.titulo.isBlank()) {
            _uiState.value = currentState.copy(error = "El título es requerido")
            return
        }
        
        if (currentState.contenido.isBlank()) {
            _uiState.value = currentState.copy(error = "El contenido es requerido")
            return
        }
        
        viewModelScope.launch {
            _uiState.value = currentState.copy(isLoading = true, error = null)
            
            val result = publicacionRepository.actualizarPublicacion(
                token = token,
                publicacionId = currentState.publicacionId,
                titulo = currentState.titulo,
                contenido = currentState.contenido,
                imagenUrl = if (currentState.imagenUrl.isNotBlank()) currentState.imagenUrl else null,
                tipoPublicacion = currentState.tipoPublicacion
            )
            
            result.fold(
                onSuccess = {
                    _uiState.value = EditPublicacionUiState(isSuccess = true)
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

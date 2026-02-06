package com.hugodev.upred.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.hugodev.upred.features.auth.domain.repositories.AuthRepository
import com.hugodev.upred.features.auth.presentation.viewmodels.LoginViewModel
import com.hugodev.upred.features.auth.presentation.viewmodels.RegisterViewModel
import com.hugodev.upred.features.publicaciones.domain.repositories.PublicacionRepository
import com.hugodev.upred.features.publicaciones.presentation.viewmodels.PublicacionesListViewModel
import com.hugodev.upred.features.publicaciones.presentation.viewmodels.CreatePublicacionViewModel
import com.hugodev.upred.features.publicaciones.presentation.viewmodels.EditPublicacionViewModel

class LoginViewModelFactory(
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class RegisterViewModelFactory(
    private val authRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RegisterViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RegisterViewModel(authRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class PublicacionesListViewModelFactory(
    private val publicacionRepository: PublicacionRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PublicacionesListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PublicacionesListViewModel(publicacionRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class CreatePublicacionViewModelFactory(
    private val publicacionRepository: PublicacionRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CreatePublicacionViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CreatePublicacionViewModel(publicacionRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class EditPublicacionViewModelFactory(
    private val publicacionRepository: PublicacionRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EditPublicacionViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return EditPublicacionViewModel(publicacionRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

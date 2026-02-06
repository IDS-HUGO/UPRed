package com.hugodev.upred.core.di

import android.content.Context
import com.hugodev.upred.core.network.UPRedApi
import com.hugodev.upred.core.session.AuthSessionManager
import com.hugodev.upred.features.auth.data.repositories.AuthRepositoryImpl
import com.hugodev.upred.features.auth.domain.repositories.AuthRepository
import com.hugodev.upred.features.publicaciones.data.repositories.PublicacionRepositoryImpl
import com.hugodev.upred.features.publicaciones.domain.repositories.PublicacionRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import java.net.URI
import java.security.SecureRandom
import java.security.cert.X509Certificate
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

class AppContainer(context: Context) {

    private val baseUrl = com.hugodev.upred.BuildConfig.API_BASE_URL

    private fun isHttpsAndDebug(): Boolean {
        return baseUrl.startsWith("https", ignoreCase = true) && com.hugodev.upred.BuildConfig.DEBUG
    }

    private fun createOkHttpClient(): OkHttpClient {
        return if (isHttpsAndDebug()) {
            // Cliente inseguro para desarrollo HTTPS con certificado autofirmado
            try {
                val trustAllCerts = arrayOf<TrustManager>(object : X509TrustManager {
                    override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {}
                    override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {}
                    override fun getAcceptedIssuers(): Array<X509Certificate> = arrayOf()
                })

                val sslContext = SSLContext.getInstance("TLS")
                sslContext.init(null, trustAllCerts, SecureRandom())
                val sslSocketFactory = sslContext.socketFactory

                OkHttpClient.Builder()
                    .sslSocketFactory(sslSocketFactory, trustAllCerts[0] as X509TrustManager)
                    .hostnameVerifier(HostnameVerifier { _, _ -> true })
                    .build()
            } catch (e: Exception) {
                OkHttpClient.Builder().build()
            }
        } else {
            OkHttpClient.Builder().build()
        }
    }

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(createOkHttpClient())
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val upRedApi: UPRedApi by lazy {
        retrofit.create(UPRedApi::class.java)
    }

    val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(upRedApi)
    }
    
    val publicacionRepository: PublicacionRepository by lazy {
        PublicacionRepositoryImpl(upRedApi)
    }

    val authSessionManager: AuthSessionManager by lazy {
        AuthSessionManager(context)
    }
}

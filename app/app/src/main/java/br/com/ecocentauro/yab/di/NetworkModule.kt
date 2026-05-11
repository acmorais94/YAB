package br.com.ecocentauro.yab.di

import br.com.ecocentauro.yab.data.datasource.remote.service.ProductApiService
import br.com.ecocentauro.yab.data.datasource.remote.repository.ProductRemoteRepository
import br.com.ecocentauro.yab.domain.repository.ProductRemoteDataSource
import com.google.gson.Gson
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val networkModule = module {
    single {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("http://192.168.1.9:3000")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create(Gson()))
            .build()
    }

    single<ProductApiService> {
        get<Retrofit>().create(ProductApiService::class.java)
    }

    single<ProductRemoteDataSource> { ProductRemoteRepository(get()) }
}

package br.com.ecocentauro.yab.di

import androidx.room.Room
import br.com.ecocentauro.yab.data.datasource.database.YABDatabase
import br.com.ecocentauro.yab.data.datasource.database.repository.ProductLocalRepository
import br.com.ecocentauro.yab.domain.repository.ProductLocalDataSource
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            YABDatabase::class.java,
            "yab.db"
        ).build()
    }

    // DAOs
    single { get<YABDatabase>().productDao() }

    // Repositories
    single<ProductLocalDataSource> { ProductLocalRepository(get()) }
}

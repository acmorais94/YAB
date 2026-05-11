package br.com.ecocentauro.yab.di

import br.com.ecocentauro.yab.data.datasource.cache.ProductCacheRepository
import br.com.ecocentauro.yab.domain.repository.ProductCacheDataSource
import org.koin.dsl.module

val cacheModule = module {
    single<ProductCacheDataSource> { ProductCacheRepository(get()) }
}
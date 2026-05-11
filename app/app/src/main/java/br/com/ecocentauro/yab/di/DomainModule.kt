package br.com.ecocentauro.yab.di

import br.com.ecocentauro.yab.domain.repository.ProductCacheDataSource
import br.com.ecocentauro.yab.domain.repository.ProductLocalDataSource
import br.com.ecocentauro.yab.domain.usecase.product.*
import br.com.ecocentauro.yab.domain.usecase.product.cache.ClearSelectedProductUseCase
import br.com.ecocentauro.yab.domain.usecase.product.cache.RetrieveLastSyncTimestampUseCase
import br.com.ecocentauro.yab.domain.usecase.product.cache.RetrieveSelectedProductCodeUseCase
import br.com.ecocentauro.yab.domain.usecase.product.cache.StoreLastSyncTimestampUseCase
import br.com.ecocentauro.yab.domain.usecase.product.cache.StoreSelectedProductUseCase
import br.com.ecocentauro.yab.domain.usecase.product.worker.StartProductSyncUseCase
import org.koin.dsl.module

val domainModule = module {
    // Product Use Cases
    single { GetProductsUseCase(get<ProductLocalDataSource>()) }
    single { GetProductByIdUseCase(get<ProductLocalDataSource>()) }
    single { GetProductByCodeUseCase(get<ProductLocalDataSource>()) }
    single { SaveProductUseCase(get<ProductLocalDataSource>()) }
    single { UpdateProductUseCase(get<ProductLocalDataSource>()) }
    single { DeleteProductUseCase(get<ProductLocalDataSource>()) }
    single { ClearAllProductsUseCase(get<ProductLocalDataSource>()) }
    single { StoreSelectedProductUseCase(get<ProductCacheDataSource>()) }
    single { StoreLastSyncTimestampUseCase(get<ProductCacheDataSource>()) }
    single { RetrieveSelectedProductCodeUseCase(get<ProductCacheDataSource>()) }
    single { RetrieveLastSyncTimestampUseCase(get<ProductCacheDataSource>()) }
    single { ClearSelectedProductUseCase(get<ProductCacheDataSource>()) }
    single { StartProductSyncUseCase(get()) }
}

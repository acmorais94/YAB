package br.com.ecocentauro.yab.domain.usecase.product.cache

import br.com.ecocentauro.yab.domain.repository.ProductCacheDataSource

class StoreLastSyncTimestampUseCase(
    private val productCacheDataSource: ProductCacheDataSource
) {
    suspend operator fun invoke(timestamp: Long) {
        productCacheDataSource.storeLastSyncTimestamp(timestamp)
    }
}

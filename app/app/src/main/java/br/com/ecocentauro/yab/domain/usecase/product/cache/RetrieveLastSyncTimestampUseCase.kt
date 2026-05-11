package br.com.ecocentauro.yab.domain.usecase.product.cache

import br.com.ecocentauro.yab.domain.repository.ProductCacheDataSource

class RetrieveLastSyncTimestampUseCase(
    private val productCacheDataSource: ProductCacheDataSource
) {
    suspend operator fun invoke(): Long? {
        return productCacheDataSource.retrieveLastSyncTimestamp()
    }
}

package br.com.ecocentauro.yab.domain.usecase.product.cache

import br.com.ecocentauro.yab.domain.repository.ProductCacheDataSource

class ClearSelectedProductUseCase(
    private val productCacheDataSource: ProductCacheDataSource
) {
    suspend operator fun invoke() {
        productCacheDataSource.clearSelectedProduct()
    }
}
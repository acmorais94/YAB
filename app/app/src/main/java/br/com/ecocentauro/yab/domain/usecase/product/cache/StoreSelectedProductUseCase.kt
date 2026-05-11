package br.com.ecocentauro.yab.domain.usecase.product.cache

import br.com.ecocentauro.yab.domain.model.Product
import br.com.ecocentauro.yab.domain.repository.ProductCacheDataSource

class StoreSelectedProductUseCase(
    private val productCacheDataSource: ProductCacheDataSource
) {
    suspend operator fun invoke(product: Product) {
        productCacheDataSource.storeSelectedProduct(product)
    }
}

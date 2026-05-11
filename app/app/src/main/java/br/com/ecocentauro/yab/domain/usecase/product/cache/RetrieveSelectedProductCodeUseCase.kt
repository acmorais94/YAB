package br.com.ecocentauro.yab.domain.usecase.product.cache

import br.com.ecocentauro.yab.domain.repository.ProductCacheDataSource

class RetrieveSelectedProductCodeUseCase(
    private val productCacheDataSource: ProductCacheDataSource
) {
    suspend operator fun invoke(): String? {
        return productCacheDataSource.retrieveSelectedProductCode()
    }
}

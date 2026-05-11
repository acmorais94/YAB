package br.com.ecocentauro.yab.domain.usecase.product

import br.com.ecocentauro.yab.domain.model.Product
import br.com.ecocentauro.yab.domain.repository.ProductLocalDataSource
import kotlinx.coroutines.flow.Flow

class GetProductsUseCase(
    private val productLocalDataSource: ProductLocalDataSource,
) {
    operator fun invoke(
        enabled: Boolean? = null,
        createdAtGreaterThan: Long? = null,
        updatedAtGreaterThan: Long? = null
    ): Flow<List<Product>> {
        return productLocalDataSource.getProducts(enabled, createdAtGreaterThan, updatedAtGreaterThan)
    }
}

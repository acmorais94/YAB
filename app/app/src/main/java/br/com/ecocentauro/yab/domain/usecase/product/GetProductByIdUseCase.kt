package br.com.ecocentauro.yab.domain.usecase.product

import br.com.ecocentauro.yab.domain.model.Product
import br.com.ecocentauro.yab.domain.repository.ProductLocalDataSource

class GetProductByIdUseCase(
    private val productLocalDataSource: ProductLocalDataSource
) {
    suspend operator fun invoke(id: Long): Product? {
        return productLocalDataSource.getProduct(id)
    }
}

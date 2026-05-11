package br.com.ecocentauro.yab.domain.usecase.product

import br.com.ecocentauro.yab.domain.model.Product
import br.com.ecocentauro.yab.domain.repository.ProductLocalDataSource

class GetProductByCodeUseCase(
    private val productLocalDataSource: ProductLocalDataSource
) {
    suspend operator fun invoke(code: String): Product? {
        return productLocalDataSource.getProduct(code)
    }
}

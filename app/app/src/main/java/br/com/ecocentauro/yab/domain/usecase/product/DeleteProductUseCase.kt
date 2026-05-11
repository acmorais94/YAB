package br.com.ecocentauro.yab.domain.usecase.product

import br.com.ecocentauro.yab.domain.repository.ProductLocalDataSource

class DeleteProductUseCase(
    private val productLocalDataSource: ProductLocalDataSource
) {
    suspend operator fun invoke(id: Long) {
        productLocalDataSource.deleteProduct(id)
    }
}

package br.com.ecocentauro.yab.domain.usecase.product

import br.com.ecocentauro.yab.domain.model.Product
import br.com.ecocentauro.yab.domain.repository.ProductLocalDataSource

class UpdateProductUseCase(
    private val productLocalDataSource: ProductLocalDataSource
) {
    suspend operator fun invoke(product: Product) {
        productLocalDataSource.updateProduct(product)
    }
}

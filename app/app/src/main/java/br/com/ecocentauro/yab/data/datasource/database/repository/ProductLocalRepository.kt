package br.com.ecocentauro.yab.data.datasource.database.repository

import br.com.ecocentauro.yab.data.datasource.database.dao.ProductDao
import br.com.ecocentauro.yab.data.mapper.toEntity
import br.com.ecocentauro.yab.data.mapper.toProduct
import br.com.ecocentauro.yab.domain.model.Product
import br.com.ecocentauro.yab.domain.repository.ProductLocalDataSource
import br.com.ecocentauro.yab.domain.utils.toIsoString
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProductLocalRepository(
    private val productDao: ProductDao
) : ProductLocalDataSource {
    override fun getProducts(
        enabled: Boolean?,
        createdAtGreaterThan: Long?,
        updatedAtGreaterThan: Long?
    ): Flow<List<Product>> {
        return productDao
            .selectAll(enabled, createdAtGreaterThan, updatedAtGreaterThan)
            .map { entities -> entities.map { it.toProduct() } }
    }

    override suspend fun getProduct(id: Long): Product? {
        return productDao.select(id)?.toProduct()
    }

    override suspend fun getProduct(code: String): Product? {
        return productDao.select(code)?.toProduct()
    }

    override suspend fun saveProduct(product: Product) {
        val currentTime = System.currentTimeMillis()
        val productWithTimestamps = product.copy(
            createdAt = currentTime.toIsoString(),
            updatedAt = currentTime.toIsoString()
        )
        productDao.insert(productWithTimestamps.toEntity())
    }

    override suspend fun updateProduct(product: Product) {
        val currentTime = System.currentTimeMillis()
        val productWithUpdatedAt = product.copy(updatedAt = currentTime.toIsoString())
        productDao.update(productWithUpdatedAt.toEntity())
    }

    override suspend fun deleteProduct(id: Long) {
        val entity = productDao.select(id)
        if (entity != null) {
            productDao.delete(entity.id)
        }
    }

    override suspend fun clearAllProducts() {
        productDao.deleteAll()
    }
}

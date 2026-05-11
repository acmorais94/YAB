package br.com.ecocentauro.yab.data.datasource.remote.repository

import br.com.ecocentauro.yab.data.datasource.remote.service.ProductApiService
import br.com.ecocentauro.yab.data.mapper.toDto
import br.com.ecocentauro.yab.data.mapper.toProduct
import br.com.ecocentauro.yab.domain.model.Product
import br.com.ecocentauro.yab.domain.repository.ProductRemoteDataSource

class ProductRemoteRepository(
    private val apiService: ProductApiService
) : ProductRemoteDataSource {
    override suspend fun getProducts(): List<Product> {
        val response = apiService.getProducts()
        return if (response.isSuccessful) {
            response.body()?.map { it.toProduct() } ?: emptyList()
        } else {
            throw Exception("Error fetching products: ${response.message()}")
        }
    }

    override suspend fun getProduct(id: String): Product? {
        val response = apiService.getProduct(id)
        return if (response.isSuccessful) {
            response.body()?.toProduct()
        } else {
            null
        }
    }

    override suspend fun saveProduct(product: Product) {
        val response = apiService.saveProduct(product.toDto())
        if (!response.isSuccessful) {
            throw Exception("Error saving product: ${response.message()}")
        }
    }

    override suspend fun updateProduct(product: Product) {
        val response = apiService.updateProduct(product.id.toString(), product.toDto())
        if (!response.isSuccessful) {
            throw Exception("Error updating product: ${response.message()}")
        }
    }

    override suspend fun deleteProduct(id: String) {
        val response = apiService.deleteProduct(id)
        if (!response.isSuccessful) {
            throw Exception("Error deleting product: ${response.message()}")
        }
    }
}

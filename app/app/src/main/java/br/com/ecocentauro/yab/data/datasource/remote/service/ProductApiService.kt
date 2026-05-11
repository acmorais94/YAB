package br.com.ecocentauro.yab.data.datasource.remote.service

import br.com.ecocentauro.yab.data.datasource.remote.dto.ProductDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductApiService {
    @GET("/products")
    suspend fun getProducts(): Response<List<ProductDto>>

    @GET("/products/{id}")
    suspend fun getProduct(@Path("id") id: String): Response<ProductDto>

    @POST("/products")
    suspend fun saveProduct(@Body product: ProductDto): Response<ProductDto>

    @PUT("/products/{id}")
    suspend fun updateProduct(@Path("id") id: String, @Body product: ProductDto): Response<ProductDto>

    @DELETE("/products/{id}")
    suspend fun deleteProduct(@Path("id") id: String): Response<Unit>
}

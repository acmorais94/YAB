package br.com.ecocentauro.yab.data.datasource.remote.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable
import java.math.BigDecimal

@Serializable
data class ProductDto(
    @SerializedName("_id")
    val mongoId: String,
    val id: Long,
    val enabled: Boolean,
    val code: String,
    val description: String,
    val shortDescription: String,
    val reference: String,
    val mainProductCode: String,
    val barCode: String,
    val factoryCode: String,
    val brandCode: String,
    val packaging: String,
    val packagingQuantity: BigDecimal,
    val createdAt: String,
    val updatedAt: String
)
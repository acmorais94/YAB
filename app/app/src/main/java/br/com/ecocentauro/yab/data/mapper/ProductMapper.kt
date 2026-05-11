package br.com.ecocentauro.yab.data.mapper

import br.com.ecocentauro.yab.data.datasource.database.entity.ProductEntity
import br.com.ecocentauro.yab.data.datasource.remote.dto.ProductDto
import br.com.ecocentauro.yab.domain.model.Product
import br.com.ecocentauro.yab.domain.utils.toEpochMilli
import br.com.ecocentauro.yab.domain.utils.toIsoString
import java.math.BigDecimal

internal fun ProductEntity.toProduct() = Product(
    id = id,
    enabled = enabled,
    code = code,
    description = description,
    shortDescription = shortDescription,
    reference = reference,
    mainProductCode = mainProductCode,
    barCode = barCode,
    factoryCode = factoryCode,
    brandCode = brandCode,
    packaging = packaging,
    packagingQuantity = BigDecimal(packagingQuantity),
    createdAt = createdAt.toIsoString(),
    updatedAt = updatedAt.toIsoString()
)

internal fun ProductDto.toProduct() = Product(
    id = id,
    enabled = enabled,
    code = code,
    description = description,
    shortDescription = shortDescription,
    reference = reference,
    mainProductCode = mainProductCode,
    barCode = barCode,
    factoryCode = factoryCode,
    brandCode = brandCode,
    packaging = packaging,
    packagingQuantity = packagingQuantity,
    createdAt = createdAt.replace(',', '.'),
    updatedAt = updatedAt.replace(',', '.')
)

internal fun Product.toEntity() = ProductEntity(
    id = id,
    enabled = enabled,
    code = code,
    description = description,
    shortDescription = shortDescription,
    reference = reference,
    mainProductCode = mainProductCode,
    barCode = barCode,
    factoryCode = factoryCode,
    brandCode = brandCode,
    packaging = packaging,
    packagingQuantity = packagingQuantity.toString(),
    createdAt = createdAt.toEpochMilli(),
    updatedAt = updatedAt.toEpochMilli()
)

internal fun Product.toDto() = ProductDto(
    mongoId = "", // Assuming mongoId is not used or generated server-side
    id = id,
    enabled = enabled,
    code = code,
    description = description,
    shortDescription = shortDescription,
    reference = reference,
    mainProductCode = mainProductCode,
    barCode = barCode,
    factoryCode = factoryCode,
    brandCode = brandCode,
    packaging = packaging,
    packagingQuantity = packagingQuantity,
    createdAt = createdAt,
    updatedAt = updatedAt
)

package br.com.ecocentauro.yab.data.datasource.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import java.math.BigDecimal

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,

    @ColumnInfo(name = "enabled", defaultValue = "0")
    val enabled: Boolean,

    @ColumnInfo(name = "code")
    var code: String,

    @ColumnInfo(name = "description")
    var description: String,

    @ColumnInfo(name = "short_description")
    var shortDescription: String,

    @ColumnInfo(name = "reference")
    var reference: String,

    @ColumnInfo(name = "main_product_code")
    var mainProductCode: String,

    @ColumnInfo(name = "bar_code")
    var barCode: String,

    @ColumnInfo(name = "factory_code")
    var factoryCode: String,

    @ColumnInfo(name = "brand_code")
    var brandCode: String,

    @ColumnInfo(name = "packaging")
    var packaging: String,

    @ColumnInfo(name = "packaging_quantity", defaultValue = "0")
    var packagingQuantity: String,

    @ColumnInfo(name = "created_at", defaultValue = "0")
    val createdAt: Long,

    @ColumnInfo(name = "updated_at", defaultValue = "0")
    val updatedAt: Long
)

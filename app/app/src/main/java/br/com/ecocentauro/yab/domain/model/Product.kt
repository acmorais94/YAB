package br.com.ecocentauro.yab.domain.model

import java.math.BigDecimal

/**
 * Product é um Value Object (VO) ou Business Object (BO), geralmente conhecido em padrões de código
 * como a entidade utilizada na camada de inteligência e UI.
 *
 * Essa entidade não deve existir em camadas inferiores para manipulação de banco de dados ou envio de dados.
 * Se houver essa necessidade, um mapeamento para a entidade apropriada deve ser criado.
 *
 * Esse modelo, por ser um objeto, pode possuir atributos que facilitem seu acesso rápido na UI,
 * como formatação, totalizadores, etc.
 */
data class Product(
    val id: Long,
    var code: String,
    var description: String,
    var shortDescription: String,
    var reference: String,
    var mainProductCode: String,
    var barCode: String,
    var factoryCode: String,
    var brandCode: String,
    var packaging: String,
    var packagingQuantity: BigDecimal,
    val enabled: Boolean,
    val createdAt: String,
    val updatedAt: String,
) {
    fun getPresentationDescription(): String {
        return "${code.uppercase().padStart(6, '0')} - ${description.uppercase()}"
    }

    fun getPackagingPresentation(): String {
        return "${packagingQuantity.toInt().toString().padStart(2, '0')}/${packaging.uppercase()}"
    }
}

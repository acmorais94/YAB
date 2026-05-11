package br.com.ecocentauro.yab.ui.feature.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.ecocentauro.yab.domain.model.Product
import br.com.ecocentauro.yab.domain.usecase.product.ClearAllProductsUseCase
import br.com.ecocentauro.yab.domain.usecase.product.GetProductsUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

open class ProductViewModel : ViewModel(), KoinComponent {
    private val getProductsUseCase: GetProductsUseCase by inject()
    private val clearAllProductsUseCase: ClearAllProductsUseCase by inject()

    open fun getProducts(
        enabled: Boolean? = null,
        createdAtGreaterThan: Long? = null,
        updatedAtGreaterThan: Long? = null
    ): Flow<List<Product>> {
        return getProductsUseCase(
            enabled, createdAtGreaterThan, updatedAtGreaterThan)
    }

    open fun clearAllProducts() {
        viewModelScope.launch {
            clearAllProductsUseCase()
        }
    }
}
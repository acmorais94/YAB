package br.com.ecocentauro.yab.di

import br.com.ecocentauro.yab.ui.feature.product.ProductViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val uiModule = module {
    viewModel { ProductViewModel() }
}

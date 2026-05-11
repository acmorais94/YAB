package br.com.ecocentauro.yab.ui.feature.product

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.ecocentauro.yab.domain.model.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.math.BigDecimal

@Composable
fun ProductScreen(
    viewModel: ProductViewModel,
    modifier: Modifier = Modifier
) {
    val products by viewModel.getProducts().collectAsStateWithLifecycle(initialValue = emptyList())

    Column(
        modifier = modifier
            .background(color = Color(0xFFEAEAEB))
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f).padding(bottom = 8.dp)
        ) {
            items(products) { product ->
                ProductCard(product = product)
            }
        }

        Button(
            onClick = { viewModel.clearAllProducts() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Limpar")
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    ) {
        Column(
            modifier = Modifier
                .background(color = Color.White)
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                product.getPresentationDescription(),
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Bar Code",
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                    Text(
                        text = product.barCode,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Reference",
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                    Text(
                        text = product.reference,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Packaging",
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                    Text(
                        text = product.getPackagingPresentation(),
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Factory Code",
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                    Text(
                        text = product.factoryCode,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductScreenPreview() {
    val sampleProducts = listOf(
        Product(
            id = 1,
            enabled = true,
            code = "001",
            description = "Produto 1",
            shortDescription = "Desc curta",
            reference = "Ref1",
            mainProductCode = "MPC1",
            barCode = "123456",
            factoryCode = "FC1",
            brandCode = "BC1",
            packaging = "UN",
            packagingQuantity = BigDecimal(1),
            createdAt = "2026-05-10T22:57:35.955-03:00",
            updatedAt = "2026-05-10T22:57:35.955-03:00"
        ),
        Product(
            id = 2,
            enabled = true,
            code = "002",
            description = "Produto 2",
            shortDescription = "Desc curta 2",
            reference = "Ref2",
            mainProductCode = "MPC2",
            barCode = "789012",
            factoryCode = "FC2",
            brandCode = "BC2",
            packaging = "CX",
            packagingQuantity = BigDecimal(10),
            createdAt = "2026-05-10T22:57:35.955-03:00",
            updatedAt = "2026-05-10T22:57:35.955-03:00"
        )
    )

    ProductScreen(
        viewModel = object : ProductViewModel() {
            override fun getProducts(
                enabled: Boolean?,
                createdAtGreaterThan: Long?,
                updatedAtGreaterThan: Long?
            ): Flow<List<Product>> {
                return flowOf(sampleProducts)
            }

            override fun clearAllProducts() {
                // Do nothing in preview
            }
        }
    )
}
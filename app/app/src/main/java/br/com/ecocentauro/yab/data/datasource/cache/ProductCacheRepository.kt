package br.com.ecocentauro.yab.data.datasource.cache

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import br.com.ecocentauro.yab.domain.model.Product
import br.com.ecocentauro.yab.domain.repository.ProductCacheDataSource
import com.google.gson.Gson
import kotlinx.coroutines.flow.first

class ProductCacheRepository(
    private val context: Context
) : ProductCacheDataSource {
    private val Context.dataStore by preferencesDataStore(PREFERENCES_NAME)
    private val dataStore = context.dataStore
    private val gson = Gson()

    override suspend fun storeSelectedProduct(product: Product) {
        val productJson = gson.toJson(product)
        dataStore.edit { it[SELECTED_PRODUCT_KEY] = productJson }
    }

    override suspend fun retrieveSelectedProductCode(): String? {
        val preferences = dataStore.data.first()
        val productJson = preferences[SELECTED_PRODUCT_KEY]
        return productJson?.let {
            val product = gson.fromJson(it, Product::class.java)
            product.code
        }
    }

    override suspend fun clearSelectedProduct() {
        dataStore.edit { it.remove(SELECTED_PRODUCT_KEY) }
    }

    override suspend fun storeLastSyncTimestamp(timestamp: Long) {
        dataStore.edit { it[LAST_SYNC_TIMESTAMP_KEY] = timestamp }
    }

    override suspend fun retrieveLastSyncTimestamp(): Long? {
        val preferences = dataStore.data.first()
        return preferences[LAST_SYNC_TIMESTAMP_KEY]
    }

    override suspend fun storeSyncId(syncId: Long) {
        dataStore.edit { it[SYNC_ID_KEY] = syncId }
    }

    override suspend fun retrieveSyncId(): Long? {
        val preferences = dataStore.data.first()
        return preferences[SYNC_ID_KEY]
    }

    companion object {
        private const val PREFERENCES_NAME = "product_cache"
        private val SELECTED_PRODUCT_KEY = stringPreferencesKey("selected_product")
        private val LAST_SYNC_TIMESTAMP_KEY = longPreferencesKey("last_sync_timestamp")
        private val SYNC_ID_KEY = longPreferencesKey("sync_id")
    }
}

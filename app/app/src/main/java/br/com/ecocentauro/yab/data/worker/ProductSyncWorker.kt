package br.com.ecocentauro.yab.data.worker

import android.content.Context
import android.util.Log
import androidx.work.*
import br.com.ecocentauro.yab.domain.repository.ProductCacheDataSource
import br.com.ecocentauro.yab.domain.repository.ProductLocalDataSource
import br.com.ecocentauro.yab.domain.repository.ProductRemoteDataSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import java.util.concurrent.TimeUnit

class ProductSyncWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams), KoinComponent {
    private val remoteDataSource: ProductRemoteDataSource by inject()
    private val localDataSource: ProductLocalDataSource by inject()
    private val cacheDataSource: ProductCacheDataSource by inject()

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            val currentSyncId = cacheDataSource.retrieveSyncId() ?: 1L
            val product = remoteDataSource.getProduct(currentSyncId.toString())

            if (product != null) {
                localDataSource.saveProduct(product)
            } else {
                Log.w("ProductSyncWorker", "Produto não encontrado para ID: $currentSyncId")
            }

            // Incrementa o ID
            val nextSyncId = currentSyncId + 1
            cacheDataSource.storeSyncId(nextSyncId)

            // Agenda o próximo worker com atraso de 15 segundos
            val workRequest = OneTimeWorkRequestBuilder<ProductSyncWorker>()
                .setInitialDelay(DELAY, TimeUnit.SECONDS)
                .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
                .build()

            WorkManager.getInstance(applicationContext).enqueue(workRequest)
            Result.success()
        } catch (e: Exception) {
            Log.e("ProductSyncWorker", "Erro na sincronização", e)
            Result.retry()
        }
    }

    companion object {
        private const val DELAY = 15L
    }
}

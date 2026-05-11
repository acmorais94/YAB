package br.com.ecocentauro.yab.domain.usecase.product.worker

import androidx.work.*
import br.com.ecocentauro.yab.data.worker.ProductSyncWorker

class StartProductSyncUseCase(
    private val workManager: WorkManager
) {
    operator fun invoke() {
        val syncWorkRequest = OneTimeWorkRequestBuilder<ProductSyncWorker>()
            .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
            .build()

        workManager.beginUniqueWork(
            uniqueWorkName = WORK_TAG,
            existingWorkPolicy = ExistingWorkPolicy.KEEP,
            request = syncWorkRequest
        ).enqueue()
    }

    companion object {
        const val WORK_TAG = "product_sync_work"
    }
}

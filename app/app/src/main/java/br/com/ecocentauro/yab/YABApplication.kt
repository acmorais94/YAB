package br.com.ecocentauro.yab

import android.app.Application
import androidx.work.Configuration
import androidx.work.WorkManager
import androidx.work.WorkerFactory
import br.com.ecocentauro.yab.di.cacheModule
import br.com.ecocentauro.yab.di.databaseModule
import br.com.ecocentauro.yab.di.domainModule
import br.com.ecocentauro.yab.di.networkModule
import br.com.ecocentauro.yab.di.uiModule
import br.com.ecocentauro.yab.di.workerModule
import br.com.ecocentauro.yab.domain.usecase.product.worker.StartProductSyncUseCase
import org.koin.android.ext.android.inject
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

/**
 * YAB or "Yet Another Boilerplate" is a sample Android application that demonstrates a clean architecture approach
 * with a modular structure. It includes features such as product listing, product details, and product management,
 * utilizing modern Android development practices and libraries.
 */
class YABApplication : Application() {
    private val startProductSyncUseCase: StartProductSyncUseCase by inject()
    private val workerFactory: WorkerFactory by inject()

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@YABApplication)
            modules(
                cacheModule,
                databaseModule,
                domainModule,
                networkModule,
                uiModule,
                workerModule
            )
        }

        // Initialize WorkManager with custom factory
        WorkManager.initialize(
            this,
            Configuration.Builder()
                .setWorkerFactory(workerFactory)
                .build()
        )

        // Serviços em background via WorkManager
        startProductSyncUseCase()
    }
}

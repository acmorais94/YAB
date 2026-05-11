package br.com.ecocentauro.yab.di

import android.content.Context
import androidx.work.ListenableWorker
import androidx.work.WorkManager
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import org.koin.android.ext.koin.androidContext
import org.koin.core.component.KoinComponent
import org.koin.dsl.module

class KoinWorkerFactory : WorkerFactory(), KoinComponent {
    override fun createWorker(
        appContext: Context,
        workerClassName: String,
        workerParameters: WorkerParameters
    ): ListenableWorker? {
        return try {
            val workerClass = Class.forName(workerClassName)
            val constructor = workerClass.getDeclaredConstructor(Context::class.java, WorkerParameters::class.java)
            constructor.newInstance(appContext, workerParameters) as ListenableWorker
        } catch (e: Exception) {
            null
        }
    }
}

val workerModule = module {
    single { WorkManager.getInstance(androidContext()) }
    single<WorkerFactory> { KoinWorkerFactory() }
}
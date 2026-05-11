package br.com.ecocentauro.yab.data.datasource.database

import androidx.room.Database
import androidx.room.RoomDatabase
import br.com.ecocentauro.yab.data.datasource.database.dao.ProductDao
import br.com.ecocentauro.yab.data.datasource.database.entity.ProductEntity

@Database(
    entities = [
        ProductEntity::class
   ],
    version = 1
)
abstract class YABDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
}

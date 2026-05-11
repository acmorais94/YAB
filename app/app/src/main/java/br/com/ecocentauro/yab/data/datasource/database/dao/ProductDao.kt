package br.com.ecocentauro.yab.data.datasource.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import br.com.ecocentauro.yab.data.datasource.database.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Query("""
        SELECT * FROM products
        WHERE (:enabled IS NULL OR enabled = :enabled) 
          AND (:createdAtGreaterThan IS NULL OR created_at > :createdAtGreaterThan) 
          AND (:updatedAtGreaterThan IS NULL OR updated_at > :updatedAtGreaterThan)
    """)
    fun selectAll(
        enabled: Boolean? = null,
        createdAtGreaterThan: Long? = null,
        updatedAtGreaterThan: Long? = null
    ): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE id = :id")
    suspend fun select(id: Long): ProductEntity?

    @Query("SELECT * FROM products WHERE code = :code")
    suspend fun select(code: String): ProductEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: ProductEntity)

    @Update
    suspend fun update(product: ProductEntity)

    @Query("DELETE FROM products WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("DELETE FROM products")
    suspend fun deleteAll()
}

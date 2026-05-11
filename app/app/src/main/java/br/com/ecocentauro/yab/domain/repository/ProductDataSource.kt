package br.com.ecocentauro.yab.domain.repository

import br.com.ecocentauro.yab.domain.model.Product
import kotlinx.coroutines.flow.Flow

/**
 * Este arquivo contém instruções a respeito das interfaces associadas a operações de dados, organizadas em três camadas
 * de data source, sendo:
 * - Banco de dados local (para persistência local)
 * - Cache (para acesso rápido)
 * - API remota (para comunicação com o servidor)
 *
 * ## Regras:
 * - Cada interface está associada a um data source específico e define um contrato exclusivo para suas operações.
 * - Não use uma interface em outro data source, mesmo que as operações sejam semelhantes (ex.: CRUD).
 * - Não adicione uma função que não será usada; se uma função for descontinuada, exclua-a junto com artefatos relacionados.
 * - Não prefixe a interface com 'I' (ex.: IProductLocalDataSource) — isso é antiquado e desaconselhado pela Clean Arch.
 * - Nomes de interfaces devem estar no singular, pois representam a fonte de dados e não a entidade em si.
 * - Agrupe as interfaces no mesmo arquivo para facilitar a manutenção e a organização.
 */

/**
 * Interface para `operações de banco de dados local` relacionadas ao modelo [Product].
 *
 * ## Nomenclatura da interface:
 * - Nomes das interfaces devem começar com o nome do modelo (entidade) seguido do sufixo "LocalDataSource".
 * - Use-a sempre no singular para indicar que se trata de uma fonte de dados e não a entidade em si.
 *
 * ## Nomenclatura das funções:
 * Os nomes das funções seguem o padrão: Ação + Entidade, onde:
 * - Ação: indica a operação a ser realizada (get, save, etc)
 * - Entidade: refere-se ao modelo de dados (Product)
 *
 * Quando o resultado da operação for uma lista de itens, o nome da função deve ser pluralizado (ex.: getProducts).
 *
 * ## Prefixos para as funções:
 * Use os seguintes prefixos para as funções, de acordo com a operação realizada:
 * - get: para consultas e buscas de dados (equivalente a SELECT no SQL)
 * - save: para inserção de novos registros (equivalente a INSERT no SQL)
 * - update: para atualização de registros existentes (equivalente a UPDATE no SQL)
 * - delete: para remoção de registros (equivalente a DELETE no SQL)
 * - calculate: para operações de cálculo, como somas ou agregações
 * - compare: para comparações entre entidades
 */
interface ProductLocalDataSource {
    fun getProducts(
        enabled: Boolean? = null,
        createdAtGreaterThan: Long? = null,
        updatedAtGreaterThan: Long? = null
    ): Flow<List<Product>>
    suspend fun getProduct(id: Long): Product?
    suspend fun getProduct(code: String): Product?
    suspend fun saveProduct(product: Product)
    suspend fun updateProduct(product: Product)
    suspend fun deleteProduct(id: Long)
    suspend fun clearAllProducts()
}

/**
 * Interface para `operações de cache` relacionadas ao modelo [Product].
 *
 * O cache é usado para armazenamento temporário de dados em `SharedPreferences`, `DataStore` ou similares, visando
 * acesso rápido e redução de chamadas a fontes mais custosas (local ou remoto).
 *
 * ## Nomenclatura da interface:
 * - Nomes das interfaces devem começar com o nome do modelo (entidade) seguido do sufixo "CacheDataSource".
 * - Use-a sempre no singular para indicar que se trata de uma fonte de dados e não a entidade em si.
 *
 * ## Nomenclatura das funções:
 * Os nomes das funções seguem o padrão: Ação + Entidade, onde:
 * - Ação: indica a operação a ser realizada (store, retrieve, contains, clear, etc)
 * - Entidade: refere-se ao modelo de dados (Product)
 *
 * Quando o resultado da operação for uma lista de itens, o nome da função deve ser pluralizado (ex.: storeProducts).
 *
 * ## Prefixos para as funções:
 * Use os seguintes prefixos para as funções, de acordo com a operação realizada:
 * - retrieve: para recuperar dados do cache
 * - store: para salvar dados no cache (ex.: armazenar em SharedPreferences ou DataStore)
 * - contains: para verificar se dados estão em cache
 * - clear: para limpar dados do cache
 */
interface ProductCacheDataSource {
    suspend fun storeSelectedProduct(product: Product)
    suspend fun retrieveSelectedProductCode(): String?
    suspend fun clearSelectedProduct()
    suspend fun storeLastSyncTimestamp(timestamp: Long)
    suspend fun retrieveLastSyncTimestamp(): Long?
    suspend fun storeSyncId(syncId: Long)
    suspend fun retrieveSyncId(): Long?
}

/**
 * Interface para `operações remotas` relacionadas ao modelo [Product].
 *
 * ## Nomenclatura da interface:
 * - Nomes das interfaces devem começar com o nome do modelo (entidade) seguido do sufixo "RemoteDataSource".
 * - Use-a sempre no singular para indicar que se trata de uma fonte de dados e não a entidade em si.
 *
 * ## Nomenclatura das funções:
 * Os nomes das funções seguem o padrão: Ação + Entidade, onde:
 * - Ação: indica a operação a ser realizada (get, save, update, etc)
 * - Entidade: refere-se ao modelo de dados (Product)
 *
 * Quando o resultado da operação for uma lista de itens, o nome da função deve ser pluralizado (ex.: selectProducts).
 *
 * ## Prefixos para as funções:
 * Use os seguintes prefixos para as funções, de acordo com a operação realizada:
 * - get: para consultas e buscas de dados (equivalente a GET no HTTP)
 * - save: para inserção de novos registros (equivalente a POST no HTTP)
 * - update: para atualização de registros existentes (equivalente a PUT/PATCH no HTTP)
 * - delete: para remoção de registros (equivalente a DELETE no HTTP)
 */
interface ProductRemoteDataSource {
    suspend fun getProducts(): List<Product>
    suspend fun getProduct(id: String): Product?
    suspend fun saveProduct(product: Product)
    suspend fun updateProduct(product: Product)
    suspend fun deleteProduct(id: String)
}

package dev.normansanchez.mc_data.characters

import androidx.room.*
import dev.normansanchez.mc_domain.characters.CharacterSummary
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "characters")
internal data class StoredCharacter(@PrimaryKey val id: Int, val name: String, val thumbnail: String?, val details: String)

@Entity(tableName = "catalog_status")
internal data class CatalogStatus(
    @PrimaryKey val id: Int = 1, val checkedAt: Long? = null, val eTag: String? = null,
    val failedAt: Long? = null
)

@Dao
internal abstract class CharactersLocalDataSource {
    @Query("SELECT id, name, thumbnail FROM characters ORDER BY name COLLATE NOCASE, id")
    abstract fun roster(): Flow<List<CharacterSummary>>

    @Query("SELECT details FROM characters WHERE id = :id")
    abstract fun details(id: Int): Flow<String?>

    @Query("SELECT * FROM catalog_status WHERE id = 1")
    abstract suspend fun status(): CatalogStatus?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun saveStatus(status: CatalogStatus)

    @Query("DELETE FROM characters")
    protected abstract suspend fun clear()

    @Insert
    protected abstract suspend fun insert(rows: List<StoredCharacter>)

    @Transaction
    open suspend fun replace(rows: List<StoredCharacter>, status: CatalogStatus) {
        clear()
        insert(rows)
        saveStatus(status)
    }
}

@Database(entities = [StoredCharacter::class, CatalogStatus::class], version = 1, exportSchema = false)
internal abstract class CharactersDatabase : RoomDatabase() {
    abstract fun characters(): CharactersLocalDataSource
}

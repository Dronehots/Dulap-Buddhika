package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.DictionaryEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface DictionaryDao {
    @Query("SELECT * FROM dictionary_entries ORDER BY korean ASC")
    fun getAllEntries(): Flow<List<DictionaryEntry>>

    @Query("SELECT * FROM dictionary_entries WHERE isFavorite = 1 ORDER BY korean ASC")
    fun getFavoriteEntries(): Flow<List<DictionaryEntry>>

    @Query("""
        SELECT * FROM dictionary_entries 
        WHERE (korean LIKE '%' || :query || '%' 
           OR romanization LIKE '%' || :query || '%' 
           OR sinhala LIKE '%' || :query || '%')
          AND (:category = 'All' OR category = :category)
        ORDER BY 
          CASE WHEN korean LIKE :query || '%' THEN 0 ELSE 1 END,
          korean ASC
    """)
    fun searchEntries(query: String, category: String = "All"): Flow<List<DictionaryEntry>>

    @Query("SELECT * FROM dictionary_entries WHERE id = :id")
    suspend fun getEntryById(id: Int): DictionaryEntry?

    @Query("SELECT DISTINCT category FROM dictionary_entries")
    fun getCategories(): Flow<List<String>>

    @Query("SELECT COUNT(*) FROM dictionary_entries")
    fun getTotalCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM dictionary_entries WHERE isFavorite = 1")
    fun getFavoriteCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entries: List<DictionaryEntry>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: DictionaryEntry)

    @Update
    suspend fun update(entry: DictionaryEntry)

    @Query("UPDATE dictionary_entries SET isFavorite = :isFav WHERE id = :id")
    suspend fun setFavorite(id: Int, isFav: Boolean)

    @Query("UPDATE dictionary_entries SET userNotes = :notes WHERE id = :id")
    suspend fun updateNotes(id: Int, notes: String)

    @Query("DELETE FROM dictionary_entries WHERE id = :id")
    suspend fun deleteEntry(id: Int)
}

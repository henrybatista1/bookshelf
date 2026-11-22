package com.example.bookshelf.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Query("SELECT * FROM book_entries")
    fun getAllEntries(): Flow<List<BookEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: BookEntity)

    @Delete
    suspend fun deleteEntry(entry: BookEntity)

    @Update
    suspend fun updateEntry(entry: BookEntity)

}
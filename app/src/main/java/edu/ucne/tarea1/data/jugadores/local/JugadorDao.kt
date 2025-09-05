package edu.ucne.tarea1.data.jugadores.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface JugadorDao {
    @Query("SELECT * FROM jugadores ORDER BY jugadorId DESC")
    suspend fun observeAll(): Flow<List<JugadorEntity>>

    @Query("SELECT * FROM jugadores WHERE jugadorId = :id")
    suspend fun getById(id: Int): JugadorEntity?

    @Upsert
    suspend fun upsert(jugador: JugadorEntity)

    @Delete
    suspend fun delete(jugador: JugadorEntity)

    @Query("DELETE FROM jugadores WHERE jugadorId = :id")
    suspend fun deleteById(id: Int)
}
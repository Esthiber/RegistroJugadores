package edu.ucne.tarea1.data.jugadores.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "jugadores")
class JugadorEntity {
    @PrimaryKey(autoGenerate = true)
    var jugadorId: Int = 0
    var nombre: String = ""
    var partidas: Int = 0
}
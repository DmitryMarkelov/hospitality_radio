package org.onedroid.radiowave.`data`.database

import androidx.room.RoomDatabaseConstructor

public actual object BookDatabaseConstructor : RoomDatabaseConstructor<RadioWaveDatabase> {
  actual override fun initialize(): RadioWaveDatabase =
      org.onedroid.radiowave.`data`.database.RadioWaveDatabase_Impl()
}

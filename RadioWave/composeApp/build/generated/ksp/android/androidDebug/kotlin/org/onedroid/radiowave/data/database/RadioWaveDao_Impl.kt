package org.onedroid.radiowave.`data`.database

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.EntityUpsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class RadioWaveDao_Impl(
  __db: RoomDatabase,
) : RadioWaveDao {
  private val __db: RoomDatabase

  private val __upsertAdapterOfRadioEntity: EntityUpsertAdapter<RadioEntity>
  init {
    this.__db = __db
    this.__upsertAdapterOfRadioEntity = EntityUpsertAdapter<RadioEntity>(object :
        EntityInsertAdapter<RadioEntity>() {
      protected override fun createQuery(): String =
          "INSERT INTO `RadioEntity` (`stationuuid`,`bitrate`,`clickcount`,`clicktrend`,`country`,`countrycode`,`favicon`,`geoLat`,`geoLong`,`hasExtendedInfo`,`hls`,`homepage`,`language`,`name`,`serveruuid`,`state`,`tags`,`url`,`urlResolved`,`isSaved`,`timeStamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: RadioEntity) {
        statement.bindText(1, entity.stationuuid)
        statement.bindLong(2, entity.bitrate.toLong())
        statement.bindLong(3, entity.clickcount.toLong())
        statement.bindLong(4, entity.clicktrend.toLong())
        statement.bindText(5, entity.country)
        statement.bindText(6, entity.countrycode)
        statement.bindText(7, entity.favicon)
        val _tmpGeoLat: Double? = entity.geoLat
        if (_tmpGeoLat == null) {
          statement.bindNull(8)
        } else {
          statement.bindDouble(8, _tmpGeoLat)
        }
        val _tmpGeoLong: Double? = entity.geoLong
        if (_tmpGeoLong == null) {
          statement.bindNull(9)
        } else {
          statement.bindDouble(9, _tmpGeoLong)
        }
        val _tmp: Int = if (entity.hasExtendedInfo) 1 else 0
        statement.bindLong(10, _tmp.toLong())
        statement.bindLong(11, entity.hls.toLong())
        statement.bindText(12, entity.homepage)
        statement.bindText(13, entity.language)
        statement.bindText(14, entity.name)
        val _tmpServeruuid: String? = entity.serveruuid
        if (_tmpServeruuid == null) {
          statement.bindNull(15)
        } else {
          statement.bindText(15, _tmpServeruuid)
        }
        statement.bindText(16, entity.state)
        statement.bindText(17, entity.tags)
        statement.bindText(18, entity.url)
        statement.bindText(19, entity.urlResolved)
        val _tmp_1: Int = if (entity.isSaved) 1 else 0
        statement.bindLong(20, _tmp_1.toLong())
        val _tmpTimeStamp: Long? = entity.timeStamp
        if (_tmpTimeStamp == null) {
          statement.bindNull(21)
        } else {
          statement.bindLong(21, _tmpTimeStamp)
        }
      }
    }, object : EntityDeleteOrUpdateAdapter<RadioEntity>() {
      protected override fun createQuery(): String =
          "UPDATE `RadioEntity` SET `stationuuid` = ?,`bitrate` = ?,`clickcount` = ?,`clicktrend` = ?,`country` = ?,`countrycode` = ?,`favicon` = ?,`geoLat` = ?,`geoLong` = ?,`hasExtendedInfo` = ?,`hls` = ?,`homepage` = ?,`language` = ?,`name` = ?,`serveruuid` = ?,`state` = ?,`tags` = ?,`url` = ?,`urlResolved` = ?,`isSaved` = ?,`timeStamp` = ? WHERE `stationuuid` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: RadioEntity) {
        statement.bindText(1, entity.stationuuid)
        statement.bindLong(2, entity.bitrate.toLong())
        statement.bindLong(3, entity.clickcount.toLong())
        statement.bindLong(4, entity.clicktrend.toLong())
        statement.bindText(5, entity.country)
        statement.bindText(6, entity.countrycode)
        statement.bindText(7, entity.favicon)
        val _tmpGeoLat: Double? = entity.geoLat
        if (_tmpGeoLat == null) {
          statement.bindNull(8)
        } else {
          statement.bindDouble(8, _tmpGeoLat)
        }
        val _tmpGeoLong: Double? = entity.geoLong
        if (_tmpGeoLong == null) {
          statement.bindNull(9)
        } else {
          statement.bindDouble(9, _tmpGeoLong)
        }
        val _tmp: Int = if (entity.hasExtendedInfo) 1 else 0
        statement.bindLong(10, _tmp.toLong())
        statement.bindLong(11, entity.hls.toLong())
        statement.bindText(12, entity.homepage)
        statement.bindText(13, entity.language)
        statement.bindText(14, entity.name)
        val _tmpServeruuid: String? = entity.serveruuid
        if (_tmpServeruuid == null) {
          statement.bindNull(15)
        } else {
          statement.bindText(15, _tmpServeruuid)
        }
        statement.bindText(16, entity.state)
        statement.bindText(17, entity.tags)
        statement.bindText(18, entity.url)
        statement.bindText(19, entity.urlResolved)
        val _tmp_1: Int = if (entity.isSaved) 1 else 0
        statement.bindLong(20, _tmp_1.toLong())
        val _tmpTimeStamp: Long? = entity.timeStamp
        if (_tmpTimeStamp == null) {
          statement.bindNull(21)
        } else {
          statement.bindLong(21, _tmpTimeStamp)
        }
        statement.bindText(22, entity.stationuuid)
      }
    })
  }

  public override suspend fun upsert(radioEntity: RadioEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __upsertAdapterOfRadioEntity.upsert(_connection, radioEntity)
  }

  public override suspend fun upsertRecentlyUpdatedRadios(radioEntities: List<RadioEntity>): Unit =
      performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfRadioEntity.upsert(_connection, radioEntities)
  }

  public override fun getSavedRadios(): Flow<List<RadioEntity>> {
    val _sql: String = "SELECT * FROM RadioEntity WHERE isSaved = 1"
    return createFlow(__db, false, arrayOf("RadioEntity")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _cursorIndexOfStationuuid: Int = getColumnIndexOrThrow(_stmt, "stationuuid")
        val _cursorIndexOfBitrate: Int = getColumnIndexOrThrow(_stmt, "bitrate")
        val _cursorIndexOfClickcount: Int = getColumnIndexOrThrow(_stmt, "clickcount")
        val _cursorIndexOfClicktrend: Int = getColumnIndexOrThrow(_stmt, "clicktrend")
        val _cursorIndexOfCountry: Int = getColumnIndexOrThrow(_stmt, "country")
        val _cursorIndexOfCountrycode: Int = getColumnIndexOrThrow(_stmt, "countrycode")
        val _cursorIndexOfFavicon: Int = getColumnIndexOrThrow(_stmt, "favicon")
        val _cursorIndexOfGeoLat: Int = getColumnIndexOrThrow(_stmt, "geoLat")
        val _cursorIndexOfGeoLong: Int = getColumnIndexOrThrow(_stmt, "geoLong")
        val _cursorIndexOfHasExtendedInfo: Int = getColumnIndexOrThrow(_stmt, "hasExtendedInfo")
        val _cursorIndexOfHls: Int = getColumnIndexOrThrow(_stmt, "hls")
        val _cursorIndexOfHomepage: Int = getColumnIndexOrThrow(_stmt, "homepage")
        val _cursorIndexOfLanguage: Int = getColumnIndexOrThrow(_stmt, "language")
        val _cursorIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _cursorIndexOfServeruuid: Int = getColumnIndexOrThrow(_stmt, "serveruuid")
        val _cursorIndexOfState: Int = getColumnIndexOrThrow(_stmt, "state")
        val _cursorIndexOfTags: Int = getColumnIndexOrThrow(_stmt, "tags")
        val _cursorIndexOfUrl: Int = getColumnIndexOrThrow(_stmt, "url")
        val _cursorIndexOfUrlResolved: Int = getColumnIndexOrThrow(_stmt, "urlResolved")
        val _cursorIndexOfIsSaved: Int = getColumnIndexOrThrow(_stmt, "isSaved")
        val _cursorIndexOfTimeStamp: Int = getColumnIndexOrThrow(_stmt, "timeStamp")
        val _result: MutableList<RadioEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: RadioEntity
          val _tmpStationuuid: String
          _tmpStationuuid = _stmt.getText(_cursorIndexOfStationuuid)
          val _tmpBitrate: Int
          _tmpBitrate = _stmt.getLong(_cursorIndexOfBitrate).toInt()
          val _tmpClickcount: Int
          _tmpClickcount = _stmt.getLong(_cursorIndexOfClickcount).toInt()
          val _tmpClicktrend: Int
          _tmpClicktrend = _stmt.getLong(_cursorIndexOfClicktrend).toInt()
          val _tmpCountry: String
          _tmpCountry = _stmt.getText(_cursorIndexOfCountry)
          val _tmpCountrycode: String
          _tmpCountrycode = _stmt.getText(_cursorIndexOfCountrycode)
          val _tmpFavicon: String
          _tmpFavicon = _stmt.getText(_cursorIndexOfFavicon)
          val _tmpGeoLat: Double?
          if (_stmt.isNull(_cursorIndexOfGeoLat)) {
            _tmpGeoLat = null
          } else {
            _tmpGeoLat = _stmt.getDouble(_cursorIndexOfGeoLat)
          }
          val _tmpGeoLong: Double?
          if (_stmt.isNull(_cursorIndexOfGeoLong)) {
            _tmpGeoLong = null
          } else {
            _tmpGeoLong = _stmt.getDouble(_cursorIndexOfGeoLong)
          }
          val _tmpHasExtendedInfo: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_cursorIndexOfHasExtendedInfo).toInt()
          _tmpHasExtendedInfo = _tmp != 0
          val _tmpHls: Int
          _tmpHls = _stmt.getLong(_cursorIndexOfHls).toInt()
          val _tmpHomepage: String
          _tmpHomepage = _stmt.getText(_cursorIndexOfHomepage)
          val _tmpLanguage: String
          _tmpLanguage = _stmt.getText(_cursorIndexOfLanguage)
          val _tmpName: String
          _tmpName = _stmt.getText(_cursorIndexOfName)
          val _tmpServeruuid: String?
          if (_stmt.isNull(_cursorIndexOfServeruuid)) {
            _tmpServeruuid = null
          } else {
            _tmpServeruuid = _stmt.getText(_cursorIndexOfServeruuid)
          }
          val _tmpState: String
          _tmpState = _stmt.getText(_cursorIndexOfState)
          val _tmpTags: String
          _tmpTags = _stmt.getText(_cursorIndexOfTags)
          val _tmpUrl: String
          _tmpUrl = _stmt.getText(_cursorIndexOfUrl)
          val _tmpUrlResolved: String
          _tmpUrlResolved = _stmt.getText(_cursorIndexOfUrlResolved)
          val _tmpIsSaved: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_cursorIndexOfIsSaved).toInt()
          _tmpIsSaved = _tmp_1 != 0
          val _tmpTimeStamp: Long?
          if (_stmt.isNull(_cursorIndexOfTimeStamp)) {
            _tmpTimeStamp = null
          } else {
            _tmpTimeStamp = _stmt.getLong(_cursorIndexOfTimeStamp)
          }
          _item =
              RadioEntity(_tmpStationuuid,_tmpBitrate,_tmpClickcount,_tmpClicktrend,_tmpCountry,_tmpCountrycode,_tmpFavicon,_tmpGeoLat,_tmpGeoLong,_tmpHasExtendedInfo,_tmpHls,_tmpHomepage,_tmpLanguage,_tmpName,_tmpServeruuid,_tmpState,_tmpTags,_tmpUrl,_tmpUrlResolved,_tmpIsSaved,_tmpTimeStamp)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getAllRadios(): Flow<List<RadioEntity>> {
    val _sql: String = "SELECT * FROM RadioEntity"
    return createFlow(__db, false, arrayOf("RadioEntity")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _cursorIndexOfStationuuid: Int = getColumnIndexOrThrow(_stmt, "stationuuid")
        val _cursorIndexOfBitrate: Int = getColumnIndexOrThrow(_stmt, "bitrate")
        val _cursorIndexOfClickcount: Int = getColumnIndexOrThrow(_stmt, "clickcount")
        val _cursorIndexOfClicktrend: Int = getColumnIndexOrThrow(_stmt, "clicktrend")
        val _cursorIndexOfCountry: Int = getColumnIndexOrThrow(_stmt, "country")
        val _cursorIndexOfCountrycode: Int = getColumnIndexOrThrow(_stmt, "countrycode")
        val _cursorIndexOfFavicon: Int = getColumnIndexOrThrow(_stmt, "favicon")
        val _cursorIndexOfGeoLat: Int = getColumnIndexOrThrow(_stmt, "geoLat")
        val _cursorIndexOfGeoLong: Int = getColumnIndexOrThrow(_stmt, "geoLong")
        val _cursorIndexOfHasExtendedInfo: Int = getColumnIndexOrThrow(_stmt, "hasExtendedInfo")
        val _cursorIndexOfHls: Int = getColumnIndexOrThrow(_stmt, "hls")
        val _cursorIndexOfHomepage: Int = getColumnIndexOrThrow(_stmt, "homepage")
        val _cursorIndexOfLanguage: Int = getColumnIndexOrThrow(_stmt, "language")
        val _cursorIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _cursorIndexOfServeruuid: Int = getColumnIndexOrThrow(_stmt, "serveruuid")
        val _cursorIndexOfState: Int = getColumnIndexOrThrow(_stmt, "state")
        val _cursorIndexOfTags: Int = getColumnIndexOrThrow(_stmt, "tags")
        val _cursorIndexOfUrl: Int = getColumnIndexOrThrow(_stmt, "url")
        val _cursorIndexOfUrlResolved: Int = getColumnIndexOrThrow(_stmt, "urlResolved")
        val _cursorIndexOfIsSaved: Int = getColumnIndexOrThrow(_stmt, "isSaved")
        val _cursorIndexOfTimeStamp: Int = getColumnIndexOrThrow(_stmt, "timeStamp")
        val _result: MutableList<RadioEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: RadioEntity
          val _tmpStationuuid: String
          _tmpStationuuid = _stmt.getText(_cursorIndexOfStationuuid)
          val _tmpBitrate: Int
          _tmpBitrate = _stmt.getLong(_cursorIndexOfBitrate).toInt()
          val _tmpClickcount: Int
          _tmpClickcount = _stmt.getLong(_cursorIndexOfClickcount).toInt()
          val _tmpClicktrend: Int
          _tmpClicktrend = _stmt.getLong(_cursorIndexOfClicktrend).toInt()
          val _tmpCountry: String
          _tmpCountry = _stmt.getText(_cursorIndexOfCountry)
          val _tmpCountrycode: String
          _tmpCountrycode = _stmt.getText(_cursorIndexOfCountrycode)
          val _tmpFavicon: String
          _tmpFavicon = _stmt.getText(_cursorIndexOfFavicon)
          val _tmpGeoLat: Double?
          if (_stmt.isNull(_cursorIndexOfGeoLat)) {
            _tmpGeoLat = null
          } else {
            _tmpGeoLat = _stmt.getDouble(_cursorIndexOfGeoLat)
          }
          val _tmpGeoLong: Double?
          if (_stmt.isNull(_cursorIndexOfGeoLong)) {
            _tmpGeoLong = null
          } else {
            _tmpGeoLong = _stmt.getDouble(_cursorIndexOfGeoLong)
          }
          val _tmpHasExtendedInfo: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_cursorIndexOfHasExtendedInfo).toInt()
          _tmpHasExtendedInfo = _tmp != 0
          val _tmpHls: Int
          _tmpHls = _stmt.getLong(_cursorIndexOfHls).toInt()
          val _tmpHomepage: String
          _tmpHomepage = _stmt.getText(_cursorIndexOfHomepage)
          val _tmpLanguage: String
          _tmpLanguage = _stmt.getText(_cursorIndexOfLanguage)
          val _tmpName: String
          _tmpName = _stmt.getText(_cursorIndexOfName)
          val _tmpServeruuid: String?
          if (_stmt.isNull(_cursorIndexOfServeruuid)) {
            _tmpServeruuid = null
          } else {
            _tmpServeruuid = _stmt.getText(_cursorIndexOfServeruuid)
          }
          val _tmpState: String
          _tmpState = _stmt.getText(_cursorIndexOfState)
          val _tmpTags: String
          _tmpTags = _stmt.getText(_cursorIndexOfTags)
          val _tmpUrl: String
          _tmpUrl = _stmt.getText(_cursorIndexOfUrl)
          val _tmpUrlResolved: String
          _tmpUrlResolved = _stmt.getText(_cursorIndexOfUrlResolved)
          val _tmpIsSaved: Boolean
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_cursorIndexOfIsSaved).toInt()
          _tmpIsSaved = _tmp_1 != 0
          val _tmpTimeStamp: Long?
          if (_stmt.isNull(_cursorIndexOfTimeStamp)) {
            _tmpTimeStamp = null
          } else {
            _tmpTimeStamp = _stmt.getLong(_cursorIndexOfTimeStamp)
          }
          _item =
              RadioEntity(_tmpStationuuid,_tmpBitrate,_tmpClickcount,_tmpClicktrend,_tmpCountry,_tmpCountrycode,_tmpFavicon,_tmpGeoLat,_tmpGeoLong,_tmpHasExtendedInfo,_tmpHls,_tmpHomepage,_tmpLanguage,_tmpName,_tmpServeruuid,_tmpState,_tmpTags,_tmpUrl,_tmpUrlResolved,_tmpIsSaved,_tmpTimeStamp)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun isSaved(id: String): Flow<Boolean> {
    val _sql: String = "SELECT isSaved FROM RadioEntity WHERE stationuuid = ?"
    return createFlow(__db, false, arrayOf("RadioEntity")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _result: Boolean
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp != 0
        } else {
          _result = false
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteSavedRadio(id: String) {
    val _sql: String = "DELETE FROM RadioEntity WHERE stationuuid = ? AND isSaved = 1"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearAll() {
    val _sql: String = "DELETE FROM RadioEntity"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}

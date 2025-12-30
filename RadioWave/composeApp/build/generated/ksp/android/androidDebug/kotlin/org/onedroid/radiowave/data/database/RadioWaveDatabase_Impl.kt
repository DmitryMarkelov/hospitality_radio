package org.onedroid.radiowave.`data`.database

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class RadioWaveDatabase_Impl : RadioWaveDatabase() {
  private val _radioWaveDao: Lazy<RadioWaveDao> = lazy {
    RadioWaveDao_Impl(this)
  }


  public override val radioWaveDao: RadioWaveDao
    get() = _radioWaveDao.value

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1,
        "6b6deb8ad4c08e692be97cfe48abf61c", "13a8880cda23b0dc41e6ae867cf5ec4e") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `RadioEntity` (`stationuuid` TEXT NOT NULL, `bitrate` INTEGER NOT NULL, `clickcount` INTEGER NOT NULL, `clicktrend` INTEGER NOT NULL, `country` TEXT NOT NULL, `countrycode` TEXT NOT NULL, `favicon` TEXT NOT NULL, `geoLat` REAL, `geoLong` REAL, `hasExtendedInfo` INTEGER NOT NULL, `hls` INTEGER NOT NULL, `homepage` TEXT NOT NULL, `language` TEXT NOT NULL, `name` TEXT NOT NULL, `serveruuid` TEXT, `state` TEXT NOT NULL, `tags` TEXT NOT NULL, `url` TEXT NOT NULL, `urlResolved` TEXT NOT NULL, `isSaved` INTEGER NOT NULL, `timeStamp` INTEGER, PRIMARY KEY(`stationuuid`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '6b6deb8ad4c08e692be97cfe48abf61c')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `RadioEntity`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection):
          RoomOpenDelegate.ValidationResult {
        val _columnsRadioEntity: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsRadioEntity.put("stationuuid", TableInfo.Column("stationuuid", "TEXT", true, 1,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("bitrate", TableInfo.Column("bitrate", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("clickcount", TableInfo.Column("clickcount", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("clicktrend", TableInfo.Column("clicktrend", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("country", TableInfo.Column("country", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("countrycode", TableInfo.Column("countrycode", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("favicon", TableInfo.Column("favicon", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("geoLat", TableInfo.Column("geoLat", "REAL", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("geoLong", TableInfo.Column("geoLong", "REAL", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("hasExtendedInfo", TableInfo.Column("hasExtendedInfo", "INTEGER",
            true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("hls", TableInfo.Column("hls", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("homepage", TableInfo.Column("homepage", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("language", TableInfo.Column("language", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("name", TableInfo.Column("name", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("serveruuid", TableInfo.Column("serveruuid", "TEXT", false, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("state", TableInfo.Column("state", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("tags", TableInfo.Column("tags", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("url", TableInfo.Column("url", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("urlResolved", TableInfo.Column("urlResolved", "TEXT", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("isSaved", TableInfo.Column("isSaved", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsRadioEntity.put("timeStamp", TableInfo.Column("timeStamp", "INTEGER", false, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysRadioEntity: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesRadioEntity: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoRadioEntity: TableInfo = TableInfo("RadioEntity", _columnsRadioEntity,
            _foreignKeysRadioEntity, _indicesRadioEntity)
        val _existingRadioEntity: TableInfo = read(connection, "RadioEntity")
        if (!_infoRadioEntity.equals(_existingRadioEntity)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |RadioEntity(org.onedroid.radiowave.data.database.RadioEntity).
              | Expected:
              |""".trimMargin() + _infoRadioEntity + """
              |
              | Found:
              |""".trimMargin() + _existingRadioEntity)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "RadioEntity")
  }

  public override fun clearAllTables() {
    super.performClear(false, "RadioEntity")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(RadioWaveDao::class, RadioWaveDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override
      fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>):
      List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }
}

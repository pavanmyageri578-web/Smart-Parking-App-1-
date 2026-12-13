package com.smartpark.app.database;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ParkingSlotDao_Impl implements ParkingSlotDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ParkingSlotEntity> __insertionAdapterOfParkingSlotEntity;

  private final EntityInsertionAdapter<ParkingSlotEntity> __insertionAdapterOfParkingSlotEntity_1;

  private final EntityDeletionOrUpdateAdapter<ParkingSlotEntity> __updateAdapterOfParkingSlotEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSlotStatus;

  public ParkingSlotDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfParkingSlotEntity = new EntityInsertionAdapter<ParkingSlotEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `parking_slots` (`slotId`,`slotNumber`,`parkingType`,`status`,`hourlyRate`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ParkingSlotEntity entity) {
        if (entity.slotId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.slotId);
        }
        if (entity.slotNumber == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.slotNumber);
        }
        if (entity.parkingType == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.parkingType);
        }
        if (entity.status == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.status);
        }
        statement.bindDouble(5, entity.hourlyRate);
      }
    };
    this.__insertionAdapterOfParkingSlotEntity_1 = new EntityInsertionAdapter<ParkingSlotEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `parking_slots` (`slotId`,`slotNumber`,`parkingType`,`status`,`hourlyRate`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ParkingSlotEntity entity) {
        if (entity.slotId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.slotId);
        }
        if (entity.slotNumber == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.slotNumber);
        }
        if (entity.parkingType == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.parkingType);
        }
        if (entity.status == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.status);
        }
        statement.bindDouble(5, entity.hourlyRate);
      }
    };
    this.__updateAdapterOfParkingSlotEntity = new EntityDeletionOrUpdateAdapter<ParkingSlotEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `parking_slots` SET `slotId` = ?,`slotNumber` = ?,`parkingType` = ?,`status` = ?,`hourlyRate` = ? WHERE `slotId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ParkingSlotEntity entity) {
        if (entity.slotId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.slotId);
        }
        if (entity.slotNumber == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.slotNumber);
        }
        if (entity.parkingType == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.parkingType);
        }
        if (entity.status == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.status);
        }
        statement.bindDouble(5, entity.hourlyRate);
        if (entity.slotId == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.slotId);
        }
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM parking_slots WHERE slotId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateSlotStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE parking_slots SET status = ? WHERE slotId = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertAll(final List<ParkingSlotEntity> slots) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfParkingSlotEntity.insert(slots);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insert(final ParkingSlotEntity slot) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfParkingSlotEntity_1.insert(slot);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final ParkingSlotEntity slot) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfParkingSlotEntity.handle(slot);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int deleteById(final String slotId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
    int _argIndex = 1;
    if (slotId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, slotId);
    }
    try {
      __db.beginTransaction();
      try {
        final int _result = _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
        return _result;
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteById.release(_stmt);
    }
  }

  @Override
  public int updateSlotStatus(final String slotId, final String status) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSlotStatus.acquire();
    int _argIndex = 1;
    if (status == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, status);
    }
    _argIndex = 2;
    if (slotId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, slotId);
    }
    try {
      __db.beginTransaction();
      try {
        final int _result = _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
        return _result;
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfUpdateSlotStatus.release(_stmt);
    }
  }

  @Override
  public List<ParkingSlotEntity> getAllSlots() {
    final String _sql = "SELECT * FROM parking_slots ORDER BY slotNumber ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfSlotNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "slotNumber");
      final int _cursorIndexOfParkingType = CursorUtil.getColumnIndexOrThrow(_cursor, "parkingType");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
      final List<ParkingSlotEntity> _result = new ArrayList<ParkingSlotEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final ParkingSlotEntity _item;
        final String _tmpSlotId;
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _tmpSlotId = null;
        } else {
          _tmpSlotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        final String _tmpSlotNumber;
        if (_cursor.isNull(_cursorIndexOfSlotNumber)) {
          _tmpSlotNumber = null;
        } else {
          _tmpSlotNumber = _cursor.getString(_cursorIndexOfSlotNumber);
        }
        final String _tmpParkingType;
        if (_cursor.isNull(_cursorIndexOfParkingType)) {
          _tmpParkingType = null;
        } else {
          _tmpParkingType = _cursor.getString(_cursorIndexOfParkingType);
        }
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        final double _tmpHourlyRate;
        _tmpHourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
        _item = new ParkingSlotEntity(_tmpSlotId,_tmpSlotNumber,_tmpParkingType,_tmpStatus,_tmpHourlyRate);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<ParkingSlotEntity> getSlotsByStatus(final String status) {
    final String _sql = "SELECT * FROM parking_slots WHERE status = ? ORDER BY slotNumber ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (status == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, status);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfSlotNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "slotNumber");
      final int _cursorIndexOfParkingType = CursorUtil.getColumnIndexOrThrow(_cursor, "parkingType");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
      final List<ParkingSlotEntity> _result = new ArrayList<ParkingSlotEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final ParkingSlotEntity _item;
        final String _tmpSlotId;
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _tmpSlotId = null;
        } else {
          _tmpSlotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        final String _tmpSlotNumber;
        if (_cursor.isNull(_cursorIndexOfSlotNumber)) {
          _tmpSlotNumber = null;
        } else {
          _tmpSlotNumber = _cursor.getString(_cursorIndexOfSlotNumber);
        }
        final String _tmpParkingType;
        if (_cursor.isNull(_cursorIndexOfParkingType)) {
          _tmpParkingType = null;
        } else {
          _tmpParkingType = _cursor.getString(_cursorIndexOfParkingType);
        }
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        final double _tmpHourlyRate;
        _tmpHourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
        _item = new ParkingSlotEntity(_tmpSlotId,_tmpSlotNumber,_tmpParkingType,_tmpStatus,_tmpHourlyRate);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public ParkingSlotEntity getSlotById(final String slotId) {
    final String _sql = "SELECT * FROM parking_slots WHERE slotId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (slotId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, slotId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfSlotNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "slotNumber");
      final int _cursorIndexOfParkingType = CursorUtil.getColumnIndexOrThrow(_cursor, "parkingType");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
      final ParkingSlotEntity _result;
      if (_cursor.moveToFirst()) {
        final String _tmpSlotId;
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _tmpSlotId = null;
        } else {
          _tmpSlotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        final String _tmpSlotNumber;
        if (_cursor.isNull(_cursorIndexOfSlotNumber)) {
          _tmpSlotNumber = null;
        } else {
          _tmpSlotNumber = _cursor.getString(_cursorIndexOfSlotNumber);
        }
        final String _tmpParkingType;
        if (_cursor.isNull(_cursorIndexOfParkingType)) {
          _tmpParkingType = null;
        } else {
          _tmpParkingType = _cursor.getString(_cursorIndexOfParkingType);
        }
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        final double _tmpHourlyRate;
        _tmpHourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
        _result = new ParkingSlotEntity(_tmpSlotId,_tmpSlotNumber,_tmpParkingType,_tmpStatus,_tmpHourlyRate);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public ParkingSlotEntity getSlotByNumber(final String slotNumber) {
    final String _sql = "SELECT * FROM parking_slots WHERE UPPER(slotNumber) = UPPER(?) LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (slotNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, slotNumber);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfSlotNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "slotNumber");
      final int _cursorIndexOfParkingType = CursorUtil.getColumnIndexOrThrow(_cursor, "parkingType");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
      final ParkingSlotEntity _result;
      if (_cursor.moveToFirst()) {
        final String _tmpSlotId;
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _tmpSlotId = null;
        } else {
          _tmpSlotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        final String _tmpSlotNumber;
        if (_cursor.isNull(_cursorIndexOfSlotNumber)) {
          _tmpSlotNumber = null;
        } else {
          _tmpSlotNumber = _cursor.getString(_cursorIndexOfSlotNumber);
        }
        final String _tmpParkingType;
        if (_cursor.isNull(_cursorIndexOfParkingType)) {
          _tmpParkingType = null;
        } else {
          _tmpParkingType = _cursor.getString(_cursorIndexOfParkingType);
        }
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        final double _tmpHourlyRate;
        _tmpHourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
        _result = new ParkingSlotEntity(_tmpSlotId,_tmpSlotNumber,_tmpParkingType,_tmpStatus,_tmpHourlyRate);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int getTotalCount() {
    final String _sql = "SELECT COUNT(*) FROM parking_slots";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int getCountByStatus(final String status) {
    final String _sql = "SELECT COUNT(*) FROM parking_slots WHERE status = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (status == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, status);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

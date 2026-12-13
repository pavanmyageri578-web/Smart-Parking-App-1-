package com.smartpark.app.database;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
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
public final class VehicleDao_Impl implements VehicleDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<VehicleEntity> __insertionAdapterOfVehicleEntity;

  public VehicleDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVehicleEntity = new EntityInsertionAdapter<VehicleEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `vehicles` (`vehicleId`,`userId`,`registrationNumber`,`vehicleType`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final VehicleEntity entity) {
        if (entity.vehicleId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.vehicleId);
        }
        if (entity.userId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.userId);
        }
        if (entity.registrationNumber == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.registrationNumber);
        }
        if (entity.vehicleType == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.vehicleType);
        }
      }
    };
  }

  @Override
  public void insert(final VehicleEntity vehicle) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfVehicleEntity.insert(vehicle);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<VehicleEntity> getVehiclesByUser(final String userId) {
    final String _sql = "SELECT * FROM vehicles WHERE userId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfVehicleId = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleId");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfRegistrationNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "registrationNumber");
      final int _cursorIndexOfVehicleType = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleType");
      final List<VehicleEntity> _result = new ArrayList<VehicleEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final VehicleEntity _item;
        final String _tmpVehicleId;
        if (_cursor.isNull(_cursorIndexOfVehicleId)) {
          _tmpVehicleId = null;
        } else {
          _tmpVehicleId = _cursor.getString(_cursorIndexOfVehicleId);
        }
        final String _tmpUserId;
        if (_cursor.isNull(_cursorIndexOfUserId)) {
          _tmpUserId = null;
        } else {
          _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
        }
        final String _tmpRegistrationNumber;
        if (_cursor.isNull(_cursorIndexOfRegistrationNumber)) {
          _tmpRegistrationNumber = null;
        } else {
          _tmpRegistrationNumber = _cursor.getString(_cursorIndexOfRegistrationNumber);
        }
        final String _tmpVehicleType;
        if (_cursor.isNull(_cursorIndexOfVehicleType)) {
          _tmpVehicleType = null;
        } else {
          _tmpVehicleType = _cursor.getString(_cursorIndexOfVehicleType);
        }
        _item = new VehicleEntity(_tmpVehicleId,_tmpUserId,_tmpRegistrationNumber,_tmpVehicleType);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public VehicleEntity findByRegistrationNumber(final String regNo) {
    final String _sql = "SELECT * FROM vehicles WHERE registrationNumber = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (regNo == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, regNo);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfVehicleId = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleId");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfRegistrationNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "registrationNumber");
      final int _cursorIndexOfVehicleType = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleType");
      final VehicleEntity _result;
      if (_cursor.moveToFirst()) {
        final String _tmpVehicleId;
        if (_cursor.isNull(_cursorIndexOfVehicleId)) {
          _tmpVehicleId = null;
        } else {
          _tmpVehicleId = _cursor.getString(_cursorIndexOfVehicleId);
        }
        final String _tmpUserId;
        if (_cursor.isNull(_cursorIndexOfUserId)) {
          _tmpUserId = null;
        } else {
          _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
        }
        final String _tmpRegistrationNumber;
        if (_cursor.isNull(_cursorIndexOfRegistrationNumber)) {
          _tmpRegistrationNumber = null;
        } else {
          _tmpRegistrationNumber = _cursor.getString(_cursorIndexOfRegistrationNumber);
        }
        final String _tmpVehicleType;
        if (_cursor.isNull(_cursorIndexOfVehicleType)) {
          _tmpVehicleType = null;
        } else {
          _tmpVehicleType = _cursor.getString(_cursorIndexOfVehicleType);
        }
        _result = new VehicleEntity(_tmpVehicleId,_tmpUserId,_tmpRegistrationNumber,_tmpVehicleType);
      } else {
        _result = null;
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

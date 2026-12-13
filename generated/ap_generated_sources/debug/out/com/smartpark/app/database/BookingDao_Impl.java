package com.smartpark.app.database;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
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
public final class BookingDao_Impl implements BookingDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<BookingEntity> __insertionAdapterOfBookingEntity;

  private final EntityDeletionOrUpdateAdapter<BookingEntity> __updateAdapterOfBookingEntity;

  public BookingDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBookingEntity = new EntityInsertionAdapter<BookingEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `bookings` (`bookingId`,`userId`,`userName`,`slotId`,`slotNumber`,`vehicleNumber`,`vehicleType`,`bookingDate`,`startTimeMillis`,`endTimeMillis`,`expectedDurationHours`,`actualDurationHours`,`hourlyRate`,`estimatedAmount`,`finalAmount`,`paymentMethod`,`paymentStatus`,`paymentReference`,`bookingStatus`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final BookingEntity entity) {
        if (entity.bookingId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.bookingId);
        }
        if (entity.userId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.userId);
        }
        if (entity.userName == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.userName);
        }
        if (entity.slotId == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.slotId);
        }
        if (entity.slotNumber == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.slotNumber);
        }
        if (entity.vehicleNumber == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.vehicleNumber);
        }
        if (entity.vehicleType == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.vehicleType);
        }
        if (entity.bookingDate == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.bookingDate);
        }
        statement.bindLong(9, entity.startTimeMillis);
        statement.bindLong(10, entity.endTimeMillis);
        statement.bindLong(11, entity.expectedDurationHours);
        statement.bindLong(12, entity.actualDurationHours);
        statement.bindDouble(13, entity.hourlyRate);
        statement.bindDouble(14, entity.estimatedAmount);
        statement.bindDouble(15, entity.finalAmount);
        if (entity.paymentMethod == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.paymentMethod);
        }
        if (entity.paymentStatus == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.paymentStatus);
        }
        if (entity.paymentReference == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.paymentReference);
        }
        if (entity.bookingStatus == null) {
          statement.bindNull(19);
        } else {
          statement.bindString(19, entity.bookingStatus);
        }
      }
    };
    this.__updateAdapterOfBookingEntity = new EntityDeletionOrUpdateAdapter<BookingEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `bookings` SET `bookingId` = ?,`userId` = ?,`userName` = ?,`slotId` = ?,`slotNumber` = ?,`vehicleNumber` = ?,`vehicleType` = ?,`bookingDate` = ?,`startTimeMillis` = ?,`endTimeMillis` = ?,`expectedDurationHours` = ?,`actualDurationHours` = ?,`hourlyRate` = ?,`estimatedAmount` = ?,`finalAmount` = ?,`paymentMethod` = ?,`paymentStatus` = ?,`paymentReference` = ?,`bookingStatus` = ? WHERE `bookingId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final BookingEntity entity) {
        if (entity.bookingId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.bookingId);
        }
        if (entity.userId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.userId);
        }
        if (entity.userName == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.userName);
        }
        if (entity.slotId == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.slotId);
        }
        if (entity.slotNumber == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.slotNumber);
        }
        if (entity.vehicleNumber == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.vehicleNumber);
        }
        if (entity.vehicleType == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.vehicleType);
        }
        if (entity.bookingDate == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.bookingDate);
        }
        statement.bindLong(9, entity.startTimeMillis);
        statement.bindLong(10, entity.endTimeMillis);
        statement.bindLong(11, entity.expectedDurationHours);
        statement.bindLong(12, entity.actualDurationHours);
        statement.bindDouble(13, entity.hourlyRate);
        statement.bindDouble(14, entity.estimatedAmount);
        statement.bindDouble(15, entity.finalAmount);
        if (entity.paymentMethod == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.paymentMethod);
        }
        if (entity.paymentStatus == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.paymentStatus);
        }
        if (entity.paymentReference == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.paymentReference);
        }
        if (entity.bookingStatus == null) {
          statement.bindNull(19);
        } else {
          statement.bindString(19, entity.bookingStatus);
        }
        if (entity.bookingId == null) {
          statement.bindNull(20);
        } else {
          statement.bindString(20, entity.bookingId);
        }
      }
    };
  }

  @Override
  public void insert(final BookingEntity booking) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfBookingEntity.insert(booking);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final BookingEntity booking) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfBookingEntity.handle(booking);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public BookingEntity getBookingById(final String bookingId) {
    final String _sql = "SELECT * FROM bookings WHERE bookingId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (bookingId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, bookingId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfBookingId = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingId");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfUserName = CursorUtil.getColumnIndexOrThrow(_cursor, "userName");
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfSlotNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "slotNumber");
      final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
      final int _cursorIndexOfVehicleType = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleType");
      final int _cursorIndexOfBookingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingDate");
      final int _cursorIndexOfStartTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "startTimeMillis");
      final int _cursorIndexOfEndTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "endTimeMillis");
      final int _cursorIndexOfExpectedDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDurationHours");
      final int _cursorIndexOfActualDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "actualDurationHours");
      final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
      final int _cursorIndexOfEstimatedAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedAmount");
      final int _cursorIndexOfFinalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "finalAmount");
      final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
      final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
      final int _cursorIndexOfPaymentReference = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentReference");
      final int _cursorIndexOfBookingStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingStatus");
      final BookingEntity _result;
      if (_cursor.moveToFirst()) {
        final String _tmpBookingId;
        if (_cursor.isNull(_cursorIndexOfBookingId)) {
          _tmpBookingId = null;
        } else {
          _tmpBookingId = _cursor.getString(_cursorIndexOfBookingId);
        }
        _result = new BookingEntity(_tmpBookingId);
        if (_cursor.isNull(_cursorIndexOfUserId)) {
          _result.userId = null;
        } else {
          _result.userId = _cursor.getString(_cursorIndexOfUserId);
        }
        if (_cursor.isNull(_cursorIndexOfUserName)) {
          _result.userName = null;
        } else {
          _result.userName = _cursor.getString(_cursorIndexOfUserName);
        }
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _result.slotId = null;
        } else {
          _result.slotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        if (_cursor.isNull(_cursorIndexOfSlotNumber)) {
          _result.slotNumber = null;
        } else {
          _result.slotNumber = _cursor.getString(_cursorIndexOfSlotNumber);
        }
        if (_cursor.isNull(_cursorIndexOfVehicleNumber)) {
          _result.vehicleNumber = null;
        } else {
          _result.vehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
        }
        if (_cursor.isNull(_cursorIndexOfVehicleType)) {
          _result.vehicleType = null;
        } else {
          _result.vehicleType = _cursor.getString(_cursorIndexOfVehicleType);
        }
        if (_cursor.isNull(_cursorIndexOfBookingDate)) {
          _result.bookingDate = null;
        } else {
          _result.bookingDate = _cursor.getString(_cursorIndexOfBookingDate);
        }
        _result.startTimeMillis = _cursor.getLong(_cursorIndexOfStartTimeMillis);
        _result.endTimeMillis = _cursor.getLong(_cursorIndexOfEndTimeMillis);
        _result.expectedDurationHours = _cursor.getInt(_cursorIndexOfExpectedDurationHours);
        _result.actualDurationHours = _cursor.getInt(_cursorIndexOfActualDurationHours);
        _result.hourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
        _result.estimatedAmount = _cursor.getDouble(_cursorIndexOfEstimatedAmount);
        _result.finalAmount = _cursor.getDouble(_cursorIndexOfFinalAmount);
        if (_cursor.isNull(_cursorIndexOfPaymentMethod)) {
          _result.paymentMethod = null;
        } else {
          _result.paymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
        }
        if (_cursor.isNull(_cursorIndexOfPaymentStatus)) {
          _result.paymentStatus = null;
        } else {
          _result.paymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
        }
        if (_cursor.isNull(_cursorIndexOfPaymentReference)) {
          _result.paymentReference = null;
        } else {
          _result.paymentReference = _cursor.getString(_cursorIndexOfPaymentReference);
        }
        if (_cursor.isNull(_cursorIndexOfBookingStatus)) {
          _result.bookingStatus = null;
        } else {
          _result.bookingStatus = _cursor.getString(_cursorIndexOfBookingStatus);
        }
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
  public List<BookingEntity> getActiveBookingsByUser(final String userId) {
    final String _sql = "SELECT * FROM bookings WHERE userId = ? AND bookingStatus IN ('ACTIVE', 'RESERVED') ORDER BY startTimeMillis DESC";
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
      final int _cursorIndexOfBookingId = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingId");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfUserName = CursorUtil.getColumnIndexOrThrow(_cursor, "userName");
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfSlotNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "slotNumber");
      final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
      final int _cursorIndexOfVehicleType = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleType");
      final int _cursorIndexOfBookingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingDate");
      final int _cursorIndexOfStartTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "startTimeMillis");
      final int _cursorIndexOfEndTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "endTimeMillis");
      final int _cursorIndexOfExpectedDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDurationHours");
      final int _cursorIndexOfActualDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "actualDurationHours");
      final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
      final int _cursorIndexOfEstimatedAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedAmount");
      final int _cursorIndexOfFinalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "finalAmount");
      final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
      final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
      final int _cursorIndexOfPaymentReference = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentReference");
      final int _cursorIndexOfBookingStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingStatus");
      final List<BookingEntity> _result = new ArrayList<BookingEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final BookingEntity _item;
        final String _tmpBookingId;
        if (_cursor.isNull(_cursorIndexOfBookingId)) {
          _tmpBookingId = null;
        } else {
          _tmpBookingId = _cursor.getString(_cursorIndexOfBookingId);
        }
        _item = new BookingEntity(_tmpBookingId);
        if (_cursor.isNull(_cursorIndexOfUserId)) {
          _item.userId = null;
        } else {
          _item.userId = _cursor.getString(_cursorIndexOfUserId);
        }
        if (_cursor.isNull(_cursorIndexOfUserName)) {
          _item.userName = null;
        } else {
          _item.userName = _cursor.getString(_cursorIndexOfUserName);
        }
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _item.slotId = null;
        } else {
          _item.slotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        if (_cursor.isNull(_cursorIndexOfSlotNumber)) {
          _item.slotNumber = null;
        } else {
          _item.slotNumber = _cursor.getString(_cursorIndexOfSlotNumber);
        }
        if (_cursor.isNull(_cursorIndexOfVehicleNumber)) {
          _item.vehicleNumber = null;
        } else {
          _item.vehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
        }
        if (_cursor.isNull(_cursorIndexOfVehicleType)) {
          _item.vehicleType = null;
        } else {
          _item.vehicleType = _cursor.getString(_cursorIndexOfVehicleType);
        }
        if (_cursor.isNull(_cursorIndexOfBookingDate)) {
          _item.bookingDate = null;
        } else {
          _item.bookingDate = _cursor.getString(_cursorIndexOfBookingDate);
        }
        _item.startTimeMillis = _cursor.getLong(_cursorIndexOfStartTimeMillis);
        _item.endTimeMillis = _cursor.getLong(_cursorIndexOfEndTimeMillis);
        _item.expectedDurationHours = _cursor.getInt(_cursorIndexOfExpectedDurationHours);
        _item.actualDurationHours = _cursor.getInt(_cursorIndexOfActualDurationHours);
        _item.hourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
        _item.estimatedAmount = _cursor.getDouble(_cursorIndexOfEstimatedAmount);
        _item.finalAmount = _cursor.getDouble(_cursorIndexOfFinalAmount);
        if (_cursor.isNull(_cursorIndexOfPaymentMethod)) {
          _item.paymentMethod = null;
        } else {
          _item.paymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
        }
        if (_cursor.isNull(_cursorIndexOfPaymentStatus)) {
          _item.paymentStatus = null;
        } else {
          _item.paymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
        }
        if (_cursor.isNull(_cursorIndexOfPaymentReference)) {
          _item.paymentReference = null;
        } else {
          _item.paymentReference = _cursor.getString(_cursorIndexOfPaymentReference);
        }
        if (_cursor.isNull(_cursorIndexOfBookingStatus)) {
          _item.bookingStatus = null;
        } else {
          _item.bookingStatus = _cursor.getString(_cursorIndexOfBookingStatus);
        }
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<BookingEntity> getHistoryBookingsByUser(final String userId) {
    final String _sql = "SELECT * FROM bookings WHERE userId = ? AND bookingStatus IN ('COMPLETED', 'CANCELLED') ORDER BY startTimeMillis DESC";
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
      final int _cursorIndexOfBookingId = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingId");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfUserName = CursorUtil.getColumnIndexOrThrow(_cursor, "userName");
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfSlotNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "slotNumber");
      final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
      final int _cursorIndexOfVehicleType = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleType");
      final int _cursorIndexOfBookingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingDate");
      final int _cursorIndexOfStartTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "startTimeMillis");
      final int _cursorIndexOfEndTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "endTimeMillis");
      final int _cursorIndexOfExpectedDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDurationHours");
      final int _cursorIndexOfActualDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "actualDurationHours");
      final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
      final int _cursorIndexOfEstimatedAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedAmount");
      final int _cursorIndexOfFinalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "finalAmount");
      final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
      final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
      final int _cursorIndexOfPaymentReference = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentReference");
      final int _cursorIndexOfBookingStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingStatus");
      final List<BookingEntity> _result = new ArrayList<BookingEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final BookingEntity _item;
        final String _tmpBookingId;
        if (_cursor.isNull(_cursorIndexOfBookingId)) {
          _tmpBookingId = null;
        } else {
          _tmpBookingId = _cursor.getString(_cursorIndexOfBookingId);
        }
        _item = new BookingEntity(_tmpBookingId);
        if (_cursor.isNull(_cursorIndexOfUserId)) {
          _item.userId = null;
        } else {
          _item.userId = _cursor.getString(_cursorIndexOfUserId);
        }
        if (_cursor.isNull(_cursorIndexOfUserName)) {
          _item.userName = null;
        } else {
          _item.userName = _cursor.getString(_cursorIndexOfUserName);
        }
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _item.slotId = null;
        } else {
          _item.slotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        if (_cursor.isNull(_cursorIndexOfSlotNumber)) {
          _item.slotNumber = null;
        } else {
          _item.slotNumber = _cursor.getString(_cursorIndexOfSlotNumber);
        }
        if (_cursor.isNull(_cursorIndexOfVehicleNumber)) {
          _item.vehicleNumber = null;
        } else {
          _item.vehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
        }
        if (_cursor.isNull(_cursorIndexOfVehicleType)) {
          _item.vehicleType = null;
        } else {
          _item.vehicleType = _cursor.getString(_cursorIndexOfVehicleType);
        }
        if (_cursor.isNull(_cursorIndexOfBookingDate)) {
          _item.bookingDate = null;
        } else {
          _item.bookingDate = _cursor.getString(_cursorIndexOfBookingDate);
        }
        _item.startTimeMillis = _cursor.getLong(_cursorIndexOfStartTimeMillis);
        _item.endTimeMillis = _cursor.getLong(_cursorIndexOfEndTimeMillis);
        _item.expectedDurationHours = _cursor.getInt(_cursorIndexOfExpectedDurationHours);
        _item.actualDurationHours = _cursor.getInt(_cursorIndexOfActualDurationHours);
        _item.hourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
        _item.estimatedAmount = _cursor.getDouble(_cursorIndexOfEstimatedAmount);
        _item.finalAmount = _cursor.getDouble(_cursorIndexOfFinalAmount);
        if (_cursor.isNull(_cursorIndexOfPaymentMethod)) {
          _item.paymentMethod = null;
        } else {
          _item.paymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
        }
        if (_cursor.isNull(_cursorIndexOfPaymentStatus)) {
          _item.paymentStatus = null;
        } else {
          _item.paymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
        }
        if (_cursor.isNull(_cursorIndexOfPaymentReference)) {
          _item.paymentReference = null;
        } else {
          _item.paymentReference = _cursor.getString(_cursorIndexOfPaymentReference);
        }
        if (_cursor.isNull(_cursorIndexOfBookingStatus)) {
          _item.bookingStatus = null;
        } else {
          _item.bookingStatus = _cursor.getString(_cursorIndexOfBookingStatus);
        }
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<BookingEntity> getAllBookingsByUser(final String userId) {
    final String _sql = "SELECT * FROM bookings WHERE userId = ? ORDER BY startTimeMillis DESC";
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
      final int _cursorIndexOfBookingId = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingId");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfUserName = CursorUtil.getColumnIndexOrThrow(_cursor, "userName");
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfSlotNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "slotNumber");
      final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
      final int _cursorIndexOfVehicleType = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleType");
      final int _cursorIndexOfBookingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingDate");
      final int _cursorIndexOfStartTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "startTimeMillis");
      final int _cursorIndexOfEndTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "endTimeMillis");
      final int _cursorIndexOfExpectedDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDurationHours");
      final int _cursorIndexOfActualDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "actualDurationHours");
      final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
      final int _cursorIndexOfEstimatedAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedAmount");
      final int _cursorIndexOfFinalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "finalAmount");
      final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
      final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
      final int _cursorIndexOfPaymentReference = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentReference");
      final int _cursorIndexOfBookingStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingStatus");
      final List<BookingEntity> _result = new ArrayList<BookingEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final BookingEntity _item;
        final String _tmpBookingId;
        if (_cursor.isNull(_cursorIndexOfBookingId)) {
          _tmpBookingId = null;
        } else {
          _tmpBookingId = _cursor.getString(_cursorIndexOfBookingId);
        }
        _item = new BookingEntity(_tmpBookingId);
        if (_cursor.isNull(_cursorIndexOfUserId)) {
          _item.userId = null;
        } else {
          _item.userId = _cursor.getString(_cursorIndexOfUserId);
        }
        if (_cursor.isNull(_cursorIndexOfUserName)) {
          _item.userName = null;
        } else {
          _item.userName = _cursor.getString(_cursorIndexOfUserName);
        }
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _item.slotId = null;
        } else {
          _item.slotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        if (_cursor.isNull(_cursorIndexOfSlotNumber)) {
          _item.slotNumber = null;
        } else {
          _item.slotNumber = _cursor.getString(_cursorIndexOfSlotNumber);
        }
        if (_cursor.isNull(_cursorIndexOfVehicleNumber)) {
          _item.vehicleNumber = null;
        } else {
          _item.vehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
        }
        if (_cursor.isNull(_cursorIndexOfVehicleType)) {
          _item.vehicleType = null;
        } else {
          _item.vehicleType = _cursor.getString(_cursorIndexOfVehicleType);
        }
        if (_cursor.isNull(_cursorIndexOfBookingDate)) {
          _item.bookingDate = null;
        } else {
          _item.bookingDate = _cursor.getString(_cursorIndexOfBookingDate);
        }
        _item.startTimeMillis = _cursor.getLong(_cursorIndexOfStartTimeMillis);
        _item.endTimeMillis = _cursor.getLong(_cursorIndexOfEndTimeMillis);
        _item.expectedDurationHours = _cursor.getInt(_cursorIndexOfExpectedDurationHours);
        _item.actualDurationHours = _cursor.getInt(_cursorIndexOfActualDurationHours);
        _item.hourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
        _item.estimatedAmount = _cursor.getDouble(_cursorIndexOfEstimatedAmount);
        _item.finalAmount = _cursor.getDouble(_cursorIndexOfFinalAmount);
        if (_cursor.isNull(_cursorIndexOfPaymentMethod)) {
          _item.paymentMethod = null;
        } else {
          _item.paymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
        }
        if (_cursor.isNull(_cursorIndexOfPaymentStatus)) {
          _item.paymentStatus = null;
        } else {
          _item.paymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
        }
        if (_cursor.isNull(_cursorIndexOfPaymentReference)) {
          _item.paymentReference = null;
        } else {
          _item.paymentReference = _cursor.getString(_cursorIndexOfPaymentReference);
        }
        if (_cursor.isNull(_cursorIndexOfBookingStatus)) {
          _item.bookingStatus = null;
        } else {
          _item.bookingStatus = _cursor.getString(_cursorIndexOfBookingStatus);
        }
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<BookingEntity> getAllBookings() {
    final String _sql = "SELECT * FROM bookings ORDER BY startTimeMillis DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfBookingId = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingId");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfUserName = CursorUtil.getColumnIndexOrThrow(_cursor, "userName");
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfSlotNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "slotNumber");
      final int _cursorIndexOfVehicleNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleNumber");
      final int _cursorIndexOfVehicleType = CursorUtil.getColumnIndexOrThrow(_cursor, "vehicleType");
      final int _cursorIndexOfBookingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingDate");
      final int _cursorIndexOfStartTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "startTimeMillis");
      final int _cursorIndexOfEndTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "endTimeMillis");
      final int _cursorIndexOfExpectedDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDurationHours");
      final int _cursorIndexOfActualDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "actualDurationHours");
      final int _cursorIndexOfHourlyRate = CursorUtil.getColumnIndexOrThrow(_cursor, "hourlyRate");
      final int _cursorIndexOfEstimatedAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedAmount");
      final int _cursorIndexOfFinalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "finalAmount");
      final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
      final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
      final int _cursorIndexOfPaymentReference = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentReference");
      final int _cursorIndexOfBookingStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingStatus");
      final List<BookingEntity> _result = new ArrayList<BookingEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final BookingEntity _item;
        final String _tmpBookingId;
        if (_cursor.isNull(_cursorIndexOfBookingId)) {
          _tmpBookingId = null;
        } else {
          _tmpBookingId = _cursor.getString(_cursorIndexOfBookingId);
        }
        _item = new BookingEntity(_tmpBookingId);
        if (_cursor.isNull(_cursorIndexOfUserId)) {
          _item.userId = null;
        } else {
          _item.userId = _cursor.getString(_cursorIndexOfUserId);
        }
        if (_cursor.isNull(_cursorIndexOfUserName)) {
          _item.userName = null;
        } else {
          _item.userName = _cursor.getString(_cursorIndexOfUserName);
        }
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _item.slotId = null;
        } else {
          _item.slotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        if (_cursor.isNull(_cursorIndexOfSlotNumber)) {
          _item.slotNumber = null;
        } else {
          _item.slotNumber = _cursor.getString(_cursorIndexOfSlotNumber);
        }
        if (_cursor.isNull(_cursorIndexOfVehicleNumber)) {
          _item.vehicleNumber = null;
        } else {
          _item.vehicleNumber = _cursor.getString(_cursorIndexOfVehicleNumber);
        }
        if (_cursor.isNull(_cursorIndexOfVehicleType)) {
          _item.vehicleType = null;
        } else {
          _item.vehicleType = _cursor.getString(_cursorIndexOfVehicleType);
        }
        if (_cursor.isNull(_cursorIndexOfBookingDate)) {
          _item.bookingDate = null;
        } else {
          _item.bookingDate = _cursor.getString(_cursorIndexOfBookingDate);
        }
        _item.startTimeMillis = _cursor.getLong(_cursorIndexOfStartTimeMillis);
        _item.endTimeMillis = _cursor.getLong(_cursorIndexOfEndTimeMillis);
        _item.expectedDurationHours = _cursor.getInt(_cursorIndexOfExpectedDurationHours);
        _item.actualDurationHours = _cursor.getInt(_cursorIndexOfActualDurationHours);
        _item.hourlyRate = _cursor.getDouble(_cursorIndexOfHourlyRate);
        _item.estimatedAmount = _cursor.getDouble(_cursorIndexOfEstimatedAmount);
        _item.finalAmount = _cursor.getDouble(_cursorIndexOfFinalAmount);
        if (_cursor.isNull(_cursorIndexOfPaymentMethod)) {
          _item.paymentMethod = null;
        } else {
          _item.paymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
        }
        if (_cursor.isNull(_cursorIndexOfPaymentStatus)) {
          _item.paymentStatus = null;
        } else {
          _item.paymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
        }
        if (_cursor.isNull(_cursorIndexOfPaymentReference)) {
          _item.paymentReference = null;
        } else {
          _item.paymentReference = _cursor.getString(_cursorIndexOfPaymentReference);
        }
        if (_cursor.isNull(_cursorIndexOfBookingStatus)) {
          _item.bookingStatus = null;
        } else {
          _item.bookingStatus = _cursor.getString(_cursorIndexOfBookingStatus);
        }
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int getTotalBookingCount() {
    final String _sql = "SELECT COUNT(*) FROM bookings";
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

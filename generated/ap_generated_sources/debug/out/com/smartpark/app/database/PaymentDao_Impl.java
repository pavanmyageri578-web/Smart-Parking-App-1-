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
public final class PaymentDao_Impl implements PaymentDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PaymentEntity> __insertionAdapterOfPaymentEntity;

  public PaymentDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPaymentEntity = new EntityInsertionAdapter<PaymentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `payments` (`paymentId`,`bookingId`,`amount`,`paymentMethod`,`paymentDate`,`status`,`transactionReference`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final PaymentEntity entity) {
        if (entity.paymentId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.paymentId);
        }
        if (entity.bookingId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.bookingId);
        }
        statement.bindDouble(3, entity.amount);
        if (entity.paymentMethod == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.paymentMethod);
        }
        if (entity.paymentDate == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.paymentDate);
        }
        if (entity.status == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.status);
        }
        if (entity.transactionReference == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.transactionReference);
        }
      }
    };
  }

  @Override
  public void insert(final PaymentEntity payment) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfPaymentEntity.insert(payment);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public PaymentEntity getPaymentByBookingId(final String bookingId) {
    final String _sql = "SELECT * FROM payments WHERE bookingId = ? LIMIT 1";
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
      final int _cursorIndexOfPaymentId = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentId");
      final int _cursorIndexOfBookingId = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingId");
      final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
      final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
      final int _cursorIndexOfPaymentDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentDate");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfTransactionReference = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionReference");
      final PaymentEntity _result;
      if (_cursor.moveToFirst()) {
        final String _tmpPaymentId;
        if (_cursor.isNull(_cursorIndexOfPaymentId)) {
          _tmpPaymentId = null;
        } else {
          _tmpPaymentId = _cursor.getString(_cursorIndexOfPaymentId);
        }
        final String _tmpBookingId;
        if (_cursor.isNull(_cursorIndexOfBookingId)) {
          _tmpBookingId = null;
        } else {
          _tmpBookingId = _cursor.getString(_cursorIndexOfBookingId);
        }
        final double _tmpAmount;
        _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
        final String _tmpPaymentMethod;
        if (_cursor.isNull(_cursorIndexOfPaymentMethod)) {
          _tmpPaymentMethod = null;
        } else {
          _tmpPaymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
        }
        final String _tmpPaymentDate;
        if (_cursor.isNull(_cursorIndexOfPaymentDate)) {
          _tmpPaymentDate = null;
        } else {
          _tmpPaymentDate = _cursor.getString(_cursorIndexOfPaymentDate);
        }
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        final String _tmpTransactionReference;
        if (_cursor.isNull(_cursorIndexOfTransactionReference)) {
          _tmpTransactionReference = null;
        } else {
          _tmpTransactionReference = _cursor.getString(_cursorIndexOfTransactionReference);
        }
        _result = new PaymentEntity(_tmpPaymentId,_tmpBookingId,_tmpAmount,_tmpPaymentMethod,_tmpPaymentDate,_tmpStatus,_tmpTransactionReference);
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
  public List<PaymentEntity> getAllPayments() {
    final String _sql = "SELECT * FROM payments ORDER BY paymentDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfPaymentId = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentId");
      final int _cursorIndexOfBookingId = CursorUtil.getColumnIndexOrThrow(_cursor, "bookingId");
      final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
      final int _cursorIndexOfPaymentMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentMethod");
      final int _cursorIndexOfPaymentDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentDate");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfTransactionReference = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionReference");
      final List<PaymentEntity> _result = new ArrayList<PaymentEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final PaymentEntity _item;
        final String _tmpPaymentId;
        if (_cursor.isNull(_cursorIndexOfPaymentId)) {
          _tmpPaymentId = null;
        } else {
          _tmpPaymentId = _cursor.getString(_cursorIndexOfPaymentId);
        }
        final String _tmpBookingId;
        if (_cursor.isNull(_cursorIndexOfBookingId)) {
          _tmpBookingId = null;
        } else {
          _tmpBookingId = _cursor.getString(_cursorIndexOfBookingId);
        }
        final double _tmpAmount;
        _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
        final String _tmpPaymentMethod;
        if (_cursor.isNull(_cursorIndexOfPaymentMethod)) {
          _tmpPaymentMethod = null;
        } else {
          _tmpPaymentMethod = _cursor.getString(_cursorIndexOfPaymentMethod);
        }
        final String _tmpPaymentDate;
        if (_cursor.isNull(_cursorIndexOfPaymentDate)) {
          _tmpPaymentDate = null;
        } else {
          _tmpPaymentDate = _cursor.getString(_cursorIndexOfPaymentDate);
        }
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        final String _tmpTransactionReference;
        if (_cursor.isNull(_cursorIndexOfTransactionReference)) {
          _tmpTransactionReference = null;
        } else {
          _tmpTransactionReference = _cursor.getString(_cursorIndexOfTransactionReference);
        }
        _item = new PaymentEntity(_tmpPaymentId,_tmpBookingId,_tmpAmount,_tmpPaymentMethod,_tmpPaymentDate,_tmpStatus,_tmpTransactionReference);
        _result.add(_item);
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

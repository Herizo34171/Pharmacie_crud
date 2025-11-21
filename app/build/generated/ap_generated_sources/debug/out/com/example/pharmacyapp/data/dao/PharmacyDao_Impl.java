package com.example.pharmacyapp.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.collection.LongSparseArray;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.pharmacyapp.data.model.Medicine;
import com.example.pharmacyapp.data.model.Pharmacy;
import com.example.pharmacyapp.data.model.PharmacyWithMedicines;
import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PharmacyDao_Impl implements PharmacyDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Pharmacy> __insertionAdapterOfPharmacy;

  private final EntityDeletionOrUpdateAdapter<Pharmacy> __deletionAdapterOfPharmacy;

  private final EntityDeletionOrUpdateAdapter<Pharmacy> __updateAdapterOfPharmacy;

  public PharmacyDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPharmacy = new EntityInsertionAdapter<Pharmacy>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `pharmacies` (`id`,`name`,`address`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Pharmacy entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.address == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.address);
        }
      }
    };
    this.__deletionAdapterOfPharmacy = new EntityDeletionOrUpdateAdapter<Pharmacy>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `pharmacies` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Pharmacy entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfPharmacy = new EntityDeletionOrUpdateAdapter<Pharmacy>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `pharmacies` SET `id` = ?,`name` = ?,`address` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Pharmacy entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.address == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.address);
        }
        statement.bindLong(4, entity.id);
      }
    };
  }

  @Override
  public long insert(final Pharmacy pharmacy) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfPharmacy.insertAndReturnId(pharmacy);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int delete(final Pharmacy pharmacy) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total += __deletionAdapterOfPharmacy.handle(pharmacy);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int update(final Pharmacy pharmacy) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total += __updateAdapterOfPharmacy.handle(pharmacy);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<Pharmacy> getAll() {
    final String _sql = "SELECT * FROM pharmacies ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
      final List<Pharmacy> _result = new ArrayList<Pharmacy>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Pharmacy _item;
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        final String _tmpAddress;
        if (_cursor.isNull(_cursorIndexOfAddress)) {
          _tmpAddress = null;
        } else {
          _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
        }
        _item = new Pharmacy(_tmpName,_tmpAddress);
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Pharmacy getById(final int id) {
    final String _sql = "SELECT * FROM pharmacies WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
      final Pharmacy _result;
      if (_cursor.moveToFirst()) {
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        final String _tmpAddress;
        if (_cursor.isNull(_cursorIndexOfAddress)) {
          _tmpAddress = null;
        } else {
          _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
        }
        _result = new Pharmacy(_tmpName,_tmpAddress);
        _result.id = _cursor.getInt(_cursorIndexOfId);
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
  public PharmacyWithMedicines getWithMedicines(final int id) {
    final String _sql = "SELECT * FROM pharmacies WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
      try {
        final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
        final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
        final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
        final LongSparseArray<ArrayList<Medicine>> _collectionMedicines = new LongSparseArray<ArrayList<Medicine>>();
        while (_cursor.moveToNext()) {
          final Long _tmpKey;
          if (_cursor.isNull(_cursorIndexOfId)) {
            _tmpKey = null;
          } else {
            _tmpKey = _cursor.getLong(_cursorIndexOfId);
          }
          if (_tmpKey != null) {
            if (!_collectionMedicines.containsKey(_tmpKey)) {
              _collectionMedicines.put(_tmpKey, new ArrayList<Medicine>());
            }
          }
        }
        _cursor.moveToPosition(-1);
        __fetchRelationshipmedicinesAscomExamplePharmacyappDataModelMedicine(_collectionMedicines);
        final PharmacyWithMedicines _result;
        if (_cursor.moveToFirst()) {
          final Pharmacy _tmpPharmacy;
          if (!(_cursor.isNull(_cursorIndexOfId) && _cursor.isNull(_cursorIndexOfName) && _cursor.isNull(_cursorIndexOfAddress))) {
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            _tmpPharmacy = new Pharmacy(_tmpName,_tmpAddress);
            _tmpPharmacy.id = _cursor.getInt(_cursorIndexOfId);
          } else {
            _tmpPharmacy = null;
          }
          final ArrayList<Medicine> _tmpMedicinesCollection;
          final Long _tmpKey_1;
          if (_cursor.isNull(_cursorIndexOfId)) {
            _tmpKey_1 = null;
          } else {
            _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
          }
          if (_tmpKey_1 != null) {
            _tmpMedicinesCollection = _collectionMedicines.get(_tmpKey_1);
          } else {
            _tmpMedicinesCollection = new ArrayList<Medicine>();
          }
          _result = new PharmacyWithMedicines();
          _result.pharmacy = _tmpPharmacy;
          _result.medicines = _tmpMedicinesCollection;
        } else {
          _result = null;
        }
        __db.setTransactionSuccessful();
        return _result;
      } finally {
        _cursor.close();
        _statement.release();
      }
    } finally {
      __db.endTransaction();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private void __fetchRelationshipmedicinesAscomExamplePharmacyappDataModelMedicine(
      @NonNull final LongSparseArray<ArrayList<Medicine>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshipmedicinesAscomExamplePharmacyappDataModelMedicine(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`pharmacyId`,`name`,`stock` FROM `medicines` WHERE `pharmacyId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "pharmacyId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfPharmacyId = 1;
      final int _cursorIndexOfName = 2;
      final int _cursorIndexOfStock = 3;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<Medicine> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final Medicine _item_1;
          final int _tmpPharmacyId;
          _tmpPharmacyId = _cursor.getInt(_cursorIndexOfPharmacyId);
          final String _tmpName;
          if (_cursor.isNull(_cursorIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _cursor.getString(_cursorIndexOfName);
          }
          final int _tmpStock;
          _tmpStock = _cursor.getInt(_cursorIndexOfStock);
          _item_1 = new Medicine(_tmpPharmacyId,_tmpName,_tmpStock);
          _item_1.id = _cursor.getInt(_cursorIndexOfId);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}

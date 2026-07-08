package mx.utng.smarthealthmonitor.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import mx.utng.smarthealthmonitor.data.model.LecturaFC;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class LecturaFCDao_Impl implements LecturaFCDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LecturaFC> __insertionAdapterOfLecturaFC;

  public LecturaFCDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLecturaFC = new EntityInsertionAdapter<LecturaFC>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `lecturas_fc` (`id`,`valorBpm`,`hora`,`esNormal`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LecturaFC entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getValorBpm());
        statement.bindString(3, entity.getHora());
        final int _tmp = entity.getEsNormal() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindLong(5, entity.getTimestamp());
      }
    };
  }

  @Override
  public Object insertar(final LecturaFC lectura, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfLecturaFC.insertAndReturnId(lectura);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<LecturaFC>> obtenerHistorial() {
    final String _sql = "SELECT * FROM lecturas_fc ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"lecturas_fc"}, new Callable<List<LecturaFC>>() {
      @Override
      @NonNull
      public List<LecturaFC> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfValorBpm = CursorUtil.getColumnIndexOrThrow(_cursor, "valorBpm");
          final int _cursorIndexOfHora = CursorUtil.getColumnIndexOrThrow(_cursor, "hora");
          final int _cursorIndexOfEsNormal = CursorUtil.getColumnIndexOrThrow(_cursor, "esNormal");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<LecturaFC> _result = new ArrayList<LecturaFC>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LecturaFC _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpValorBpm;
            _tmpValorBpm = _cursor.getInt(_cursorIndexOfValorBpm);
            final String _tmpHora;
            _tmpHora = _cursor.getString(_cursorIndexOfHora);
            final boolean _tmpEsNormal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEsNormal);
            _tmpEsNormal = _tmp != 0;
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new LecturaFC(_tmpId,_tmpValorBpm,_tmpHora,_tmpEsNormal,_tmpTimestamp);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object obtenerPorId(final int id, final Continuation<? super LecturaFC> $completion) {
    final String _sql = "SELECT * FROM lecturas_fc WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<LecturaFC>() {
      @Override
      @Nullable
      public LecturaFC call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfValorBpm = CursorUtil.getColumnIndexOrThrow(_cursor, "valorBpm");
          final int _cursorIndexOfHora = CursorUtil.getColumnIndexOrThrow(_cursor, "hora");
          final int _cursorIndexOfEsNormal = CursorUtil.getColumnIndexOrThrow(_cursor, "esNormal");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final LecturaFC _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpValorBpm;
            _tmpValorBpm = _cursor.getInt(_cursorIndexOfValorBpm);
            final String _tmpHora;
            _tmpHora = _cursor.getString(_cursorIndexOfHora);
            final boolean _tmpEsNormal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEsNormal);
            _tmpEsNormal = _tmp != 0;
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _result = new LecturaFC(_tmpId,_tmpValorBpm,_tmpHora,_tmpEsNormal,_tmpTimestamp);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object obtenerUltimos5(final Continuation<? super List<LecturaFC>> $completion) {
    final String _sql = "SELECT * FROM lecturas_fc ORDER BY timestamp DESC LIMIT 5";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<LecturaFC>>() {
      @Override
      @NonNull
      public List<LecturaFC> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfValorBpm = CursorUtil.getColumnIndexOrThrow(_cursor, "valorBpm");
          final int _cursorIndexOfHora = CursorUtil.getColumnIndexOrThrow(_cursor, "hora");
          final int _cursorIndexOfEsNormal = CursorUtil.getColumnIndexOrThrow(_cursor, "esNormal");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<LecturaFC> _result = new ArrayList<LecturaFC>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LecturaFC _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpValorBpm;
            _tmpValorBpm = _cursor.getInt(_cursorIndexOfValorBpm);
            final String _tmpHora;
            _tmpHora = _cursor.getString(_cursorIndexOfHora);
            final boolean _tmpEsNormal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEsNormal);
            _tmpEsNormal = _tmp != 0;
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new LecturaFC(_tmpId,_tmpValorBpm,_tmpHora,_tmpEsNormal,_tmpTimestamp);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

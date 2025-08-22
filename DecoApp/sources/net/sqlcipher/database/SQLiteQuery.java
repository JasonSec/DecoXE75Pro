package net.sqlcipher.database;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteMisuseException;
import android.os.SystemClock;
import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import net.sqlcipher.CursorWindow;

public class SQLiteQuery extends SQLiteProgram {
    private static final String TAG = "Cursor";
    private String[] mBindArgs;
    private Object[] mObjectBindArgs;
    private int mOffsetIndex;

    SQLiteQuery(SQLiteDatabase sQLiteDatabase, String str, int i10, Object[] objArr) {
        super(sQLiteDatabase, str);
        this.mOffsetIndex = i10;
        this.mObjectBindArgs = objArr;
        this.mBindArgs = new String[(objArr != null ? objArr.length : 0)];
    }

    SQLiteQuery(SQLiteDatabase sQLiteDatabase, String str, int i10, String[] strArr) {
        super(sQLiteDatabase, str);
        this.mOffsetIndex = i10;
        this.mBindArgs = strArr;
    }

    private final native int native_column_count();

    private final native String native_column_name(int i10);

    private final native int native_fill_window(CursorWindow cursorWindow, int i10, int i11, int i12, int i13, int i14);

    public void bindArguments(Object[] objArr) {
        int i10;
        long j10;
        Long valueOf;
        int i11;
        Double valueOf2;
        if (objArr != null && objArr.length > 0) {
            for (int i12 = 0; i12 < objArr.length; i12++) {
                Double d10 = objArr[i12];
                if (d10 == null) {
                    bindNull(i12 + 1);
                } else {
                    if (d10 instanceof Double) {
                        i11 = i12 + 1;
                        valueOf2 = d10;
                    } else if (d10 instanceof Float) {
                        i11 = i12 + 1;
                        valueOf2 = Double.valueOf((double) d10.floatValue());
                    } else {
                        if (d10 instanceof Long) {
                            i10 = i12 + 1;
                            valueOf = (Long) d10;
                        } else if (d10 instanceof Integer) {
                            i10 = i12 + 1;
                            valueOf = Long.valueOf((long) d10.intValue());
                        } else if (d10 instanceof Boolean) {
                            i10 = i12 + 1;
                            j10 = ((Boolean) d10).booleanValue() ? 1 : 0;
                            bindLong(i10, j10);
                        } else if (d10 instanceof byte[]) {
                            bindBlob(i12 + 1, (byte[]) d10);
                        } else {
                            bindString(i12 + 1, d10.toString());
                        }
                        j10 = valueOf.longValue();
                        bindLong(i10, j10);
                    }
                    bindDouble(i11, valueOf2.doubleValue());
                }
            }
        }
    }

    public void bindDouble(int i10, double d10) {
        this.mBindArgs[i10 - 1] = Double.toString(d10);
        if (!this.mClosed) {
            super.bindDouble(i10, d10);
        }
    }

    public void bindLong(int i10, long j10) {
        this.mBindArgs[i10 - 1] = Long.toString(j10);
        if (!this.mClosed) {
            super.bindLong(i10, j10);
        }
    }

    public void bindNull(int i10) {
        this.mBindArgs[i10 - 1] = null;
        if (!this.mClosed) {
            super.bindNull(i10);
        }
    }

    public void bindString(int i10, String str) {
        this.mBindArgs[i10 - 1] = str;
        if (!this.mClosed) {
            super.bindString(i10, str);
        }
    }

    /* access modifiers changed from: package-private */
    public int columnCountLocked() {
        acquireReference();
        try {
            return native_column_count();
        } finally {
            releaseReference();
        }
    }

    /* access modifiers changed from: package-private */
    public String columnNameLocked(int i10) {
        acquireReference();
        try {
            return native_column_name(i10);
        } finally {
            releaseReference();
        }
    }

    /* access modifiers changed from: package-private */
    public int fillWindow(CursorWindow cursorWindow, int i10, int i11) {
        SystemClock.uptimeMillis();
        this.mDatabase.lock();
        try {
            acquireReference();
            cursorWindow.acquireReference();
            int native_fill_window = native_fill_window(cursorWindow, cursorWindow.getStartPosition(), cursorWindow.getRequiredPosition(), this.mOffsetIndex, i10, i11);
            if (SQLiteDebug.DEBUG_SQL_STATEMENTS) {
                Log.d(TAG, "fillWindow(): " + this.mSql);
            }
            cursorWindow.releaseReference();
            releaseReference();
            this.mDatabase.unlock();
            return native_fill_window;
        } catch (IllegalStateException unused) {
            cursorWindow.releaseReference();
            releaseReference();
            this.mDatabase.unlock();
            return 0;
        } catch (SQLiteDatabaseCorruptException e10) {
            this.mDatabase.onCorruption();
            throw e10;
        } catch (Throwable th2) {
            releaseReference();
            this.mDatabase.unlock();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public void requery() {
        String[] strArr = this.mBindArgs;
        if (strArr != null) {
            int length = strArr.length;
            int i10 = 0;
            try {
                Object[] objArr = this.mObjectBindArgs;
                if (objArr != null) {
                    bindArguments(objArr);
                    return;
                }
                int i11 = 0;
                while (i11 < length) {
                    int i12 = i11 + 1;
                    super.bindString(i12, this.mBindArgs[i11]);
                    i11 = i12;
                }
            } catch (SQLiteMisuseException e10) {
                StringBuilder sb2 = new StringBuilder("mSql " + this.mSql);
                while (true) {
                    sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    if (i10 < length) {
                        sb2.append(this.mBindArgs[i10]);
                        i10++;
                    } else {
                        throw new IllegalStateException(sb2.toString(), e10);
                    }
                }
            }
        }
    }

    public String toString() {
        return "SQLiteQuery: " + this.mSql;
    }
}

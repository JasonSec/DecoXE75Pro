package org.greenrobot.greendao.database;

import android.database.Cursor;
import android.database.SQLException;
import net.sqlcipher.database.SQLiteDatabase;

public class d implements a {

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteDatabase f102682a;

    public d(SQLiteDatabase sQLiteDatabase) {
        this.f102682a = sQLiteDatabase;
    }

    public Object a() {
        return this.f102682a;
    }

    public Cursor b(String str, String[] strArr) {
        return this.f102682a.rawQuery(str, strArr);
    }

    public void beginTransaction() {
        this.f102682a.beginTransaction();
    }

    public SQLiteDatabase c() {
        return this.f102682a;
    }

    public void close() {
        this.f102682a.close();
    }

    public c compileStatement(String str) {
        return new e(this.f102682a.compileStatement(str));
    }

    public void endTransaction() {
        this.f102682a.endTransaction();
    }

    public void execSQL(String str) throws SQLException {
        this.f102682a.execSQL(str);
    }

    public void execSQL(String str, Object[] objArr) throws SQLException {
        this.f102682a.execSQL(str, objArr);
    }

    public boolean inTransaction() {
        return this.f102682a.inTransaction();
    }

    public boolean isDbLockedByCurrentThread() {
        return this.f102682a.isDbLockedByCurrentThread();
    }

    public boolean isOpen() {
        return this.f102682a.isOpen();
    }

    public void setTransactionSuccessful() {
        this.f102682a.setTransactionSuccessful();
    }
}

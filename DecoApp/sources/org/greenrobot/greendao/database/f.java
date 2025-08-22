package org.greenrobot.greendao.database;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

public class f implements a {

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteDatabase f102684a;

    public f(SQLiteDatabase sQLiteDatabase) {
        this.f102684a = sQLiteDatabase;
    }

    public Object a() {
        return this.f102684a;
    }

    public Cursor b(String str, String[] strArr) {
        return this.f102684a.rawQuery(str, strArr);
    }

    public void beginTransaction() {
        this.f102684a.beginTransaction();
    }

    public SQLiteDatabase c() {
        return this.f102684a;
    }

    public void close() {
        this.f102684a.close();
    }

    public c compileStatement(String str) {
        return new g(this.f102684a.compileStatement(str));
    }

    public void endTransaction() {
        this.f102684a.endTransaction();
    }

    public void execSQL(String str) throws SQLException {
        this.f102684a.execSQL(str);
    }

    public void execSQL(String str, Object[] objArr) throws SQLException {
        this.f102684a.execSQL(str, objArr);
    }

    public boolean inTransaction() {
        return this.f102684a.inTransaction();
    }

    public boolean isDbLockedByCurrentThread() {
        return this.f102684a.isDbLockedByCurrentThread();
    }

    public boolean isOpen() {
        return this.f102684a.isOpen();
    }

    public void setTransactionSuccessful() {
        this.f102684a.setTransactionSuccessful();
    }
}
